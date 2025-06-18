package vn.f19.truecaller.app.domain.payload.request;

import lombok.Data;
import vn.f19.truecaller.app.common.enums.PolicyStatus;

@Data
public class PolicyChangeStatus {
    private PolicyStatus status;
}
