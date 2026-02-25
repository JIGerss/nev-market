package team.glhf.nev.exception;

import team.glhf.nev.enumeration.HttpCodeEnum;

/**
 * Salus Business Exception
 *
 * @author Steveny
 * @since 2023/10/6
 */
@SuppressWarnings("unused")
public class NevException extends RuntimeException {
    private final Integer code;

    public NevException(HttpCodeEnum enums) {
        super(enums.getMessage());
        this.code = enums.getCode();
    }

    public NevException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }
}
