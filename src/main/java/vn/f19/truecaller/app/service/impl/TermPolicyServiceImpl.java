package vn.f19.truecaller.app.service.impl;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.PaginateDataDto;
import vn.f19.truecaller.app.domain.dto.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.Audit;
import vn.f19.truecaller.app.domain.entity.TermPolicy;
import vn.f19.truecaller.app.domain.mapper.TermPolicyMapper;
import vn.f19.truecaller.app.domain.payload.request.PolicyChangeStatus;
import vn.f19.truecaller.app.domain.payload.request.SearchPolicyRequest;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.app.repository.TermPolicyRepository;
import vn.f19.truecaller.app.service.TermPolicyService;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TermPolicyServiceImpl implements TermPolicyService {
    private final TermPolicyMapper termPolicyMapper;
    private final TermPolicyRepository termPolicyRepository;

    @Override
    public PagingResponse<TermPolicyResDto> getTermPolicies(Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository.findAllByStatus(PolicyStatus.ACTIVE, pageable);
        List<TermPolicyResDto> termPoliciesDto = termPolicyMapper.toResDto(termPolicies.getContent());
        return new PagingResponse<>(termPolicies, termPoliciesDto);
    }

    @Override
    public PagingResponse<TermPolicyResDto> getLists(SearchPolicyRequest searchPolicyRequest, Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository
                .findAll(termPolicySpecification(searchPolicyRequest), pageable);
        List<TermPolicyResDto> termPoliciesDto = termPolicyMapper.toResDto(termPolicies.getContent());
        return new PagingResponse<>(termPolicies, termPoliciesDto);
    }

    @Override
    public String detail(PolicyType policyType) {
        TermPolicy termPolicy = termPolicyRepository.findByTypeAndStatus(policyType, PolicyStatus.ACTIVE)
                .orElseThrow(() -> new RuntimeException("Không có chính sách " + policyType + " đang hiện hành"));

        String contentBuilder = String
                .format("<html><head><meta charset=\"utf-8\" /><title>%s</title></head><body>%s</body></html>", termPolicy.getName(), termPolicy.getContent());

        termPolicy.setContent(contentBuilder);
        return termPolicy.getContent();
    }

    @Override
    public String save(TermPolicyRequest termPolicyRequest) {
        TermPolicy termPolicy = termPolicyMapper.toEntity(termPolicyRequest);
        termPolicyRepository.save(termPolicy);
        return termPolicy.getId().toString();
    }

    @Override
    public String update(TermPolicyRequest termPolicyRequest, UUID id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chính sách: " + id));
        termPolicyMapper.partialUpdate(termPolicy, termPolicyRequest);
        termPolicyRepository.save(termPolicy);
        return termPolicy.getId().toString();
    }

    @Override
    public void changeStatus(UUID id, PolicyChangeStatus policyChangeStatus) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chính sách: " + id));

        if (policyChangeStatus.getStatus().equals(PolicyStatus.ACTIVE)) {
            TermPolicy existPolicySameType = termPolicyRepository.findByStatusAndType(PolicyStatus.ACTIVE, termPolicy.getType()).orElse(null);

            if (existPolicySameType != null) {
                throw new RuntimeException("Đang có chính sách cùng loại đang hiện hành !");
            }
        }

        termPolicy.setStatus(policyChangeStatus.getStatus());
        termPolicyRepository.save(termPolicy);
    }

    @Override
    public void delete(UUID id) {
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chính sách: " + id));
        termPolicy.setStatus(PolicyStatus.DELETED);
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

            if (searchPolicyRequest.getPolicyType() != null) {
                predicates.add(criteriaBuilder.equal(root.get(TermPolicy.Fields.type), searchPolicyRequest.getPolicyType()));
            }

            if (searchPolicyRequest.getStatus() != null) {
                predicates.add(criteriaBuilder.equal(root.get(TermPolicy.Fields.status), searchPolicyRequest.getStatus()));
            }

            predicates.add(criteriaBuilder.notEqual(root.get(TermPolicy.Fields.status), PolicyStatus.DELETED));
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    public static Timestamp convertStringToTimestamp(String dateString) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        return new Timestamp(dateFormat.parse(dateString).getTime());
    }
}
