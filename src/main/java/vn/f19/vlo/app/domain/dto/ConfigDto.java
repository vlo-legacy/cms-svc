package vn.f19.vlo.app.domain.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.vlo.app.common.enums.Status;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConfigDto {
    private UUID id;

    @NotEmpty
    private String key;
    @NotEmpty
    private String value;
    private String description;
    private Status status = Status.ACTIVE;
}
