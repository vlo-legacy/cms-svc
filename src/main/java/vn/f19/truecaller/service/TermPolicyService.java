package vn.f19.truecaller.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.dto.PaginatedResponseDto;
import vn.f19.truecaller.dto.ResponseDto;
import vn.f19.truecaller.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.entity.TermPolicy;

public interface TermPolicyService {
    PaginatedResponseDto<TermPolicy> getTermPolicies(Pageable pageable);

    PaginatedResponseDto<TermPolicy> getLists(Pageable pageable);

    ResponseDto detail(Integer version);

    ResponseDto save(TermPolicyReqDto termPolicyReqDto);

    ResponseDto update(TermPolicyReqDto termPolicyReqDto, Long id);

    void changeStatus(Long id);

    void delete(Long id);
}
