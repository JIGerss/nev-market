package team.glhf.nev.vo.order;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
@Builder
public class OrderDetailUserVo implements Serializable {

    private Long userId;

    private String userName;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
