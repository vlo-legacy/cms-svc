package vn.f19.truecaller.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.entity.Bank;

import java.util.Optional;

@Repository
public interface BankRepository extends JpaRepository<Bank, String>, JpaSpecificationExecutor<Bank> {
    Optional<Bank> findByCodeAndStatus(String code, Status status);

    @Query("SELECT b FROM Bank b WHERE b.status = 1")
    Page<Bank> findAllByStatus(Pageable pageable);

    Page<Bank> findAll(Specification<Bank> spec, Pageable pageable);
} 