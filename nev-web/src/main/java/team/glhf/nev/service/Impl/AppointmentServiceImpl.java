package team.glhf.nev.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import team.glhf.nev.dto.appointment.AddAppointReq;
import team.glhf.nev.dto.appointment.GetAppointReq;
import team.glhf.nev.dto.appointment.UpdateAppointReq;
import team.glhf.nev.entity.relation.Appointment;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.exception.AppointmentException;
import team.glhf.nev.mapper.AppointmentMapper;
import team.glhf.nev.service.AppointmentService;
import team.glhf.nev.vo.appointment.AppointmentBo;
import team.glhf.nev.vo.appointment.AppointmentPageBo;

import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/30
 */
@Slf4j
@Service
public class AppointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment> implements AppointmentService {

    @Override
    public AppointmentPageBo getAppointments(GetAppointReq getAppointReq) {
        IPage<Appointment> iPage = new Page<>(getAppointReq.getPage(), getAppointReq.getPageSize());
        List<Appointment> appointments = page(iPage, Wrappers.lambdaQuery(Appointment.class)
                .orderByDesc(Appointment::getCreateTime)
        ).getRecords();
        List<AppointmentBo> appointmentBos = BeanUtil.copyToList(appointments, AppointmentBo.class);
        return AppointmentPageBo.builder()
                .appointments(appointmentBos)
                .total((int) iPage.getPages())
                .count((int) iPage.getTotal())
                .build();
    }

    @Override
    public List<AppointmentBo> getUserAppointments(Long userId) {
        IPage<Appointment> iPage = new Page<>(1, 10);
        List<Appointment> appointments = list(iPage, Wrappers.lambdaQuery(Appointment.class)
                .eq(Appointment::getUserId, userId)
                .orderByDesc(Appointment::getCreateTime)
        );
        return BeanUtil.copyToList(appointments, AppointmentBo.class);
    }

    @Override
    public void addAppointment(AddAppointReq appointReq) {
        save(Appointment.builder()
                .userId(appointReq.getUserId())
                .vehicleId(appointReq.getVehicleId())
                .store(appointReq.getStore())
                .appointmentTime(appointReq.getAppointmentTime())
                .status("UNREVIEWED")
                .build()
        );
    }

    @Override
    public void reviewAppointment(UpdateAppointReq updateAppointReq) {
        if (null == getById(updateAppointReq.getAppointmentId())) {
            throw new AppointmentException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        updateById(Appointment.builder()
                .appointmentId(updateAppointReq.getAppointmentId())
                .status(updateAppointReq.getStatus())
                .build()
        );
    }
}
