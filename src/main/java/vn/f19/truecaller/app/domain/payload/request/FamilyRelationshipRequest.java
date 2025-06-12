package vn.f19.truecaller.app.domain.payload.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Family Relationship Request DTO")
public class FamilyRelationshipRequest {
    @Schema(description = "Name of the family relationship", example = "Father", required = true)
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(description = "Code of the family relationship", example = "FATHER", required = true)
    @NotBlank(message = "Code is required")
    private String code;

    @Schema(description = "Description of the family relationship", example = "Father relationship type")
    private String description;
} 