package team.glhf.nev.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import team.glhf.nev.annotation.JwtVerify;
import team.glhf.nev.dto.order.*;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.result.Result;
import team.glhf.nev.service.OrderService;
import team.glhf.nev.service.ViewService;
import team.glhf.nev.vo.order.OrderDetailPageVo;

/**
 * Order controller for web application
 *
 * @author Steveny
 * @since 2026/1/21
 */
@RestController
@RequestMapping("/order")
public class OrderController {
    private final OrderService orderService;
    private final ViewService viewService;

    public OrderController(OrderService orderService, ViewService viewService) {
        this.orderService = orderService;
        this.viewService = viewService;
    }

    @JwtVerify(value = UserTypeEnum.NORMAL, autoFill = true)
    @PostMapping
    public Result<OrderRes> addOrder(@RequestBody @Validated AddOrderReq addOrderReq) {
        return Result.okResult(orderService.addOrder(addOrderReq));
    }

    @JwtVerify(value = UserTypeEnum.ADMIN)
    @GetMapping
    public Result<OrderDetailPageVo> getOrders(@Validated GetOrderListReq getOrderListReq) {
        return Result.okResult(viewService.getOrderPage(getOrderListReq));
    }

    @JwtVerify(value = UserTypeEnum.ADMIN)
    @PutMapping
    public Result<Object> updateOrder(@RequestBody @Validated UpdateOrderReq updateOrderReq) {
        orderService.updateOrderStatus(updateOrderReq);
        return Result.okResult();
    }

    @JwtVerify(value = UserTypeEnum.NORMAL, autoFill = true)
    @DeleteMapping
    public Result<Object> cancelOrder(@RequestBody DeleteOrderReq deleteOrderReq) {
        orderService.cancelOrder(deleteOrderReq);
        return Result.okResult();
    }
}
