package team.glhf.nev.dto.vehicle;

import jakarta.validation.constraints.NotNull;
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
public class UpdateVehicleReq implements Serializable {

    @NotNull(message = "param cannot be null")
    private Long vehicleId;

    private String model;

    private String brand;

    private Integer maxRange;

    private String battery;

    private Integer suggested;

    private Integer stock;

    private String configuration;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
