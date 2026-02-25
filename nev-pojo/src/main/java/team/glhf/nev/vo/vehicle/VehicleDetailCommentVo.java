package team.glhf.nev.vo.vehicle;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * UserVehicle database mapper
 *
 * @author Steveny
 * @since 2026/1/21
 */

@Data
@Builder
public class VehicleDetailCommentVo implements Serializable {

    private String userName;

    private Double point;

    private String comment;

    private Date createTime;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
