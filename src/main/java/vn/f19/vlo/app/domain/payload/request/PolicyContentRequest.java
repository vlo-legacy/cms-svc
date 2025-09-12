package vn.f19.vlo.app.domain.payload.request;

import lombok.*;
import jakarta.validation.constraints.NotBlank;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PolicyContentRequest {
    @NotBlank(message = "languageCode không được để trống!")
    private String languageCode;
    @NotBlank(message = "Nội dung chính sách không được để trống!")
    private String content;
} 