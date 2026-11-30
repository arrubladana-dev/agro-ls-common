package com.agronet.agro_lb_common.exception;

public class ConflictException extends GlobalException {

    public ConflictException(String message) {
        super(message, 409);
    }

    public ConflictException(String message, Throwable cause) {
        super(message, 409, cause);
    }
}
