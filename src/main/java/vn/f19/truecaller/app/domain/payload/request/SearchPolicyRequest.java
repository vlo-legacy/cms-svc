package vn.f19.truecaller.app.domain.payload.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchPolicyRequest {
    private String keySearch;
    private String version;
    private String startDate;
    private String endDate;
    private PolicyType policyType;
    private PolicyStatus status;
}
