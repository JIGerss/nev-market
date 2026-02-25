package team.glhf.nev.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import team.glhf.nev.annotation.JwtVerify;
import team.glhf.nev.dto.comment.CommentVehicleReq;
import team.glhf.nev.dto.vehicle.AddVehicleReq;
import team.glhf.nev.dto.vehicle.DeleteVehicleReq;
import team.glhf.nev.dto.vehicle.GetVehicleReq;
import team.glhf.nev.dto.vehicle.UpdateVehicleReq;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.result.Result;
import team.glhf.nev.service.VehicleService;
import team.glhf.nev.service.ViewService;
import team.glhf.nev.vo.vehicle.VehicleDetailVo;
import team.glhf.nev.vo.vehicle.VehiclePageVo;

/**
 * @author Steveny
 * @since 2026/1/20
 */
@RestController
@RequestMapping("/vehicle")
public class VehicleController {
    private final VehicleService vehicleService;
    private final ViewService viewService;

    public VehicleController(VehicleService vehicleService, ViewService viewService) {
        this.vehicleService = vehicleService;
        this.viewService = viewService;
    }

    @JwtVerify(UserTypeEnum.NORMAL_ADMIN)
    @GetMapping
    public Result<VehiclePageVo> getVehicles(@Validated GetVehicleReq getVehicleReq) {
        return Result.okResult(vehicleService.getVehicles(getVehicleReq));
    }

    @JwtVerify(UserTypeEnum.NORMAL_ADMIN)
    @GetMapping("/")
    public Result<VehicleDetailVo> getVehicle(@Validated Long vehicleId) {
        return Result.okResult(viewService.getVehicleDetail(vehicleId));
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @PostMapping
    public Result<Object> addVehicle(@RequestBody @Validated AddVehicleReq addVehicleReq) {
        vehicleService.addVehicle(addVehicleReq);
        return Result.okResult();
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @PutMapping
    public Result<Object> updateVehicle(@RequestBody @Validated UpdateVehicleReq updateVehicleReq) {
        vehicleService.updateVehicle(updateVehicleReq);
        return Result.okResult();
    }

    @JwtVerify(UserTypeEnum.ADMIN)
    @DeleteMapping
    public Result<Object> deleteVehicle(@RequestBody @Validated DeleteVehicleReq deleteVehicleReq) {
        vehicleService.deleteVehicle(deleteVehicleReq);
        return Result.okResult();
    }

    @JwtVerify(value = UserTypeEnum.NORMAL, autoFill = true)
    @PostMapping("/comment")
    public Result<Object> commentVehicle(@RequestBody @Validated CommentVehicleReq commentVehicleReq) {
        vehicleService.commentVehicle(commentVehicleReq);
        return Result.okResult();
    }
}
