package team.glhf.nev.dto.appointment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
public class AddAppointReq implements Serializable {

    private Long userId;

    @NotNull(message = "param cannot be null")
    private Long vehicleId;

    @NotBlank(message = "param cannot be null")
    private String store;

    @NotNull(message = "param cannot be null")
    private Date appointmentTime;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
