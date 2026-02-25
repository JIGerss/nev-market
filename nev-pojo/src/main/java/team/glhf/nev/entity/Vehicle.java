package team.glhf.nev.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Vehicle database mapper
 *
 * @author Steveny
 * @since 2026/1/19
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("tb_vehicle")
public class Vehicle implements Serializable {
    @TableField(value = "id")
    private Long id;

    @TableId(value = "vehicle_id", type = IdType.ASSIGN_ID)
    private Long vehicleId;

    @TableField("model")
    private String model;

    @TableField("brand")
    private String brand;

    @TableField("max_range")
    private Integer maxRange;

    @TableField("battery")
    private String battery;

    @TableField("suggested")
    private Integer suggested;

    @TableField("stock")
    private Integer stock;

    @TableField("configuration")
    private String configuration;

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
