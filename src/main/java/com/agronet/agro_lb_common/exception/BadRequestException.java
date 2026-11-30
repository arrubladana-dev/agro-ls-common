package com.agronet.agro_lb_common.exception;

public class BadRequestException extends GlobalException {

    public BadRequestException(String message) {
        super(message, 400);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, 400, cause);
    }
}
