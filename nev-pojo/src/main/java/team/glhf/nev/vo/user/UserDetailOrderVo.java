package team.glhf.nev.vo.user;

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
public class UserDetailOrderVo implements Serializable {

    private Long orderId;

    private UserDetailVehicleVo vehicle;

    private String store;

    private Integer price;

    private Integer quantity;

    private String status;

    private Date createTime;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
