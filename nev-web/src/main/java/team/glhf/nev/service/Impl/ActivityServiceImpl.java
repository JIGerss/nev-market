package team.glhf.nev.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.util.CollectionUtils;
import team.glhf.nev.dto.activity.AddActivityReq;
import team.glhf.nev.dto.activity.DeleteActivityReq;
import team.glhf.nev.dto.activity.GetActivityReq;
import team.glhf.nev.dto.activity.UpdateActivityReq;
import team.glhf.nev.entity.Activity;
import team.glhf.nev.entity.relation.VehicleActivity;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.exception.ActivityException;
import team.glhf.nev.mapper.ActivityMapper;
import team.glhf.nev.mapper.VehicleActivityMapper;
import team.glhf.nev.service.ActivityService;
import team.glhf.nev.vo.activity.ActivityPageVo;
import team.glhf.nev.vo.activity.ActivityVo;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 活动业务实现类
 *
 * @author Steveny
 * @since 2026/1/22
 */
@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {
    private final VehicleActivityMapper vehicleActivityMapper;
    private final TransactionTemplate transactionTemplate;

    public ActivityServiceImpl(VehicleActivityMapper vehicleActivityMapper, TransactionTemplate transactionTemplate) {
        this.vehicleActivityMapper = vehicleActivityMapper;
        this.transactionTemplate = transactionTemplate;
    }

    @Override
    public ActivityPageVo getActivities(GetActivityReq getActivityReq) {
        IPage<Activity> iPage = new Page<>(getActivityReq.getPage(), getActivityReq.getPageSize());
        List<Activity> activities = page(iPage, Wrappers.lambdaQuery(Activity.class)
                .orderByDesc(Activity::getCreateTime)
        ).getRecords();
        List<ActivityVo> activityVos = BeanUtil.copyToList(activities, ActivityVo.class);
        activityVos.forEach(activityVo -> {
            List<Long> vehicles = vehicleActivityMapper.selectList(Wrappers.lambdaQuery(VehicleActivity.class)
                            .eq(VehicleActivity::getActivityId, activityVo.getActivityId())
                    ).stream()
                    .map(VehicleActivity::getVehicleId)
                    .collect(Collectors.toList());
            activityVo.setVehicles(vehicles);
        });
        return ActivityPageVo.builder()
                .activities(activityVos)
                .total((int) iPage.getPages())
                .count((int) iPage.getTotal())
                .build();
    }

    @Override
    public ActivityVo getActivity(Long activityId) {
        Activity activity = getById(activityId);
        if (null == activity) {
            throw new ActivityException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        ActivityVo activityVo = BeanUtil.copyProperties(activity, ActivityVo.class);
//        List<Long> vehicles = vehicleActivityMapper.selectList(Wrappers.lambdaQuery(VehicleActivity.class)
//                        .eq(VehicleActivity::getActivityId, activityVo.getActivityId())
//                ).stream()
//                .map(VehicleActivity::getVehicleId)
//                .collect(Collectors.toList());
//        activityVo.setVehicles(vehicles);
        return activityVo;
    }

    @Override
    public void addActivity(AddActivityReq addReq) {
        Activity activity = Activity.builder()
                .name(addReq.getName())
                .type(addReq.getType())
                .startTime(addReq.getStartTime())
                .endTime(addReq.getEndTime())
                .build();
        transactionTemplate.execute(status -> {
            save(activity);
            insertRelation(activity.getActivityId(), addReq.getVehicles());
            return Boolean.TRUE;
        });
    }

    @Override
    public void updateActivity(UpdateActivityReq updateReq) {
        if (null == getById(updateReq.getActivityId())) {
            throw new ActivityException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        Activity activity = BeanUtil.copyProperties(updateReq, Activity.class);
        transactionTemplate.execute(status -> {
            updateById(activity);
            vehicleActivityMapper.delete(Wrappers.lambdaQuery(VehicleActivity.class)
                    .eq(VehicleActivity::getActivityId, updateReq.getActivityId())
            );
            insertRelation(updateReq.getActivityId(), updateReq.getVehicles());
            return Boolean.TRUE;
        });
    }

    @Override
    public void deleteActivity(DeleteActivityReq deleteReq) {
        if (null == getById(deleteReq.getActivityId())) {
            throw new ActivityException(HttpCodeEnum.DATA_NOT_EXIST);
        }
        transactionTemplate.execute(status -> {
            removeById(deleteReq.getActivityId());
            vehicleActivityMapper.delete(Wrappers.lambdaQuery(VehicleActivity.class)
                    .eq(VehicleActivity::getActivityId, deleteReq.getActivityId())
            );
            return Boolean.TRUE;
        });
    }

    private void insertRelation(Long activityId, List<Long> vehicleIds) {
        if (!CollectionUtils.isEmpty(vehicleIds)) {
            vehicleIds.stream().map(vehicleId -> VehicleActivity.builder()
                    .activityId(activityId)
                    .vehicleId(vehicleId)
                    .build()
            ).forEach(vehicleActivityMapper::insert);
        }
    }
}