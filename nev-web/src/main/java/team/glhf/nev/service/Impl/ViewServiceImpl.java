package team.glhf.nev.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import org.springframework.stereotype.Service;
import team.glhf.nev.dto.appointment.GetAppointReq;
import team.glhf.nev.dto.order.GetOrderListReq;
import team.glhf.nev.service.*;
import team.glhf.nev.vo.appointment.*;
import team.glhf.nev.vo.order.*;
import team.glhf.nev.vo.user.*;
import team.glhf.nev.vo.vehicle.VehicleBo;
import team.glhf.nev.vo.vehicle.VehicleDetailActivityVo;
import team.glhf.nev.vo.vehicle.VehicleDetailCommentVo;
import team.glhf.nev.vo.vehicle.VehicleDetailVo;

import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Service
public class ViewServiceImpl implements ViewService {
    private final UserService userService;
    private final OrderService orderService;
    private final VehicleService vehicleService;
    private final ActivityService activityService;
    private final AppointmentService appointmentService;

    public ViewServiceImpl(UserService userService, OrderService orderService, VehicleService vehicleService, ActivityService activityService, AppointmentService appointmentService) {
        this.userService = userService;
        this.orderService = orderService;
        this.vehicleService = vehicleService;
        this.activityService = activityService;
        this.appointmentService = appointmentService;
    }

    @Override
    public UserDetailVo getUserDetail(Long userId) {
        UserVo userVo = userService.getUser(userId);
        List<OrderBo> userOrders = orderService.getUserOrders(userVo.getUserId());
        List<UserDetailOrderVo> userOrderVos = BeanUtil.copyToList(userOrders, UserDetailOrderVo.class);
        for (int i = 0; i < userOrderVos.size(); i++) {
            VehicleBo vehicleBo = vehicleService.getVehicle(userOrders.get(i).getVehicleId());
            userOrderVos.get(i).setVehicle(BeanUtil.copyProperties(vehicleBo, UserDetailVehicleVo.class));
        }
        UserDetailVo userDetailVo = BeanUtil.copyProperties(userVo, UserDetailVo.class);
        userDetailVo.setOrders(userOrderVos);

        List<UserDetailCommentVo> comments = vehicleService.getUserComments(userId).stream()
                .map(userVehicle -> {
                    UserDetailCommentVo comment = BeanUtil.copyProperties(userVehicle,
                            UserDetailCommentVo.class);
                    VehicleBo vehicleBo = vehicleService.getVehicle(userVehicle.getVehicleId());
                    comment.setVehicle(BeanUtil.copyProperties(vehicleBo, UserDetailVehicleVo.class));
                    return comment;
                }).toList();
        userDetailVo.setComments(comments);

        List<UserDetailAppointmentVo> appointments = appointmentService.getUserAppointments(userId).stream()
                .map(appointmentBo -> {
                    UserDetailAppointmentVo appointment = BeanUtil.copyProperties(appointmentBo,
                            UserDetailAppointmentVo.class);
                    VehicleBo vehicleBo = vehicleService.getVehicle(appointmentBo.getVehicleId());
                    appointment.setVehicle(BeanUtil.copyProperties(vehicleBo, UserDetailVehicleVo.class));
                    return appointment;
                }).toList();
        userDetailVo.setAppointments(appointments);
        return userDetailVo;
    }

    @Override
    public OrderDetailPageVo getOrderPage(GetOrderListReq getOrderListReq) {
        OrderPageBo orderPageBo = orderService.getOrders(getOrderListReq);
        List<OrderBo> orderBos = orderPageBo.getOrders();
        List<OrderDetailVo> orderDetailVos = BeanUtil.copyToList(orderBos, OrderDetailVo.class);
        for (int i = 0; i < orderDetailVos.size(); i++) {
            UserVo userVo = userService.getUser(orderBos.get(i).getUserId());
            VehicleBo vehicleBo = vehicleService.getVehicle(orderBos.get(i).getVehicleId());
            orderDetailVos.get(i).setUser(BeanUtil.copyProperties(userVo, OrderDetailUserVo.class));
            orderDetailVos.get(i).setVehicle(BeanUtil.copyProperties(vehicleBo, OrderDetailVehicleVo.class));
        }
        return OrderDetailPageVo.builder()
                .orders(orderDetailVos)
                .total(orderPageBo.getTotal())
                .count(orderPageBo.getCount())
                .build();
    }

    @Override
    public VehicleDetailVo getVehicleDetail(Long vehicleId) {
        VehicleBo vehicleBo = vehicleService.getVehicle(vehicleId);
        List<VehicleDetailActivityVo> activities = vehicleBo.getActivities().stream()
                .map(activityService::getActivity)
                .map(activityVo -> BeanUtil.copyProperties(activityVo, VehicleDetailActivityVo.class))
                .toList();
        List<VehicleDetailCommentVo> comments = vehicleBo.getComments().stream()
                .map(userVehicle -> {
                    String userName = userService.getUser(userVehicle.getUserId()).getUserName();
                    VehicleDetailCommentVo commentVo = BeanUtil.copyProperties(userVehicle,
                            VehicleDetailCommentVo.class);
                    commentVo.setUserName(userName);
                    return commentVo;
                })
                .toList();
        VehicleDetailVo vehicleDetailVo = BeanUtil.copyProperties(vehicleBo,
                VehicleDetailVo.class, "activities", "comments");
        vehicleDetailVo.setActivities(activities);
        vehicleDetailVo.setComments(comments);
        return vehicleDetailVo;
    }

    @Override
    public AppointmentDetailPageVo getAppointmentPage(GetAppointReq getAppointReq) {
        AppointmentPageBo appointmentPageBo = appointmentService.getAppointments(getAppointReq);
        List<AppointmentBo> appointmentBos = appointmentPageBo.getAppointments();
        List<AppointmentDetailVo> detailVos = appointmentBos.stream().map(appointmentBo -> {
            AppointmentDetailVo detailVo = BeanUtil.copyProperties(appointmentBo,
                    AppointmentDetailVo.class);
            UserVo userVo = userService.getUser(appointmentBo.getUserId());
            VehicleBo vehicleBo = vehicleService.getVehicle(appointmentBo.getVehicleId());
            detailVo.setUser(BeanUtil.copyProperties(userVo, AppointmentDetailUserVo.class));
            detailVo.setVehicle(BeanUtil.copyProperties(vehicleBo, AppointmentDetailVehicleVo.class));
            return detailVo;
        }).toList();
        return AppointmentDetailPageVo.builder()
                .appointments(detailVos)
                .count(appointmentPageBo.getCount())
                .total(appointmentPageBo.getTotal())
                .build();
    }
}
