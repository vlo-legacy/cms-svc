package vn.f19.truecaller.app.domain.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CountryRequest {
    private String id;

    @NotBlank(message = "Tên quốc gia không được để trống!")
    @Size(max = 255, message = "Tên quốc gia không được quá 255 ký tự!")
    private String name;

    @NotBlank(message = "Mã quốc gia không được để trống!")
    @Size(max = 10, message = "Mã quốc gia không được quá 10 ký tự!")
    private String code;

    @Pattern(regexp = "^\\+[0-9]{1,4}$", message = "Mã điện thoại phải bắt đầu bằng dấu '+' và theo sau là 1-4 chữ số!")
    @Size(max = 10, message = "Mã điện thoại không được quá 10 ký tự!")
    private String phoneCode;

    @Size(max = 500, message = "URL hình ảnh không được quá 500 ký tự!")
    private String imageUrl;

    private Status status;
} 