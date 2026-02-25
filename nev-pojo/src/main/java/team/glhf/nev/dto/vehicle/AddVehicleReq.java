package team.glhf.nev.dto.vehicle;

import jakarta.validation.constraints.NotBlank;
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
public class AddVehicleReq implements Serializable {

    @NotBlank(message = "param cannot be null")
    private String model;

    @NotBlank(message = "param cannot be null")
    private String brand;

    @NotNull(message = "param cannot be null")
    private Integer maxRange;

    @NotBlank(message = "param cannot be null")
    private String battery;

    @NotNull(message = "param cannot be null")
    private Integer suggested;

    @NotNull(message = "param cannot be null")
    private Integer stock;

    private String configuration;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
