package team.glhf.nev.vo;

import lombok.Data;

import java.util.List;

/**
 * @author Steveny
 * @since 2026/1/28
 */
@Data
public class StatisticVo {

    private Double totalSales;

    private Integer newUserCount;

    private List<SalesTop5Vo> saleTop5s;

    private List<BrandRatioVo> brands;

    private List<StatisticRangeVo> ranges;
}