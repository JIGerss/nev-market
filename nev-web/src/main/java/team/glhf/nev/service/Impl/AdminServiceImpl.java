package team.glhf.nev.service.Impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import team.glhf.nev.dto.StatisticQueryReq;
import team.glhf.nev.dto.user.AdminLoginReq;
import team.glhf.nev.dto.user.AdminLoginRes;
import team.glhf.nev.entity.Admin;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.exception.UserException;
import team.glhf.nev.mapper.AdminMapper;
import team.glhf.nev.mapper.StatisticMapper;
import team.glhf.nev.service.AdminService;
import team.glhf.nev.utils.JwtUtil;
import team.glhf.nev.vo.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * @author Steveny
 * @since 2023/9/22
 */
@Slf4j
@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {
    private final StatisticMapper statisticMapper;

    public AdminServiceImpl(StatisticMapper statisticMapper) {
        this.statisticMapper = statisticMapper;
    }

    @Override
    public AdminLoginRes loginAdmin(AdminLoginReq loginAdminDto) {
        Admin admin = getOne(Wrappers.lambdaQuery(Admin.class)
                .eq(Admin::getPhone, loginAdminDto.getPhone().trim())
                .eq(Admin::getPassword, loginAdminDto.getPassword().trim())
        );
        // if admin is NOT exist in the database
        if (null == admin) {
            throw new UserException(HttpCodeEnum.ACCOUNT_PASSWORD_ERROR);
        }
        return AdminLoginRes.builder()
                .token(JwtUtil.genToken(admin.getAdminId(), UserTypeEnum.ADMIN))
                .build();
    }

    @Override
    public StatisticVo getStatisticAnalysis(StatisticQueryReq queryDTO) {
        StatisticVo resultVO = new StatisticVo();

        // 总营业额
        Double totalSalesAmount = statisticMapper.getTotalSalesAmount(queryDTO);
        resultVO.setTotalSales(totalSalesAmount == null ? 0.0 : totalSalesAmount);

        // 新增用户数
        Integer newUserCount = statisticMapper.getNewUserCount(queryDTO);
        resultVO.setNewUserCount(newUserCount == null ? 0 : newUserCount);

        // 销售前5车辆
        List<SalesTop5Vo> salesTop5List = statisticMapper.getSalesTop5(queryDTO);
        salesTop5List.sort(Comparator.comparingDouble(SalesTop5Vo::getSalesAmount).reversed());
        resultVO.setSaleTop5s(salesTop5List);

        // 计算品牌占比
        Integer totalSalesVolume = statisticMapper.getTotalSales(queryDTO);
        List<BrandRatioVo> brandRatioList = statisticMapper.getBrandSalesRatio(queryDTO);
        if (totalSalesVolume > 0 && !brandRatioList.isEmpty()) {
            brandRatioList.forEach(brand -> {
                Double ratio = new BigDecimal(brand.getAmount())
                        .divide(new BigDecimal(totalSalesVolume), 4, RoundingMode.HALF_UP)
                        .multiply(new BigDecimal(100))
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();
                brand.setRatio(ratio);
            });
        }
        brandRatioList.sort(Comparator.comparingInt(BrandRatioVo::getAmount).reversed());
        resultVO.setBrands(brandRatioList);

        // 计算里程占比
        List<StatisticRangeBo> rangeSalesRatio = statisticMapper.getRangeSalesRatio(queryDTO);
        Map<String, Integer> rangeIntervalSalesMap = new HashMap<>();
        rangeIntervalSalesMap.put("0-600km", 0);
        rangeIntervalSalesMap.put("600-700km", 0);
        rangeIntervalSalesMap.put("700-800km", 0);
        rangeIntervalSalesMap.put("800-900km", 0);
        rangeIntervalSalesMap.put("900km以上", 0);

        if (!CollectionUtils.isEmpty(rangeSalesRatio)) {
            rangeSalesRatio.forEach(rangeBo -> {
                Integer range = rangeBo.getMaxRange();
                Integer sales = rangeBo.getAmount();
                if (range == null || sales == null) {
                    return;
                }
                // 区间分组逻辑
                String interval;
                if (range < 600) {
                    interval = "0-600km";
                } else if (range < 700) {
                    interval = "600-700km";
                } else if (range < 800) {
                    interval = "700-800km";
                } else if (range < 900) {
                    interval = "800-900km";
                } else {
                    interval = "900km以上";
                }
                rangeIntervalSalesMap.put(interval, rangeIntervalSalesMap.get(interval) + sales);
            });
        }

        List<StatisticRangeVo> statisticRangeVos = new ArrayList<>();
        if (totalSalesVolume > 0) {
            rangeIntervalSalesMap.forEach((interval, sales) -> {
                StatisticRangeVo vo = new StatisticRangeVo();
                vo.setInternal(interval);
                vo.setAmount(sales);
                // 计算占比
                Double ratio = new BigDecimal(sales)
                        .divide(new BigDecimal(totalSalesVolume), 4, RoundingMode.HALF_UP)
                        .multiply(new BigDecimal(100))
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();
                vo.setRatio(ratio);
                statisticRangeVos.add(vo);
            });
        } else {
            // 总销量为0时，占比设为0
            rangeIntervalSalesMap.forEach((interval, sales) -> {
                StatisticRangeVo vo = new StatisticRangeVo();
                vo.setInternal(interval);
                vo.setAmount(sales);
                vo.setRatio(0.00);
                statisticRangeVos.add(vo);
            });
        }
        resultVO.setRanges(statisticRangeVos);
        return resultVO;
    }
}
