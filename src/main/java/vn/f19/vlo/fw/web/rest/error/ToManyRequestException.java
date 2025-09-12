package vn.f19.vlo.fw.web.rest.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
public class ToManyRequestException extends RuntimeException {
    public ToManyRequestException(String message) {
        super(message);
    }
}
