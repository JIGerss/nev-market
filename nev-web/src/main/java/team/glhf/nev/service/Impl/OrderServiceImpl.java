package team.glhf.nev.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import team.glhf.nev.dto.order.*;
import team.glhf.nev.entity.User;
import team.glhf.nev.entity.Vehicle;
import team.glhf.nev.entity.relation.Order;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.exception.OrderException;
import team.glhf.nev.mapper.OrderMapper;
import team.glhf.nev.mapper.UserMapper;
import team.glhf.nev.mapper.VehicleMapper;
import team.glhf.nev.service.OrderService;
import team.glhf.nev.vo.order.OrderBo;
import team.glhf.nev.vo.order.OrderPageBo;

import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Slf4j
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
    private final UserMapper userMapper;
    private final VehicleMapper vehicleMapper;
    private final Object mutex = new Object();

    public OrderServiceImpl(UserMapper userMapper, VehicleMapper vehicleMapper) {
        this.userMapper = userMapper;
        this.vehicleMapper = vehicleMapper;
    }

    @Override
    public OrderRes addOrder(AddOrderReq addOrderReq) {
        Vehicle vehicle;
        synchronized (mutex) {
            vehicle = vehicleMapper.selectById(addOrderReq.getVehicleId());
            if (null == vehicle) {
                throw new OrderException(HttpCodeEnum.DATA_NOT_EXIST);
            }
            if (vehicle.getStock() < addOrderReq.getQuantity()) {
                throw new OrderException(HttpCodeEnum.GOODS_NOT_ENOUGH);
            }
            vehicleMapper.updateById(Vehicle.builder()
                    .vehicleId(vehicle.getVehicleId())
                    .stock(vehicle.getStock() - addOrderReq.getQuantity())
                    .build()
            );
        }
        Order order = BeanUtil.copyProperties(addOrderReq, Order.class);
        User user = userMapper.selectById(addOrderReq.getUserId());
        order.setPhone(user.getPhone());
        order.setPrice(vehicle.getSuggested() * addOrderReq.getQuantity());
        order.setStatus("UNPAID");
        save(order);
        return OrderRes.builder()
                .orderId(order.getOrderId())
                .build();
    }

    @Override
    public OrderPageBo getOrders(GetOrderListReq getOrderListReq) {
        IPage<Order> iPage = new Page<>(getOrderListReq.getPage(), getOrderListReq.getPageSize());
        List<Order> orders = page(iPage, Wrappers.lambdaQuery(Order.class)
                .orderByDesc(Order::getCreateTime)
        ).getRecords();
        List<OrderBo> orderBos = BeanUtil.copyToList(orders, OrderBo.class);
        return OrderPageBo.builder()
                .orders(orderBos)
                .total((int) iPage.getPages())
                .count((int) iPage.getTotal())
                .build();
    }

    @Override
    public List<OrderBo> getUserOrders(Long userId) {
        IPage<Order> iPage = new Page<>(1, 10);
        List<Order> orders = list(iPage, Wrappers.lambdaQuery(Order.class)
                .eq(Order::getUserId, userId)
                .orderByDesc(Order::getCreateTime)
        );
        return BeanUtil.copyToList(orders, OrderBo.class);
    }

    @Override
    public void updateOrderStatus(UpdateOrderReq updateOrderReq) {
        if (null == getById(updateOrderReq.getOrderId())) {
            throw new OrderException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        updateById(Order.builder()
                .orderId(updateOrderReq.getOrderId())
                .status(updateOrderReq.getStatus())
                .build());
    }

    @Override
    public void cancelOrder(DeleteOrderReq deleteOrderReq) {
        Order order = getById(deleteOrderReq.getOrderId());
        if (null == order) {
            throw new OrderException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        if (!deleteOrderReq.getUserId().equals(order.getUserId())) {
            throw new OrderException(HttpCodeEnum.NOT_MY_DATA_ERROR);
        }
        updateById(Order.builder()
                .orderId(deleteOrderReq.getOrderId())
                .status("CANCELED")
                .build());
    }
}
