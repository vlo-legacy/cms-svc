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
@Schema(description = "Family Relationship Response DTO")
public class FamilyRelationshipResDto {
    @Schema(description = "Unique identifier of the family relationship", example = "550e8400-e29b-41d4-a716-446655440000")
    private UUID id;

    @Schema(description = "Name of the family relationship", example = "Father")
    private String name;

    @Schema(description = "Code of the family relationship", example = "FATHER")
    private String code;

    @Schema(description = "Description of the family relationship", example = "Father relationship type")
    private String description;

    @Schema(description = "Status of the family relationship", example = "ACTIVE")
    private Status status;
} 