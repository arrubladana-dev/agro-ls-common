package com.agronet.agro_lb_common.exception;

public class UnauthorizedException extends GlobalException {

    public UnauthorizedException(String message) {
        super(message, 401);
    }

    public UnauthorizedException(String message, Throwable cause) {
        super(message, 401, cause);
    }
}
