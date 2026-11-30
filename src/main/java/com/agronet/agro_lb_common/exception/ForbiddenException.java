package com.agronet.agro_lb_common.exception;

public class ForbiddenException extends GlobalException {

    public ForbiddenException(String message) {
        super(message, 403);
    }

    public ForbiddenException(String message, Throwable cause) {
        super(message, 403, cause);
    }
}
