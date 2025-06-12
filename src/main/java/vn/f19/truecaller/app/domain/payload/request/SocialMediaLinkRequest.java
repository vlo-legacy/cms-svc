package vn.f19.truecaller.app.domain.payload.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Social Media Link Request DTO")
public class SocialMediaLinkRequest {
    @Schema(description = "Name of the social media platform", example = "Facebook", required = true)
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(description = "Code of the social media platform", example = "FB", required = true)
    @NotBlank(message = "Code is required")
    private String code;

    @Schema(description = "Description of the social media platform", example = "Facebook social media platform")
    private String description;

    @Schema(description = "URL of the social media platform icon", example = "https://example.com/icons/facebook.png")
    private String iconUrl;
} 