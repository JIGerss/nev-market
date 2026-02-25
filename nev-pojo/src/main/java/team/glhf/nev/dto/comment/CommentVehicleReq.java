package team.glhf.nev.dto.comment;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
public class CommentVehicleReq implements Serializable {

    private Long userId;

    @NotNull(message = "param cannot be null")
    private Long vehicleId;

    @NotNull(message = "param cannot be null")
    private Double point;

    private String comment;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;

}
