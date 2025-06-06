package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CountryResDto {
    private String id;
    private String name;
    private String code;
    private String phoneCode;
    private String imageUrl;
    private Status status;
} 