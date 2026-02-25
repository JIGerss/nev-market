package team.glhf.nev.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.jwt.JWT;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import lombok.Builder;
import lombok.Data;
import team.glhf.nev.enumeration.UserTypeEnum;

import java.util.HashMap;

/**
 * JwtUtil
 *
 * @author Felix
 * @since 2023/11/1
 */
public class JwtUtil {
    private static final ThreadLocal<JWTInfo> THREAD_LOCAL = new ThreadLocal<>();
    private static final byte[] KEY = "nevMarket".getBytes();

    public static String genToken(Long id, UserTypeEnum userType) {
        HashMap<String, Object> payloads = new HashMap<>();
        payloads.put("id", id);
        if (userType.equals(UserTypeEnum.NORMAL)) {
            payloads.put("type", "NORMAL");
        } else {
            payloads.put("type", "ADMIN");
        }
        return JWT.create()
                .setExpiresAt(DateUtil.nextMonth())
                .setKey(KEY)
                .addPayloads(payloads)
                .sign();
    }

    public static JWTInfo verifyAndGet(String token) {
        if (StringUtils.isBlank(token)) return null;
        if (!JWT.of(token).setKey(KEY).verify()) return null;
        // 解析数据
        JWT jwt = JWT.of(token);
        String type = jwt.getPayload("type").toString();
        UserTypeEnum userType;
        if (type.equals("NORMAL")) {
            userType = UserTypeEnum.NORMAL;
        } else {
            userType = UserTypeEnum.ADMIN;
        }
        return new JWTInfo(
                Long.parseUnsignedLong(jwt.getPayload("id").toString()),
                userType
        );
    }

    public static void setJwt(JWTInfo jwtInfo) {
        THREAD_LOCAL.set(jwtInfo);
    }

    public static JWTInfo getJwt() {
        return THREAD_LOCAL.get();
    }

    public static void remove() {
        THREAD_LOCAL.remove();
    }

    @Data
    @Builder
    public static final class JWTInfo {
        private Long id;
        private UserTypeEnum userType;
    }
}
