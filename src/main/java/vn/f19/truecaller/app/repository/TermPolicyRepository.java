package vn.f19.truecaller.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.domain.dto.res.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.TermPolicy;

import java.util.Optional;

@Repository
public interface TermPolicyRepository extends JpaRepository<TermPolicy, String>, JpaSpecificationExecutor<TermPolicy> {
    Optional<TermPolicy> findByVersionAndStatus(Integer version, boolean isActive);

    @Query("SELECT new vn.f19.truecaller.app.domain.dto.res.TermPolicyResDto(tp.id, tp.policyName, tp.version, tp.content, tp.status, tp.createdDate) " +
            "FROM TermPolicy tp WHERE tp.status = true")
    Page<TermPolicyResDto> findAllByStatus(Pageable pageable);

    Page<TermPolicy> findAll(Specification<TermPolicy> spec, Pageable pageable);
}
