package team.glhf.nev.dto.activity;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/22
 */
@Data
public class UpdateActivityReq {

    @NotNull(message = "param cannot be null")
    private Long activityId;

    private String name;

    private String type;

    private Date startTime;

    private Date endTime;

    private List<Long> vehicles;
}