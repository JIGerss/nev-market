package team.glhf.nev.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Admin database mapper
 *
 * @author Steveny
 * @since 2026/1/19
 */

@Data
@Builder
@TableName("tb_admin")
public class Admin implements Serializable {
    @TableField(value = "id")
    private Long id;

    @TableId(value = "admin_id", type = IdType.ASSIGN_ID)
    private Long adminId;

    @TableField("phone")
    private String phone;

    @TableField("admin_name")
    private String adminName;

    @TableField("password")
    private String password;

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
