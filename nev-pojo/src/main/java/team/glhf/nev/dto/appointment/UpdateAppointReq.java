package team.glhf.nev.dto.appointment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
public class UpdateAppointReq implements Serializable {

    @NotNull(message = "param cannot be null")
    private Long appointmentId;

    @NotBlank(message = "param cannot be null")
    private String status;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
