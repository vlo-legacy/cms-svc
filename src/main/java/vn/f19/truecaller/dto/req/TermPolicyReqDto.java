package vn.f19.truecaller.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TermPolicyReqDto {
    private Long id;

    @NotBlank(message = "Phiên bản không được để trống")
    private Integer version;

    @NotNull(message = "Tên chính sách không được để trống!")
    @Size(max = 255, message = "Tên chính sách không được quá 255 ký tự!")
    private String policyName;

    @NotNull(message = "Tên chính sách không được để trống!")
    private String content;
    private Boolean isActive;
}
