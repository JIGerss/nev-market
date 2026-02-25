package team.glhf.nev.exception;

import team.glhf.nev.enumeration.HttpCodeEnum;

/**
 * @author Steveny
 * @since 2023/10/6
 */
public class UserException extends NevException {
    public UserException(HttpCodeEnum enums) {
        super(enums);
    }
}
