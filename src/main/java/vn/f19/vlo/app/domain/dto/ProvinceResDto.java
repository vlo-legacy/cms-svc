package vn.f19.vlo.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.vlo.app.common.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProvinceResDto {
    private String id;
    private String name;
    private String code;
    private Status status;
    private String note;
} 