package vn.f19.truecaller.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.entity.TermPolicy;

import java.util.List;
import java.util.Optional;

@Repository
public interface TermPolicyRepository extends JpaRepository<TermPolicy, Long> {
    Optional<TermPolicy> findByVersionAndIsActive(Integer version, boolean isActive);

    Page<TermPolicy> findAllByIsActive(Boolean isActive, Pageable pageable);

    @Query("SELECT tp FROM TermPolicy tp")
    Page<TermPolicy> getAll(Pageable pageable);
}
