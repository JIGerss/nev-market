package team.glhf.nev.service;

import team.glhf.nev.dto.appointment.GetAppointReq;
import team.glhf.nev.dto.order.GetOrderListReq;
import team.glhf.nev.vo.appointment.AppointmentDetailPageVo;
import team.glhf.nev.vo.order.OrderDetailPageVo;
import team.glhf.nev.vo.user.UserDetailVo;
import team.glhf.nev.vo.vehicle.VehicleDetailVo;

/**
 * @author Steveny
 * @since 2026/1/21
 */
public interface ViewService {

    /**
     * 获取用户详情
     */
    UserDetailVo getUserDetail(Long userId);

    /**
     * 获取全部订单详细信息
     */
    OrderDetailPageVo getOrderPage(GetOrderListReq getOrderListReq);

    /**
     * 获取车辆页面
     */
    VehicleDetailVo getVehicleDetail(Long vehicleId);

    /**
     * 获取全部预约
     */
    AppointmentDetailPageVo getAppointmentPage(GetAppointReq getAppointReq);
}
