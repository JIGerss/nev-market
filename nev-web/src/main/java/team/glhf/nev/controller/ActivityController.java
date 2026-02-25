package team.glhf.nev.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import team.glhf.nev.annotation.JwtVerify;
import team.glhf.nev.dto.activity.AddActivityReq;
import team.glhf.nev.dto.activity.DeleteActivityReq;
import team.glhf.nev.dto.activity.GetActivityReq;
import team.glhf.nev.dto.activity.UpdateActivityReq;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.result.Result;
import team.glhf.nev.service.ActivityService;
import team.glhf.nev.vo.activity.ActivityPageVo;


/**
 * ActivityController
 *
 * @author Steveny
 * @since 2026/1/22
 */
@RestController
@RequestMapping("/activity")
public class ActivityController {
    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @JwtVerify(UserTypeEnum.NORMAL_ADMIN)
    @GetMapping
    public Result<ActivityPageVo> getActivities(@Validated GetActivityReq getActivityReq) {
        return Result.okResult(activityService.getActivities(getActivityReq));
    }


    @JwtVerify(UserTypeEnum.ADMIN)
    @PostMapping
    public Result<Void> addActivity(@RequestBody @Validated AddActivityReq addActivityReq) {
        activityService.addActivity(addActivityReq);
        return Result.okResult();
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @PutMapping
    public Result<Void> updateActivity(@RequestBody @Validated UpdateActivityReq updateDTO) {
        activityService.updateActivity(updateDTO);
        return Result.okResult();
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @DeleteMapping
    public Result<Void> deleteActivity(@RequestBody @Validated DeleteActivityReq deleteActivityReq) {
        activityService.deleteActivity(deleteActivityReq);
        return Result.okResult();
    }
}