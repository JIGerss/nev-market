package team.glhf.nev.service;

import team.glhf.nev.dto.appointment.AddAppointReq;
import team.glhf.nev.dto.appointment.GetAppointReq;
import team.glhf.nev.dto.appointment.UpdateAppointReq;
import team.glhf.nev.vo.appointment.AppointmentBo;
import team.glhf.nev.vo.appointment.AppointmentPageBo;

import java.util.List;

/**
 * 预约业务接口
 *
 * @author Steveny
 * @since 2026/1/22
 */
public interface AppointmentService {

    /**
     * 查询所有预约
     */
    AppointmentPageBo getAppointments(GetAppointReq getAppointReq);

    /**
     * 查看用户的预约
     */
    List<AppointmentBo> getUserAppointments(Long userId);

    /**
     * 新增预约
     */
    void addAppointment(AddAppointReq appointReq);

    /**
     * 审核预约
     */
    void reviewAppointment(UpdateAppointReq updateAppointReq);
}