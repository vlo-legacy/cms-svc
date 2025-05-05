package vn.f19.truecaller.app.service.impl;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.domain.dto.PaginateDataDto;
import vn.f19.truecaller.fw.web.rest.base.ResponseDto;
import vn.f19.truecaller.app.domain.dto.req.SearchPolicyReqDto;
import vn.f19.truecaller.app.domain.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.app.domain.dto.res.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.TermPolicy;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;
import vn.f19.truecaller.app.domain.mapper.TermPolicyMapper;
import vn.f19.truecaller.app.repository.TermPolicyRepository;
import vn.f19.truecaller.app.service.TermPolicyService;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TermPolicyServiceImpl implements TermPolicyService {
    private final TermPolicyMapper termPolicyMapper;
    private final TermPolicyRepository termPolicyRepository;

    @Override
    public ResponseDto getTermPolicies(Pageable pageable) {
        Page<TermPolicyResDto> termPolicies = termPolicyRepository.findAllByStatus(pageable);
        return new ResponseDto(new PaginateDataDto<>(termPolicies));
    }

    @Override
    public ResponseDto getLists(SearchPolicyReqDto searchPolicyReqDto, Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository
                .findAll(termPolicySpecification(searchPolicyReqDto), pageable);
        List<TermPolicyResDto> termPoliciesDto = termPolicyMapper.toResDto(termPolicies.getContent());
        return new ResponseDto(new PaginateDataDto<>(termPolicies, termPoliciesDto));
    }

    @Override
    public String detail(Integer version) {
        TermPolicy termPolicy = termPolicyRepository.findByVersionAndStatus(version, Boolean.TRUE)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chính sách"));
        termPolicy.setContent("<body><html>" + termPolicy.getContent() + "</body></html>");
        return termPolicy.getContent();
    }

    @Override
    public ResponseDto save(TermPolicyReqDto termPolicyReqDto) {
        TermPolicy termPolicy = termPolicyMapper.toEntity(termPolicyReqDto);
        termPolicyRepository.save(termPolicy);
        return new ResponseDto(termPolicy);
    }

    @Override
    public ResponseDto update(TermPolicyReqDto termPolicyReqDto, String id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chính sách: " + id));
        termPolicyMapper.update(termPolicy, termPolicyReqDto);
        termPolicyRepository.save(termPolicy);
        return new ResponseDto(termPolicy);
    }

    @Override
    public void changeStatus(String id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chính sách: " + id));
        termPolicy.setStatus(!termPolicy.getStatus());
        termPolicyRepository.save(termPolicy);
    }

    @Override
    public void delete(String id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chính sách: " + id));
        termPolicy.setStatus(Boolean.FALSE);
        termPolicyRepository.save(termPolicy);
    }

    private static Specification<TermPolicy> termPolicySpecification(SearchPolicyReqDto searchPolicyReqDto) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (searchPolicyReqDto.getKeySearch() != null && !searchPolicyReqDto.getKeySearch().isEmpty()) {
                predicates.add(criteriaBuilder.or(
                        criteriaBuilder.like(root.get("policyName"), "%" + searchPolicyReqDto.getKeySearch() + "%"),
                        criteriaBuilder.like(root.get("content"), "%" + searchPolicyReqDto.getKeySearch() + "%")
                ));
            }

            if (searchPolicyReqDto.getVersion() != null && !searchPolicyReqDto.getVersion().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("version"), searchPolicyReqDto.getVersion()));
            }

            if (searchPolicyReqDto.getStartDate() != null) {
                try {
                    predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("createdDate"), convertStringToTimestamp(searchPolicyReqDto.getStartDate())));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
            }

            if (searchPolicyReqDto.getEndDate() != null) {
                try {
                    predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("createdDate"), convertStringToTimestamp(searchPolicyReqDto.getEndDate())));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
            }

            if (searchPolicyReqDto.getIsActive() != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), searchPolicyReqDto.getIsActive()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    public static Timestamp convertStringToTimestamp(String dateString) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        return new Timestamp(dateFormat.parse(dateString).getTime());
    }
}
