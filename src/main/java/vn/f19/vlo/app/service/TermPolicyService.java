package vn.f19.vlo.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.vlo.app.common.enums.PolicyStatus;
import vn.f19.vlo.app.common.enums.PolicyType;
import vn.f19.vlo.app.domain.dto.PaginateDataDto;
import vn.f19.vlo.app.domain.dto.TermPolicyResDto;
import vn.f19.vlo.app.domain.payload.request.PolicyChangeStatus;
import vn.f19.vlo.app.domain.payload.request.TermPolicyRequest;
import vn.f19.vlo.app.domain.payload.request.SearchPolicyRequest;
import vn.f19.vlo.fw.web.rest.base.PagingResponse;

import java.util.UUID;

public interface TermPolicyService {
    PagingResponse<TermPolicyResDto> getTermPolicies(Pageable pageable);

    PagingResponse<TermPolicyResDto> getLists(SearchPolicyRequest searchPolicyRequest, Pageable pageable);

    String detail(PolicyType policyType, String languageCode);

    String save(TermPolicyRequest termPolicyRequest);

    String update(TermPolicyRequest termPolicyRequest, UUID id);

    void changeStatus(UUID id, PolicyChangeStatus policyChangeStatus);

    void delete(UUID id);
}
