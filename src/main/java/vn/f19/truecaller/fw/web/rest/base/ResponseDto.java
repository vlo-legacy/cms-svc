package vn.f19.truecaller.fw.web.rest.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDto {
    private String message;
    private Integer code;
    private Object data;

    public ResponseDto(Object data) {
        this.data = data;
        this.message = "OK";
        this.code = 200;
    }
}
