package team.glhf.nev.entity.relation;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Appointment database mapper
 *
 * @author Steveny
 * @since 2026/1/21
 */

@Data
@Builder
@TableName("tb_appointment")
public class Appointment implements Serializable {
    @TableField(value = "id")
    private Long id;

    @TableId(value = "appointment_id", type = IdType.ASSIGN_ID)
    private Long appointmentId;

    @TableField("user_id")
    private Long userId;

    @TableField("vehicle_id")
    private Long vehicleId;

    @TableField("store")
    private String store;

    @TableField("appointment_time")
    private Date appointmentTime;

    @TableField("status")
    private String status;

    @TableField(fill = FieldFill.DEFAULT)
    private Date createTime;

    @TableField(fill = FieldFill.DEFAULT)
    private Date updateTime;

    @TableLogic()
    private String exist;

    @Version()
    private Long version;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
