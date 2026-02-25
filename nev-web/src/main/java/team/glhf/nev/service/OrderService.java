package team.glhf.nev.service;

import team.glhf.nev.dto.order.*;
import team.glhf.nev.vo.order.OrderBo;
import team.glhf.nev.vo.order.OrderPageBo;

import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/21
 */
public interface OrderService {

    /**
     * 创建新订单
     */
    OrderRes addOrder(AddOrderReq addOrderReq);

    /**
     * 查询所有订单
     */
    OrderPageBo getOrders(GetOrderListReq getOrderListReq);

    /**
     * 查询用户订单
     */
    List<OrderBo> getUserOrders(Long userId);

    /**
     * 修改订单状态
     */
    void updateOrderStatus(UpdateOrderReq updateOrderReq);

    /**
     * 取消订单
     */
    void cancelOrder(DeleteOrderReq deleteOrderReq);
}
