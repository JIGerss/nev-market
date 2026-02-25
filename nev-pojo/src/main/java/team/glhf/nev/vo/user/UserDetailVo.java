package team.glhf.nev.vo.user;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
@Builder
public class UserDetailVo implements Serializable {

    private Long userId;

    private String phone;

    private String identification;

    private String userName;

    private String address;

    private String preference;

    private Date createTime;

    private List<UserDetailOrderVo> orders;

    private List<UserDetailCommentVo> comments;

    private List<UserDetailAppointmentVo> appointments;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
