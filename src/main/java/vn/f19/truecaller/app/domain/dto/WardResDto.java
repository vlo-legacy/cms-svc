package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WardResDto {
    private String id;
    private Integer orderIndex;
    private String name;
    private String code;
    private String note;
    private Status status;
    private String provinceCode;
} 