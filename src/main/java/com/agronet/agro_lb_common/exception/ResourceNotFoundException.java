package com.agronet.agro_lb_common.exception;

public class ResourceNotFoundException extends GlobalException {

    public ResourceNotFoundException(String message) {
        super(message, 404);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, 404, cause);
    }
}
