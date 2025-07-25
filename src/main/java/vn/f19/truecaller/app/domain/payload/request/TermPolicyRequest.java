package vn.f19.truecaller.app.domain.payload.request;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.PolicyType;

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

    @NotNull(message = "Danh sách nội dung không được để trống!")
    @Size(min = 1, message = "Phải có ít nhất một nội dung chính sách!")
    @Valid
    private List<PolicyContentRequest> contents;
    
    @NotNull(message = "Loại chính sách")
    private PolicyType type;
}
