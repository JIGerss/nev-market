package team.glhf.nev.entity.relation;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * VehicleActivity database mapper
 *
 * @author Steveny
 * @since 2026/1/21
 */

@Data
@Builder
@TableName("tb_vehicle_activity")
public class VehicleActivity implements Serializable {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField(value = "activity_id")
    private Long activityId;

    @TableField("vehicle_id")
    private Long vehicleId;

    @Version()
    private Long version;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
