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
public class ProvinceRequest {
    private String id;

    @NotBlank(message = "Tên tỉnh/thành phố không được để trống!")
    @Size(max = 255, message = "Tên tỉnh/thành phố không được quá 255 ký tự!")
    private String name;

    @NotBlank(message = "Mã tỉnh/thành phố không được để trống!")
    @Size(max = 10, message = "Mã tỉnh/thành phố không được quá 10 ký tự!")
    private String code;

    private Status status;

    @Size(max = 500, message = "Chú thích không được quá 500 ký tự!")
    private String note;
} 