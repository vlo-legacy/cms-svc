package vn.f19.truecaller.app.domain.payload.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@Schema(description = "Filter request for family relationships")
public class FamilyRelationshipFilterRequest {
    @Schema(description = "Name of the family relationship")
    private String name;

    @Schema(description = "Code of the family relationship")
    private String code;

    @Schema(description = "Status of the family relationship")
    private Status status;
} 