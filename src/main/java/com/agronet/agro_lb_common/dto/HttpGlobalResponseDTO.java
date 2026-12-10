package com.agronet.agro_lb_common.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class HttpGlobalResponseDTO<T> {

    private LocalDateTime timestamp;

    private Integer status;

    private String message;

    private Boolean success;

    private T data;

    private List<FieldErrorDTO> errors;

    private String path;

    public HttpGlobalResponseDTO() {
    }

    public HttpGlobalResponseDTO(LocalDateTime timestamp, Integer status, String message, Boolean success, T data,
            List<FieldErrorDTO> errors, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
        this.success = success;
        this.data = data;
        this.errors = errors;
        this.path = path;
    }

    public static <T> HttpGlobalResponseDTO<T> success(T data) {
        return success(data, null);
    }

    public static <T> HttpGlobalResponseDTO<T> success(T data, String message) {
        return new HttpGlobalResponseDTO<>(LocalDateTime.now(), 200, message, true, data, null, null);
    }

    public static HttpGlobalResponseDTO<Void> error(Integer status, String message, String path,
            List<FieldErrorDTO> errors) {
        return new HttpGlobalResponseDTO<>(LocalDateTime.now(), status, message, false, null, errors, path);
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public List<FieldErrorDTO> getErrors() {
        return errors;
    }

    public void setErrors(List<FieldErrorDTO> errors) {
        this.errors = errors;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
