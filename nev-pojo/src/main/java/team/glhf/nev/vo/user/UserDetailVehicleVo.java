package team.glhf.nev.vo.user;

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
public class UserDetailVehicleVo implements Serializable {

    private Long vehicleId;

    private String model;

    private String brand;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
