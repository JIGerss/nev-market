package team.glhf.nev.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import team.glhf.nev.annotation.JwtVerify;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.enumeration.UserTypeEnum;
import team.glhf.nev.exception.UserException;
import team.glhf.nev.utils.JwtUtil;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * AutoParameterFillUserIdAop
 *
 * @author Steveny
 * @since 2023/11/3
 */
@Aspect
@Component
public class AutoParameterFillAop {

    @Around(value = "@annotation(team.glhf.nev.annotation.JwtVerify)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        Method method = methodSignature.getMethod();
        HandlerMethod handlerMethod = new HandlerMethod(joinPoint.getTarget(), method);
        MethodParameter[] methodParameters = handlerMethod.getMethodParameters();
        JwtVerify annotation = method.getAnnotation(JwtVerify.class);

        /*
         * @since 2026/1/21
         *
         * 此处的逻辑是：
         * 1.如果用户类型为Normal,则userId必定设为token中的id
         * 2.如果用户类型为Admin:
         *  2.1.请求中如果已经携带了非空的userId,则不做任何事情
         *  2.2.请求中如果userId为null,则抛出异常
         */
        JwtUtil.JWTInfo jwtInfo = JwtUtil.getJwt();
        if (annotation.autoFill()) {
            for (MethodParameter parameter : methodParameters) {
                Class<?> aClass = parameter.getParameter().getType();
                for (Field field : aClass.getDeclaredFields()) {
                    if ("userId".equals(field.getName())) {
                        field.setAccessible(true);
                        if (UserTypeEnum.NORMAL == jwtInfo.getUserType()) {
                            field.set(args[parameter.getParameterIndex()], JwtUtil.getJwt().getId());
                        } else if (null == field.get(args[parameter.getParameterIndex()])) {
                            throw new UserException(HttpCodeEnum.PARAM_REQUIRE);
                        }
                        field.setAccessible(false);
                        break;
                    } else if ("adminId".equals(field.getName())) {
                        field.setAccessible(true);
                        field.set(args[parameter.getParameterIndex()], JwtUtil.getJwt().getId());
                        field.setAccessible(false);
                        break;
                    }
                }
            }
        }
        return joinPoint.proceed(args);
    }
}
