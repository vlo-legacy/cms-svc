package vn.f19.truecaller.app.domain.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BankRequest {
    private String id;

    @NotBlank(message = "Tên ngân hàng không được để trống!")
    @Size(max = 255, message = "Tên ngân hàng không được quá 255 ký tự!")
    private String name;

    @NotBlank(message = "Mã ngân hàng không được để trống!")
    @Size(max = 10, message = "Mã ngân hàng không được quá 10 ký tự!")
    private String code;

    @Size(max = 11, message = "Mã SWIFT không được quá 11 ký tự!")
    private String swiftCode;

    @Size(max = 500, message = "URL hình ảnh không được quá 500 ký tự!")
    private String imageUrl;

    private Status status;
} 