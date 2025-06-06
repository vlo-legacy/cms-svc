package vn.f19.truecaller.app.service.impl;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.PaginateDataDto;
import vn.f19.truecaller.app.domain.dto.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.Audit;
import vn.f19.truecaller.app.domain.entity.TermPolicy;
import vn.f19.truecaller.app.domain.mapper.TermPolicyMapper;
import vn.f19.truecaller.app.domain.payload.request.SearchPolicyRequest;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.app.repository.TermPolicyRepository;
import vn.f19.truecaller.app.service.TermPolicyService;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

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
    public PaginateDataDto<TermPolicyResDto> getTermPolicies(Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository.findAllByStatus(pageable);
        List<TermPolicyResDto> termPoliciesDto = termPolicyMapper.toResDto(termPolicies.getContent());
        return new PaginateDataDto<>(termPolicies, termPoliciesDto);
    }

    @Override
    public PaginateDataDto<TermPolicyResDto> getLists(SearchPolicyRequest searchPolicyRequest, Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository
                .findAll(termPolicySpecification(searchPolicyRequest), pageable);
        List<TermPolicyResDto> termPoliciesDto = termPolicyMapper.toResDto(termPolicies.getContent());
        return new PaginateDataDto<>(termPolicies, termPoliciesDto);
    }

    @Override
    public String detail(String version) {
        TermPolicy termPolicy = termPolicyRepository.findByVersionAndStatus(version, Status.ACTIVE)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chính sách"));
        termPolicy.setContent("<body><html>" + termPolicy.getContent() + "</body></html>");
        return termPolicy.getContent();
    }

    @Override
    public String save(TermPolicyRequest termPolicyRequest) {
        TermPolicy termPolicy = termPolicyMapper.toEntity(termPolicyRequest);
        termPolicyRepository.save(termPolicy);
        return termPolicy.getId().toString();
    }

    @Override
    public String update(TermPolicyRequest termPolicyRequest, String id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chính sách: " + id));
        termPolicyMapper.partialUpdate(termPolicy, termPolicyRequest);
        termPolicyRepository.save(termPolicy);
        return termPolicy.getId().toString();
    }

    @Override
    public void changeStatus(String id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chính sách: " + id));
        termPolicy.setStatus(termPolicy.getStatus().equals(Status.INACTIVE) ? Status.ACTIVE : Status.INACTIVE);
        termPolicyRepository.save(termPolicy);
    }

    @Override
    public void delete(String id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chính sách: " + id));
        termPolicy.setStatus(Status.DELETED);
        termPolicyRepository.save(termPolicy);
    }

    private static Specification<TermPolicy> termPolicySpecification(SearchPolicyRequest searchPolicyRequest) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (searchPolicyRequest.getKeySearch() != null && !searchPolicyRequest.getKeySearch().isEmpty()) {
                predicates.add(criteriaBuilder.or(
                        criteriaBuilder.like(root.get(TermPolicy.Fields.name), "%" + searchPolicyRequest.getKeySearch() + "%"),
                        criteriaBuilder.like(root.get(TermPolicy.Fields.content), "%" + searchPolicyRequest.getKeySearch() + "%")
                ));
            }

            if (searchPolicyRequest.getVersion() != null && !searchPolicyRequest.getVersion().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get(TermPolicy.Fields.version), searchPolicyRequest.getVersion()));
            }

            if (searchPolicyRequest.getStartDate() != null) {
                try {
                    predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get(Audit.Fields.createdAt), convertStringToTimestamp(searchPolicyRequest.getStartDate())));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
            }

            if (searchPolicyRequest.getEndDate() != null) {
                try {
                    predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get(Audit.Fields.createdAt), convertStringToTimestamp(searchPolicyRequest.getEndDate())));
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
            }

            if (searchPolicyRequest.getIsActive() != null) {
                predicates.add(criteriaBuilder.equal(root.get(TermPolicy.Fields.status), searchPolicyRequest.getIsActive()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    public static Timestamp convertStringToTimestamp(String dateString) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        return new Timestamp(dateFormat.parse(dateString).getTime());
    }
}
