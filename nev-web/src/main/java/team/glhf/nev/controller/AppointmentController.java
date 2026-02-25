package team.glhf.nev.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import team.glhf.nev.annotation.JwtVerify;
import team.glhf.nev.dto.appointment.AddAppointReq;
import team.glhf.nev.dto.appointment.GetAppointReq;
import team.glhf.nev.dto.appointment.UpdateAppointReq;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.result.Result;
import team.glhf.nev.service.AppointmentService;
import team.glhf.nev.service.ViewService;
import team.glhf.nev.vo.appointment.AppointmentDetailPageVo;


/**
 * AppointmentController
 *
 * @author Steveny
 * @since 2026/1/22
 */
@RestController
@RequestMapping("/appointment")
public class AppointmentController {
    private final AppointmentService appointmentService;
    private final ViewService viewService;

    public AppointmentController(AppointmentService appointmentService, ViewService viewService) {
        this.appointmentService = appointmentService;
        this.viewService = viewService;
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @GetMapping
    public Result<AppointmentDetailPageVo> getActivities(@Validated GetAppointReq getAppointReq) {
        return Result.okResult(viewService.getAppointmentPage(getAppointReq));
    }


    @JwtVerify(value = UserTypeEnum.NORMAL, autoFill = true)
    @PostMapping
    public Result<Void> addAppointment(@RequestBody @Validated AddAppointReq addAppointReq) {
        appointmentService.addAppointment(addAppointReq);
        return Result.okResult();
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @PutMapping
    public Result<Void> reviewAppointment(@RequestBody @Validated UpdateAppointReq updateAppointReq) {
        appointmentService.reviewAppointment(updateAppointReq);
        return Result.okResult();
    }
}