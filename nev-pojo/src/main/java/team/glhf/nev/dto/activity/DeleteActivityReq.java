package team.glhf.nev.dto.activity;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2026/1/20
 */
@Data
@Builder
public class DeleteActivityReq implements Serializable {

    @NotNull(message = "param cannot be null")
    private Long activityId;

    @Null
    private String nothing;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
