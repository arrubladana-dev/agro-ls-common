package com.agronet.agro_lb_common.exception;

public class GlobalException extends RuntimeException {

    private final int status;

    public GlobalException(String message, int status) {
        super(message);
        this.status = status;
    }

    public GlobalException(String message, int status, Throwable cause) {
        super(message, cause);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}
