package vn.f19.truecaller.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.dto.PaginateDataDto;
import vn.f19.truecaller.dto.ResponseDto;
import vn.f19.truecaller.dto.req.SearchPolicyReqDto;
import vn.f19.truecaller.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.entity.TermPolicy;

public interface TermPolicyService {
    ResponseDto getTermPolicies(Pageable pageable);

    ResponseDto getLists(SearchPolicyReqDto searchPolicyReqDto, Pageable pageable);

    String detail(Integer version);

    ResponseDto save(TermPolicyReqDto termPolicyReqDto);

    ResponseDto update(TermPolicyReqDto termPolicyReqDto, String id);

    void changeStatus(String id);

    void delete(String id);
}
