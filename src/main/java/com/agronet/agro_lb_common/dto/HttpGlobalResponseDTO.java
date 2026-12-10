package com.agronet.agro_lb_common.dto;

import lombok.Data;

@Data
public class HttpGlobalResponseDTO<T> {

    private String message;

    private Boolean success;

    private T data;
}
