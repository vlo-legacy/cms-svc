package vn.f19.truecaller.app.domain.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TermPolicyRequest {
    private String id;

    @NotBlank(message = "Phiên bản không được để trống")
    private Integer version;

    @NotNull(message = "Tên chính sách không được để trống!")
    @Size(max = 255, message = "Tên chính sách không được quá 255 ký tự!")
    private String name;

    @NotNull(message = "Tên chính sách không được để trống!")
    private String content;
    
    @NotNull(message = "Loại chính sách")
    private PolicyType type;
}
