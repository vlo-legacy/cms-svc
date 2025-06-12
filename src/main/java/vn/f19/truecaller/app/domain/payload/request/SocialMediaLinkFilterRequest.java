package vn.f19.truecaller.app.domain.payload.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@Schema(description = "Filter request for social media links")
public class SocialMediaLinkFilterRequest {
    @Schema(description = "Name of the social media link")
    private String name;

    @Schema(description = "Code of the social media link")
    private String code;

    @Schema(description = "Status of the social media link")
    private Status status;
} 