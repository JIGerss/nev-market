package team.glhf.nev.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import team.glhf.nev.dto.StatisticQueryReq;
import team.glhf.nev.vo.BrandRatioVo;
import team.glhf.nev.vo.SalesTop5Vo;
import team.glhf.nev.vo.StatisticRangeBo;

import java.util.List;

/**
 * StatisticMapper
 *
 * @author Steveny
 * @since 2026/1/31
 */
@Mapper
public interface StatisticMapper {

    /**
     * 统计指定时间段内总销售额
     */
    Double getTotalSalesAmount(@Param("query") StatisticQueryReq queryDTO);

    /**
     * 统计指定时间段内新增用户数
     */
    Integer getNewUserCount(@Param("query") StatisticQueryReq queryDTO);

    /**
     * 查询指定时间段内销量TOP5车型
     */
    List<SalesTop5Vo> getSalesTop5(@Param("query") StatisticQueryReq queryDTO);

    /**
     * 查询指定时间段内品牌销售占比（含销量）
     */
    List<BrandRatioVo> getBrandSalesRatio(@Param("query") StatisticQueryReq queryDTO);

    /**
     * 查询指定时间段内续航里程销售占比（含销量）
     */
    List<StatisticRangeBo> getRangeSalesRatio(@Param("query") StatisticQueryReq queryDTO);

    /**
     * 统计指定时间段内总销量（用于计算占比）
     */
    Integer getTotalSales(@Param("query") StatisticQueryReq queryDTO);
}