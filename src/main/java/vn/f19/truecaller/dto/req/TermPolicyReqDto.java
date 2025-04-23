package vn.f19.truecaller.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
public class TermPolicyReqDto {
    private Long id;

    @NotBlank(message = "Phiên bản không được để trống")
    private Integer version;

    @NotNull(message = "Tên chính sách không được để trống!")
    @Size(max = 255, message = "Tên chính sách không được quá 255 ký tự!")
    private String policyName;

    @NotNull(message = "Tên chính sách không được để trống!")
    private String content;

    private boolean active = true;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
