package team.glhf.nev.annotation;

import team.glhf.nev.enumeration.UserTypeEnum;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * JWT自动鉴权注解
 *
 * @author Steveny
 * @since 2026/1/19
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface JwtVerify {

    /**
     * 允许哪种用户通行
     */
    UserTypeEnum value();

    /**
     * 是否生效
     */
    boolean required() default true;

    /**
     * 鉴权之后是否自动填充对应字段
     */
    boolean autoFill() default false;
}
