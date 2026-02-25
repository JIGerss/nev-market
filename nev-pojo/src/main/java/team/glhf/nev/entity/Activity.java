package team.glhf.nev.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Activity database mapper
 *
 * @author Steveny
 * @since 2026/1/19
 */

@Data
@Builder
@TableName("tb_activity")
public class Activity implements Serializable {
    @TableField(value = "id")
    private Long id;

    @TableId(value = "activity_id", type = IdType.ASSIGN_ID)
    private Long activityId;

    @TableField(value = "name")
    private String name;

    @TableField(value = "type")
    private String type;

    @TableField(value = "start_time")
    private Date startTime;

    @TableField(value = "end_time")
    private Date endTime;

    @TableField(value = "create_time", fill = FieldFill.DEFAULT)
    private Date createTime;

    @TableField(value = "update_time", fill = FieldFill.DEFAULT)
    private Date updateTime;

    @TableLogic()
    private String exist;

    @Version()
    private Integer version;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
