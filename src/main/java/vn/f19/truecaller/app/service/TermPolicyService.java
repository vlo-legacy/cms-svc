package vn.f19.truecaller.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.app.domain.dto.PaginateDataDto;
import vn.f19.truecaller.app.domain.dto.TermPolicyResDto;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.app.domain.payload.request.SearchPolicyRequest;

public interface TermPolicyService {
    PaginateDataDto<TermPolicyResDto> getTermPolicies(Pageable pageable);

    PaginateDataDto<TermPolicyResDto> getLists(SearchPolicyRequest searchPolicyRequest, Pageable pageable);

    String detail(Integer version);

    String save(TermPolicyRequest termPolicyRequest);

    String update(TermPolicyRequest termPolicyRequest, String id);

    void changeStatus(String id);

    void delete(String id);
}
