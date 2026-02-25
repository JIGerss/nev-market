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
public class AppointmentDetailVo implements Serializable {

    private Long appointmentId;

    private AppointmentDetailUserVo user;

    private AppointmentDetailVehicleVo vehicle;

    private String store;

    private Date appointmentTime;

    private String status;

    private Date createTime;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
