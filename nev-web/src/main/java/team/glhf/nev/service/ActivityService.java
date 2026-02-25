package team.glhf.nev.service;

import team.glhf.nev.dto.activity.AddActivityReq;
import team.glhf.nev.dto.activity.DeleteActivityReq;
import team.glhf.nev.dto.activity.GetActivityReq;
import team.glhf.nev.dto.activity.UpdateActivityReq;
import team.glhf.nev.vo.activity.ActivityPageVo;
import team.glhf.nev.vo.activity.ActivityVo;

/**
 * 活动业务接口
 *
 * @author Steveny
 * @since 2026/1/22
 */
public interface ActivityService {

    /**
     * 查询所有活动
     */
    ActivityPageVo getActivities(GetActivityReq getActivityReq);

    /**
     * 查询活动
     */
    ActivityVo getActivity(Long activityId);

    /**
     * 新增活动
     */
    void addActivity(AddActivityReq addDTO);

    /**
     * 更新活动
     */
    void updateActivity(UpdateActivityReq updateDTO);

    /**
     * 删除活动
     */
    void deleteActivity(DeleteActivityReq deleteDTO);
}