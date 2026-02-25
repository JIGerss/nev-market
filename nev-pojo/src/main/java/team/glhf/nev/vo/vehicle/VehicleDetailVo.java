package team.glhf.nev.vo.vehicle;

import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
@Builder
public class VehicleDetailVo implements Serializable {

    private Long vehicleId;

    private String model;

    private String brand;

    private Integer maxRange;

    private String battery;

    private Integer suggested;

    private Integer stock;

    private String configuration;

    private Date createTime;

    private List<VehicleDetailActivityVo> activities;

    private List<VehicleDetailCommentVo> comments;

    @Serial
    private static final long serialVersionUID = 1919081114514233L;
}
