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
public class WardRequest {
    private Integer orderIndex;

    @NotBlank(message = "Tên phường/xã không được để trống!")
    @Size(max = 255, message = "Tên phường/xã không được quá 255 ký tự!")
    private String name;

    @NotBlank(message = "Mã phường/xã không được để trống!")
    @Size(max = 50, message = "Mã phường/xã không được quá 50 ký tự!")
    private String code;

    @Size(max = 500, message = "Ghi chú không được quá 500 ký tự!")
    private String note;

    private Status status;
    private String provinceCode;
} 