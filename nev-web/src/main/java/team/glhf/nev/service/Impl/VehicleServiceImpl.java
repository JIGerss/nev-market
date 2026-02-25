package team.glhf.nev.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import team.glhf.nev.dto.comment.CommentVehicleReq;
import team.glhf.nev.dto.vehicle.AddVehicleReq;
import team.glhf.nev.dto.vehicle.DeleteVehicleReq;
import team.glhf.nev.dto.vehicle.GetVehicleReq;
import team.glhf.nev.dto.vehicle.UpdateVehicleReq;
import team.glhf.nev.entity.Vehicle;
import team.glhf.nev.entity.relation.UserVehicle;
import team.glhf.nev.entity.relation.VehicleActivity;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.exception.VehicleException;
import team.glhf.nev.mapper.UserVehicleMapper;
import team.glhf.nev.mapper.VehicleActivityMapper;
import team.glhf.nev.mapper.VehicleMapper;
import team.glhf.nev.service.VehicleService;
import team.glhf.nev.vo.vehicle.VehicleBo;
import team.glhf.nev.vo.vehicle.VehiclePageVo;
import team.glhf.nev.vo.vehicle.VehicleVo;

import java.util.List;

/**
 * @author Steveny
 * @since 2023/9/22
 */
@Slf4j
@Service
public class VehicleServiceImpl extends ServiceImpl<VehicleMapper, Vehicle> implements VehicleService {
    private final UserVehicleMapper userVehicleMapper;
    private final VehicleActivityMapper vehicleActivityMapper;

    public VehicleServiceImpl(UserVehicleMapper userVehicleMapper, VehicleActivityMapper vehicleActivityMapper) {
        this.userVehicleMapper = userVehicleMapper;
        this.vehicleActivityMapper = vehicleActivityMapper;
    }

    @Override
    public VehiclePageVo getVehicles(GetVehicleReq getReq) {
        IPage<Vehicle> iPage = new Page<>(getReq.getPage(), getReq.getPageSize());
        List<Vehicle> vehicles = page(iPage, Wrappers.lambdaQuery(Vehicle.class)
                .le(getReq.getDeficiency(), Vehicle::getStock, 5)
                .ge(null != getReq.getMinPrice(), Vehicle::getSuggested, getReq.getMinPrice())
                .le(null != getReq.getMaxPrice(), Vehicle::getSuggested, getReq.getMaxPrice())
                .like(null != getReq.getBrand(), Vehicle::getBrand, getReq.getBrand())
                .like(null != getReq.getBattery(), Vehicle::getBattery, getReq.getBattery())
                .orderBy(0 != getReq.getMaxRange(), getReq.getMaxRange() > 0, Vehicle::getMaxRange)
                .orderBy(0 != getReq.getSuggested(), getReq.getSuggested() > 0, Vehicle::getSuggested)
                .orderByDesc(0 == getReq.getMaxRange() && 0 == getReq.getSuggested(), Vehicle::getCreateTime)
        ).getRecords();
        List<VehicleVo> vehicleVos = BeanUtil.copyToList(vehicles, VehicleVo.class);
        return VehiclePageVo.builder()
                .vehicles(vehicleVos)
                .total((int) iPage.getPages())
                .count((int) iPage.getTotal())
                .build();
    }

    @Override
    public VehicleBo getVehicle(Long vehicleId) {
        Vehicle vehicle = getById(vehicleId);
        if (null == vehicle) {
            throw new VehicleException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        // 装配评论
        List<UserVehicle> comments = userVehicleMapper.selectList(Wrappers.lambdaQuery(UserVehicle.class)
                .eq(UserVehicle::getVehicleId, vehicleId)
        );
        VehicleBo vehicleBo = BeanUtil.copyProperties(vehicle, VehicleBo.class);
        vehicleBo.setComments(comments);
        // 装配活动
        List<VehicleActivity> activities = vehicleActivityMapper.selectList(Wrappers.lambdaQuery(VehicleActivity.class)
                .eq(VehicleActivity::getVehicleId, vehicleId)
        );
        List<Long> activityIds = activities.stream().map(VehicleActivity::getActivityId).toList();
        vehicleBo.setActivities(activityIds);
        return vehicleBo;
    }

    @Override
    public void addVehicle(AddVehicleReq addVehicleReq) {
        Vehicle vehicle = new Vehicle();
        BeanUtil.copyProperties(addVehicleReq, vehicle);
        save(vehicle);
    }

    @Override
    public void updateVehicle(UpdateVehicleReq updateVehicleReq) {
        if (null == getById(updateVehicleReq.getVehicleId())) {
            throw new VehicleException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        Vehicle vehicle = new Vehicle();
        BeanUtil.copyProperties(updateVehicleReq, vehicle);
        updateById(vehicle);
    }

    @Override
    public void deleteVehicle(DeleteVehicleReq deleteVehicleReq) {
        if (null == getById(deleteVehicleReq.getVehicleId())) {
            throw new VehicleException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        removeById(deleteVehicleReq.getVehicleId());
    }

    @Override
    public void commentVehicle(CommentVehicleReq commentVehicleReq) {
        if (null == getById(commentVehicleReq.getVehicleId())) {
            throw new VehicleException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        userVehicleMapper.insert(UserVehicle.builder()
                .userId(commentVehicleReq.getUserId())
                .vehicleId(commentVehicleReq.getVehicleId())
                .point(commentVehicleReq.getPoint())
                .comment(commentVehicleReq.getComment())
                .build()
        );
    }

    @Override
    public List<UserVehicle> getUserComments(Long userId) {
        IPage<UserVehicle> iPage = new Page<>(1, 10);
        return userVehicleMapper.selectList(iPage, Wrappers.lambdaQuery(UserVehicle.class)
                .eq(UserVehicle::getUserId, userId)
                .orderByDesc(UserVehicle::getCreateTime)
        );
    }
}
