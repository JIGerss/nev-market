package team.glhf.nev.handler;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import team.glhf.nev.annotation.JwtVerify;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.exception.UserException;
import team.glhf.nev.utils.JwtUtil;

import java.lang.reflect.Method;
import java.util.Objects;

/**
 * @author Steveny
 * @since 2026/1/19
 */
@Slf4j
@Component
@SuppressWarnings("NullableProblems")
public class JwtInterceptorHandler implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String token = request.getHeader("Authorization");
        // 如果不是映射到方法直接通过
        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }
        // 检查是否有JwtVerify注释，有则跳过认证
        Method method = handlerMethod.getMethod();
        if (method.isAnnotationPresent(JwtVerify.class)) {
            JwtVerify userLoginToken = method.getAnnotation(JwtVerify.class);
            if (!userLoginToken.required() || !StringUtils.isNotBlank(token)) {
                throw new UserException(HttpCodeEnum.TOKEN_REQUIRE);
            }
            if (token.startsWith("Bearer")) {
                token = token.substring(7);
            }
            try {
                JwtUtil.JWTInfo jwtInfo = JwtUtil.verifyAndGet(token);
                if (userLoginToken.value() != Objects.requireNonNull(jwtInfo).getUserType()
                        && userLoginToken.value() != UserTypeEnum.NORMAL_ADMIN) {
                    throw new UserException(HttpCodeEnum.TOKEN_INVALID);
                }

                /*
                  正常这里需要判断token中的id是否存在并合法
                  但是我们假定只靠加密token所得到的安全程度已经足够
                 */

                JwtUtil.setJwt(jwtInfo);
            } catch (RuntimeException e) {
                throw new UserException(HttpCodeEnum.TOKEN_INVALID);
            }
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        JwtUtil.remove();
    }
}
