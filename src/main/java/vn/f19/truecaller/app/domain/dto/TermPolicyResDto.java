package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TermPolicyResDto {
    private String id;
    private String name;
    private Integer version;
    private List<PolicyContentDto> contents;
    private PolicyType type;
    private PolicyStatus status;
}
