package vn.f19.vlo.fw.web.rest.base;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.io.Serializable;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class BaseResponse<T> implements Serializable {
    private T data;
    private int code;
    private String message;
    private boolean success = true;

    public BaseResponse(T data, int code, String message) {
        this.data = data;
        this.code = code;
        this.message = message;
    }

    public BaseResponse(T data, int code, String message, boolean success) {
        this.data = data;
        this.code = code;
        this.message = message;
        this.success = success;
    }

    public BaseResponse(boolean success, String message, T data, int code) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.code = code;
    }

    public static <T> BaseResponse<T> ok() {
        return new BaseResponse<>(null, HttpStatus.OK.value(), "Success");
    }

    public static <T> BaseResponse<T> ok(T data) {
        return new BaseResponse<>(true, "Success", data, HttpStatus.OK.value());
    }

    public static <T> BaseResponse<T> created() {
        return new BaseResponse<>(null, HttpStatus.CREATED.value(), "Created");
    }

    public static <T> BaseResponse<T> created(T data) {
        return new BaseResponse<>(data, HttpStatus.CREATED.value(), "Created");
    }

    public static <T> BaseResponse<T> badRequest() {
        return new BaseResponse<>(null, HttpStatus.BAD_REQUEST.value(), "Error", false);
    }

    public static <T> BaseResponse<T> badRequest(T data, String message) {
        return new BaseResponse<>(data, HttpStatus.BAD_REQUEST.value(), message, false);
    }

    public static <T> BaseResponse<T> internalServerError() {
        return new BaseResponse<>(null, HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error", false);
    }

    public static <T> BaseResponse<T> internalServerError(T data, String message) {
        return new BaseResponse<>(data, HttpStatus.INTERNAL_SERVER_ERROR.value(), message, false);
    }

    public static <T> BaseResponse<T> forbidden(T data, String message) {
        return new BaseResponse<>(data, HttpStatus.FORBIDDEN.value(), message, false);
    }

    public static <T> BaseResponse<T> error(T data, int code, String message) {
        return new BaseResponse<>(data, code, message, false);
    }

    public static BaseResponse<?> notFound(Object o, String message) {
        return new BaseResponse<>(null, HttpStatus.NOT_FOUND.value(), message, false);
    }

    public static <T> BaseResponse<T> toManyRequests(String message) {
        return new BaseResponse<>(null, HttpStatus.TOO_MANY_REQUESTS.value(), message, false);
    }

    public boolean isSuccess() {
        return success;
    }
}
