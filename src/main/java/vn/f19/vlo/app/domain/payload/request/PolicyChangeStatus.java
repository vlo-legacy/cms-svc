package vn.f19.vlo.app.domain.payload.request;

import lombok.Data;
import vn.f19.vlo.app.common.enums.PolicyStatus;

@Data
public class PolicyChangeStatus {
    private PolicyStatus status;
}
