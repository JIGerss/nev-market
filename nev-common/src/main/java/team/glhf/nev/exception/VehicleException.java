package team.glhf.nev.exception;

import team.glhf.nev.enumeration.HttpCodeEnum;

/**
 * @author Steveny
 * @since 2026/1/20
 */
public class VehicleException extends NevException {
    public VehicleException(HttpCodeEnum enums) {
        super(enums);
    }
}
