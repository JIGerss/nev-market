package team.glhf.nev.vo.user;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
@Builder
public class UserVo implements Serializable {

    private Long userId;

    private String phone;

    private String identification;

    private String userName;

    private String address;

    private String preference;

    private Date createTime;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
