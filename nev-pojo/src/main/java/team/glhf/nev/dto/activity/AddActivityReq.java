package team.glhf.nev.dto.activity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/22
 */
@Data
public class AddActivityReq {

    @NotBlank(message = "param cannot be null")
    private String name;

    @NotBlank(message = "param cannot be null")
    private String type;

    @NotNull(message = "param cannot be null")
    private Date startTime;

    @NotNull(message = "param cannot be null")
    private Date endTime;

    private List<Long> vehicles;
}