package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TermPolicyResDto {
    private String id;
    private String name;
    private Integer version;
    private String content;
    private PolicyType type;
    private PolicyStatus status;
}
