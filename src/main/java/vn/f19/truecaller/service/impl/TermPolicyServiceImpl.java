package vn.f19.truecaller.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.dto.PaginatedResponseDto;
import vn.f19.truecaller.dto.ResponseDto;
import vn.f19.truecaller.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.entity.TermPolicy;
import vn.f19.truecaller.exception.NotFoundException;
import vn.f19.truecaller.mapper.TermPolicyMapper;
import vn.f19.truecaller.repository.TermPolicyRepository;
import vn.f19.truecaller.service.TermPolicyService;

@Service
@RequiredArgsConstructor
public class TermPolicyServiceImpl implements TermPolicyService {
    private final TermPolicyMapper termPolicyMapper;
    private final TermPolicyRepository termPolicyRepository;

    @Override
    public PaginatedResponseDto<TermPolicy> getTermPolicies(Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository.findAllByIsActive(Boolean.TRUE, pageable);
        return new PaginatedResponseDto<>(termPolicies);
    }

    @Override
    public PaginatedResponseDto<TermPolicy> getLists(Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository.getAll(pageable);
        return new PaginatedResponseDto<>(termPolicies);
    }

    @Override
    public ResponseDto detail(Integer version) {
        TermPolicy termPolicy = termPolicyRepository.findByVersionAndIsActive(version, Boolean.TRUE)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chính sách"));
        return new ResponseDto(termPolicy);
    }

    @Override
    public ResponseDto save(TermPolicyReqDto termPolicyReqDto) {
        TermPolicy termPolicy = termPolicyMapper.toEntity(termPolicyReqDto);
        termPolicyRepository.save(termPolicy);
        return new ResponseDto(termPolicy);
    }

    @Override
    public ResponseDto update(TermPolicyReqDto termPolicyReqDto, Long id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chính sách: " + id));
        termPolicyMapper.update(termPolicy, termPolicyReqDto);
        termPolicyRepository.save(termPolicy);
        return new ResponseDto(termPolicy);
    }

    @Override
    public void changeStatus(Long id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chính sách: " + id));
        termPolicy.setIsActive(!termPolicy.getIsActive());
        termPolicyRepository.save(termPolicy);
    }

    @Override
    public void delete(Long id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chính sách: " + id));
        termPolicy.setIsActive(Boolean.FALSE);
        termPolicyRepository.save(termPolicy);
    }
}
