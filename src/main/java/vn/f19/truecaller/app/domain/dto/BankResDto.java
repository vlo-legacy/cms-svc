package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BankResDto {
    private String id;
    private String name;
    private String code;
    private String swiftCode;
    private String imageUrl;
    private Status status;
} 