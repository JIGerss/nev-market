package team.glhf.nev.exception;

import team.glhf.nev.enumeration.HttpCodeEnum;

/**
 * 活动业务异常
 *
 * @author Steveny
 * @since 2026/1/22
 */
public class AppointmentException extends NevException {
    public AppointmentException(HttpCodeEnum enums) {
        super(enums);
    }
}