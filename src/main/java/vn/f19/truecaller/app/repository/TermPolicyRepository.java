package vn.f19.truecaller.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.TermPolicy;

import java.util.Optional;

@Repository
public interface TermPolicyRepository extends JpaRepository<TermPolicy, String>, JpaSpecificationExecutor<TermPolicy> {
    Optional<TermPolicy> findByVersionAndStatus(String version, Status status);

    @Query("SELECT tp " +
            "FROM TermPolicy tp WHERE tp.status = 1")
    Page<TermPolicy> findAllByStatus(Pageable pageable);

    Page<TermPolicy> findAll(Specification<TermPolicy> spec, Pageable pageable);
}
