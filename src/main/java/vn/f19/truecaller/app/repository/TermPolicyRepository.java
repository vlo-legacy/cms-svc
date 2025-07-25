package vn.f19.truecaller.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.TermPolicy;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TermPolicyRepository extends JpaRepository<TermPolicy, UUID>, JpaSpecificationExecutor<TermPolicy> {
    Page<TermPolicy> findAll(Specification<TermPolicy> spec, Pageable pageable);

    Optional<TermPolicy> findByStatusAndType(PolicyStatus status, PolicyType type);

    Optional<TermPolicy> findByTypeAndStatus(PolicyType type, PolicyStatus status);

    Page<TermPolicy> findAllByStatus(PolicyStatus status, Pageable pageable);
}
