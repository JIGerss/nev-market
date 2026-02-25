package team.glhf.nev.exception;

import team.glhf.nev.enumeration.HttpCodeEnum;

/**
 * @author Steveny
 * @since 2026/1/21
 */
public class OrderException extends NevException {
    public OrderException(HttpCodeEnum enums) {
        super(enums);
    }
}
