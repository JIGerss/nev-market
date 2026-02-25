package team.glhf.nev.vo.user;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
@Builder
public class UserPageVo implements Serializable {

    private List<UserVo> users;

    private Integer count;

    private Integer total;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
