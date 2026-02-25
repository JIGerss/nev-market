package team.glhf.nev.entity.relation;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * UserVehicle database mapper
 *
 * @author Steveny
 * @since 2026/1/21
 */

@Data
@Builder
@TableName("tb_user_vehicle")
public class UserVehicle implements Serializable {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField(value = "user_id")
    private Long userId;

    @TableField("vehicle_id")
    private Long vehicleId;

    @TableField("point")
    private Double point;

    @TableField("comment")
    private String comment;

    @TableField(fill = FieldFill.DEFAULT)
    private Date createTime;

    @Version()
    private Long version;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
