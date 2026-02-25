package team.glhf.nev.utils;

import cn.hutool.core.date.DateUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * NevUtil
 *
 * @author Steveny
 * @since 2023/9/23
 */
public final class NevUtil {
    private static final List<String> BRAND_LIST = new ArrayList<>();
    private static final List<String> BATTERY_TYPE_LIST = new ArrayList<>();
    private static final Random RANDOM = new Random();

    static {
        BRAND_LIST.add("特斯拉");
        BRAND_LIST.add("比亚迪");
        BRAND_LIST.add("蔚来");
        BRAND_LIST.add("小鹏");
        BRAND_LIST.add("理想");
        BRAND_LIST.add("广汽埃安");
        BRAND_LIST.add("吉利极氪");
        BRAND_LIST.add("长城欧拉");

        BATTERY_TYPE_LIST.add("磷酸铁锂电池");
        BATTERY_TYPE_LIST.add("三元锂电池");
        BATTERY_TYPE_LIST.add("固态电池");
    }

    public static String genPreference() {
        String randomBrand = BRAND_LIST.get(RANDOM.nextInt(BRAND_LIST.size()));
        int range = 70 - 30;
        int randomRange = RANDOM.nextInt(range);
        int mileage = (30 + randomRange) * 10;
        String randomBatteryType = BATTERY_TYPE_LIST.get(RANDOM.nextInt(BATTERY_TYPE_LIST.size()));
        return String.format("品牌：%s，最大续航：%dkm，电池类型：%s",
                randomBrand, mileage, randomBatteryType);
    }

    public static String date() {
        return DateUtil.formatDateTime(new Date(System.currentTimeMillis()));
    }

}
