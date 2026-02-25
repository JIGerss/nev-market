package team.glhf.nev.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * User database mapper
 *
 * @author Steveny
 * @since 2026/1/19
 */

@Data
@Builder
@TableName("tb_user")
public class User implements Serializable {
    @TableField(value = "id")
    private Long id;

    @TableId(value = "user_id", type = IdType.ASSIGN_ID)
    private Long userId;

    @TableField("phone")
    private String phone;

    @TableField("password")
    private String password;

    @TableField("identification")
    private String identification;

    @TableField("user_name")
    private String userName;

    @TableField("address")
    private String address;

    @TableField("preference")
    private String preference;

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
