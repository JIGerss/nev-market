package team.glhf.nev.vo.user;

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
public class UserDetailCommentVo implements Serializable {

    private UserDetailVehicleVo vehicle;

    private Double point;

    private String comment;

    private Date createTime;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
