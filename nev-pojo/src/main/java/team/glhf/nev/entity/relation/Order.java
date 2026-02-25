package team.glhf.nev.entity.relation;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Order database mapper
 *
 * @author Steveny
 * @since 2026/1/21
 */

@Data
@Builder
@TableName("tb_order")
public class Order implements Serializable {
    @TableField(value = "id")
    private Long id;

    @TableId(value = "order_id", type = IdType.ASSIGN_ID)
    private Long orderId;

    @TableField("user_id")
    private Long userId;

    @TableField("vehicle_id")
    private Long vehicleId;

    @TableField("store")
    private String store;

    @TableField("phone")
    private String phone;

    @TableField("price")
    private Integer price;

    @TableField("quantity")
    private Integer quantity;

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
