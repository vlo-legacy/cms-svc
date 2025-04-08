package vn.f19.contrast.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryGroupDTO {
    
    @Schema(description = "Page number", defaultValue = "0")
    private int page = 0;

    @Schema(description = "Page size", defaultValue = "10")
    private int size = 10;

    @Schema(description = "Filter by group name")
    private String name;
} 