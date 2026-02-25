package team.glhf.nev.service;

import team.glhf.nev.dto.comment.CommentVehicleReq;
import team.glhf.nev.dto.vehicle.AddVehicleReq;
import team.glhf.nev.dto.vehicle.DeleteVehicleReq;
import team.glhf.nev.dto.vehicle.GetVehicleReq;
import team.glhf.nev.dto.vehicle.UpdateVehicleReq;
import team.glhf.nev.entity.relation.UserVehicle;
import team.glhf.nev.vo.vehicle.VehicleBo;
import team.glhf.nev.vo.vehicle.VehiclePageVo;

import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/19
 */
public interface VehicleService {

    /**
     * 查询车辆及基础信息
     */
    VehiclePageVo getVehicles(GetVehicleReq getVehicleReq);

    /**
     * 查询单个车辆
     */
    VehicleBo getVehicle(Long vehicleId);

    /**
     * 添加车辆及基础信息
     */
    void addVehicle(AddVehicleReq addVehicleReq);

    /**
     * 更新车辆及基础信息
     */
    void updateVehicle(UpdateVehicleReq updateVehicleReq);

    /**
     * 删除车辆及基础信息
     */
    void deleteVehicle(DeleteVehicleReq deleteVehicleReq);

    /**
     * 评论车辆
     */
    void commentVehicle(CommentVehicleReq commentVehicleReq);

    /**
     * 获取用户评论
     */
    List<UserVehicle> getUserComments(Long userId);
}
