package team.glhf.nev.vo.vehicle;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * @author Steveny
 * @since 2026/1/22
 */
@Data
public class VehicleDetailActivityVo implements Serializable {

    private Long activityId;

    private String name;

    private String type;

    private Date startTime;

    private Date endTime;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}