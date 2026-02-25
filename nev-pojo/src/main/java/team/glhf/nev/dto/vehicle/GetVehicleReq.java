package team.glhf.nev.dto.vehicle;

import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author Steveny
 * @since 2026/1/21
 */
@Data
public class GetVehicleReq implements Serializable {

    @Positive(message = "param cannot be negative or zero")
    private Integer page;

    @Positive(message = "param cannot be negative or zero")
    private Integer pageSize;

    private Boolean deficiency;

    // ---------------------------------------------------------------------------

    private Integer maxRange;

    private Integer suggested;

    // ---------------------------------------------------------------------------

    private String brand;

    private Integer minPrice;

    private Integer maxPrice;

    private String battery;

    // 通过无参构造函数可以在Spring填充字段前设定默认值
    public GetVehicleReq() {
        this.page = 1;
        this.pageSize = 10;
        this.deficiency = false;
        this.maxRange = 0;
        this.suggested = 0;
    }

    @Serial
    private static final long serialVersionUID = 1919081114514233L;

}
