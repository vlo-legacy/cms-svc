package vn.f19.vlo.fw.web.rest.error;

import jakarta.annotation.PostConstruct;
import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.TypeMismatchException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.reactive.result.method.annotation.ResponseEntityExceptionHandler;
import vn.f19.vlo.app.common.enums.Env;
import vn.f19.vlo.fw.web.rest.base.BaseResponse;

import java.util.stream.Collectors;

@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
@Slf4j
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

    @Value("${environment:prod}")
    private String env;

    private boolean showDetailMsg = false;

    @PostConstruct
    public void init() {
        if (env.equalsIgnoreCase(Env.DEV.name())) {
            showDetailMsg = true;
        }
    }

    @ExceptionHandler(BadRequestException.class)
    public final ResponseEntity<BaseResponse<?>> handleBadRequestException(BadRequestException ex, WebRequest request) {
        log.error(ex.getMessage());
        String showMsg = showDetailMsg ? ex.getMessage() : "Đầu vào không hợp lệ";
        return ResponseEntity.badRequest().body(BaseResponse.badRequest(null, showMsg));
    }

    @ExceptionHandler
    public final ResponseEntity<BaseResponse<?>> handleToManyRequestsException(ToManyRequestException ex, WebRequest request) {
        log.error("{} {}", request.getHeader("X-Identity-Id"), ex.getMessage());
        String showMsg = showDetailMsg ? ex.getMessage() : "Quá giới hạn truy cập";
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(BaseResponse.toManyRequests(showMsg));
    }

    @ExceptionHandler(NotFoundException.class)
    public final ResponseEntity<BaseResponse<?>> handleNotFoundException(NotFoundException ex, WebRequest request) {
        log.error(ex.getMessage());
        String showMsg = showDetailMsg ? ex.getMessage() : "Không tìm thấy giá trị";
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(BaseResponse.notFound(null, showMsg));
    }

    @ExceptionHandler(ValidationException.class)
    public final ResponseEntity<BaseResponse<?>> handleValidationException(ValidationException ex, WebRequest request) {
        log.error(ex.getMessage());
        String showMsg = showDetailMsg ? ex.getMessage() : "Lỗi kiểm tra dữ liệu";
        return ResponseEntity.badRequest().body(BaseResponse.badRequest(null, showMsg));
    }

    @ExceptionHandler(ForbiddenException.class)
    public final ResponseEntity<BaseResponse<?>> handleForbiddenException(ForbiddenException ex, WebRequest request) {
        log.error(ex.getMessage());
        String showMsg = showDetailMsg ? ex.getMessage() : "Không có quyền truy cập";
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(BaseResponse.forbidden(null, showMsg));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public final ResponseEntity<BaseResponse<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, WebRequest request) {
        log.error(ex.getMessage());
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("|"));
        String showMsg = showDetailMsg ? errorMessage : "Lỗi giá trị đầu vào";
        return ResponseEntity.badRequest().body(BaseResponse.badRequest(null, showMsg));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse<?>> handleGlobalException(Exception ex, WebRequest request) {
        log.error("Exception occurred: {}", ex.getMessage(), ex);

        // Check for specific Spring exceptions and return appropriate status
        if (ex instanceof ValidationException ||
                ex instanceof MissingServletRequestParameterException ||
                ex instanceof MissingRequestHeaderException ||
                ex instanceof TypeMismatchException ||
                ex instanceof MethodArgumentNotValidException ||
                ex instanceof HandlerMethodValidationException) {

            String errorMessage = getErrorMessage(ex);
            String showMsg = showDetailMsg ? errorMessage : "Lỗi hệ thống";
            return ResponseEntity.badRequest().body(BaseResponse.badRequest(null, showMsg));
        }

        if (ex instanceof HttpRequestMethodNotSupportedException) {
            HttpRequestMethodNotSupportedException methodEx = (HttpRequestMethodNotSupportedException) ex;
            String errorMessage = "Method " + methodEx.getMethod() + " is not supported. Supported methods: " +
                    String.join(", ", methodEx.getSupportedMethods());
            return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                    .body(BaseResponse.error(null, HttpStatus.METHOD_NOT_ALLOWED.value(), errorMessage));
        }

        String showMsg = showDetailMsg ? ex.getMessage() : "Lỗi hệ thống";
        // Default to 500 for any other exception
        return ResponseEntity.internalServerError()
                .body(BaseResponse.internalServerError(null, showMsg));
    }

    private String getErrorMessage(Exception ex) {
        if (ex instanceof MissingServletRequestParameterException) {
            return "Missing required parameter: " + ((MissingServletRequestParameterException) ex).getParameterName();
        }
        if (ex instanceof MissingRequestHeaderException) {
            return "Missing required header: " + ((MissingRequestHeaderException) ex).getHeaderName();
        }
        if (ex instanceof TypeMismatchException) {
            TypeMismatchException tmEx = (TypeMismatchException) ex;
            return "Invalid parameter type: " + tmEx.getPropertyName() + " should be " + tmEx.getRequiredType().getSimpleName();
        }
        if (ex instanceof MethodArgumentNotValidException) {
            return ((MethodArgumentNotValidException) ex).getBindingResult()
                    .getFieldErrors()
                    .stream()
                    .map(error -> error.getField() + ": " + error.getDefaultMessage())
                    .collect(Collectors.joining("|"));
        }
        if (ex instanceof HandlerMethodValidationException) {
            return ((HandlerMethodValidationException) ex).getAllErrors()
                    .stream()
                    .map((error ->  {
                        if (error instanceof FieldError) {
                            return ((FieldError) error).getField() + ": " + error.getDefaultMessage();
                        } else {
                            return error.getDefaultMessage();
                        }
                    }))
                    .collect(Collectors.joining(", "));
        }
        return ex.getMessage();
    }
}
