package vn.f19.truecaller.app.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.Status;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Social Media Link Response DTO")
public class SocialMediaLinkResDto {
    @Schema(description = "Unique identifier of the social media link", example = "550e8400-e29b-41d4-a716-446655440000")
    private UUID id;

    @Schema(description = "Name of the social media platform", example = "Facebook")
    private String name;

    @Schema(description = "Code of the social media platform", example = "FB")
    private String code;

    @Schema(description = "Description of the social media platform", example = "Facebook social media platform")
    private String description;

    @Schema(description = "URL of the social media platform icon", example = "https://example.com/icons/facebook.png")
    private String iconUrl;

    @Schema(description = "Status of the social media link", example = "ACTIVE")
    private Status status;
} 