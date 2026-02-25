package team.glhf.nev.vo.appointment;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * Appointment database mapper
 *
 * @author Steveny
 * @since 2026/1/21
 */

@Data
@Builder
public class AppointmentBo implements Serializable {

    private Long appointmentId;

    private Long userId;

    private Long vehicleId;

    private String store;

    private Date appointmentTime;

    private String status;

    private Date createTime;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
