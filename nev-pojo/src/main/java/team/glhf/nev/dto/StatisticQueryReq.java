package team.glhf.nev.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

/**
 * @author Steveny
 * @since 2026/1/28
 */
@Data
public class StatisticQueryReq {

    @NotNull(message = "param cannot be null")
    private Date startTime;

    @NotNull(message = "param cannot be null")
    private Date endTime;
}