package team.glhf.nev.dto.order;

import jakarta.validation.constraints.NotBlank;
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
public class UpdateOrderReq implements Serializable {

    private Long orderId;

    @NotBlank(message = "param cannot be null")
    private String status;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
