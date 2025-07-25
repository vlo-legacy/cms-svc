package vn.f19.truecaller.app.service.impl;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;
import vn.f19.truecaller.app.config.enums.Language;
import vn.f19.truecaller.app.domain.dto.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.Audit;
import vn.f19.truecaller.app.domain.entity.PolicyContent;
import vn.f19.truecaller.app.domain.entity.TermPolicy;
import vn.f19.truecaller.app.domain.mapper.TermPolicyMapper;
import vn.f19.truecaller.app.domain.payload.request.PolicyChangeStatus;
import vn.f19.truecaller.app.domain.payload.request.PolicyContentRequest;
import vn.f19.truecaller.app.domain.payload.request.SearchPolicyRequest;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.app.repository.PolicyContentRepository;
import vn.f19.truecaller.app.repository.TermPolicyRepository;
import vn.f19.truecaller.app.service.TermPolicyService;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TermPolicyServiceImpl implements TermPolicyService {
    private final TermPolicyMapper termPolicyMapper;
    private final TermPolicyRepository termPolicyRepository;
    private final PolicyContentRepository policyContentRepository;

    @Override
    public PagingResponse<TermPolicyResDto> getTermPolicies(Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository.findAllByStatus(PolicyStatus.ACTIVE, pageable);
        List<TermPolicyResDto> termPoliciesDto = termPolicyMapper.toResDto(termPolicies.getContent());
        return new PagingResponse<>(termPolicies, termPoliciesDto);
    }

    @Override
    @Transactional(readOnly = true)
    public PagingResponse<TermPolicyResDto> getLists(SearchPolicyRequest searchPolicyRequest, Pageable pageable) {
        Page<TermPolicy> termPolicies = termPolicyRepository
                .findAll(termPolicySpecification(searchPolicyRequest), pageable);
        List<TermPolicyResDto> termPoliciesDto = termPolicyMapper.toResDto(termPolicies.getContent());
        return new PagingResponse<>(termPolicies, termPoliciesDto);
    }

    @Override
    public String detail(PolicyType policyType, String languageCode) {
        if (languageCode == null || languageCode.isBlank()) languageCode = Language.VI.getCode();
        TermPolicy termPolicy = termPolicyRepository.findByTypeAndStatus(policyType, PolicyStatus.ACTIVE)
                .orElseThrow(() -> new RuntimeException("Không có chính sách " + policyType + " đang hiện hành"));
        PolicyContent content = policyContentRepository.findByPolicyIdAndLanguageCode(termPolicy.getId(), languageCode)
                .stream().findFirst().orElse(null);
        if (content == null) {
            content = policyContentRepository
                    .findByPolicyIdAndLanguageCode(termPolicy.getId(), Language.VI.getCode()).stream().findFirst().orElse(null);
        }
        return String.format("<html><head><meta charset=\"utf-8\" /><title>%s</title></head><body>%s</body></html>", termPolicy.getName(), content != null ? content.getContent() : "");
    }

    @Override
    @Transactional
    public String save(TermPolicyRequest termPolicyRequest) {
        validateContent(termPolicyRequest);
        TermPolicy termPolicy = termPolicyMapper.toEntity(termPolicyRequest);
        termPolicyRepository.save(termPolicy);
        for (PolicyContentRequest req : termPolicyRequest.getContents()) {
            PolicyContent pc = new PolicyContent();
            pc.setPolicy(termPolicy);
            pc.setLanguageCode(req.getLanguageCode());
            pc.setContent(req.getContent());
            policyContentRepository.save(pc);
        }
        return termPolicy.getId().toString();
    }

    @Override
    @Transactional
    public String update(TermPolicyRequest termPolicyRequest, UUID id) {
        validateContent(termPolicyRequest);
        TermPolicy termPolicy = termPolicyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chính sách: " + id));
        termPolicyMapper.partialUpdate(termPolicy, termPolicyRequest);
        termPolicyRepository.save(termPolicy);
        for (PolicyContentRequest req : termPolicyRequest.getContents()) {
            Optional<PolicyContent> policyContentOptional = policyContentRepository.findByPolicyIdAndLanguageCode(id, req.getLanguageCode());
            PolicyContent pc;
            pc = policyContentOptional.orElseGet(PolicyContent::new);
            pc.setPolicy(termPolicy);
            pc.setLanguageCode(req.getLanguageCode());
            pc.setContent(req.getContent());
            policyContentRepository.save(pc);
        }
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
                        criteriaBuilder.like(root.get(TermPolicy.Fields.name), "%" + searchPolicyRequest.getKeySearch() + "%")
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

    private void validateContent(TermPolicyRequest termPolicyRequest) {
        if (termPolicyRequest.getContents() == null || termPolicyRequest.getContents().isEmpty()) {
            throw new RuntimeException("Không có nội dung chính sách!");
        }
        for (PolicyContentRequest req : termPolicyRequest.getContents()) {
            if (req.getLanguageCode() == null || req.getLanguageCode().isBlank()) {
                throw new RuntimeException("Không có languageCode!");
            }
        }
    }
}
