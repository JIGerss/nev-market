package team.glhf.nev.dto.user;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
public class UserReq implements Serializable {

    private Long userId;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
