package vn.f19.truecaller.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.fw.web.rest.base.ResponseDto;
import vn.f19.truecaller.app.domain.dto.req.SearchPolicyReqDto;
import vn.f19.truecaller.app.domain.dto.req.TermPolicyReqDto;

public interface TermPolicyService {
    ResponseDto getTermPolicies(Pageable pageable);

    ResponseDto getLists(SearchPolicyReqDto searchPolicyReqDto, Pageable pageable);

    String detail(Integer version);

    ResponseDto save(TermPolicyReqDto termPolicyReqDto);

    ResponseDto update(TermPolicyReqDto termPolicyReqDto, String id);

    void changeStatus(String id);

    void delete(String id);
}
