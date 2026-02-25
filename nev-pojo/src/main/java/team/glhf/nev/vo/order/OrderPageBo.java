package team.glhf.nev.vo.order;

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
public class OrderPageBo implements Serializable {

    private List<OrderBo> orders;

    private Integer count;

    private Integer total;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
