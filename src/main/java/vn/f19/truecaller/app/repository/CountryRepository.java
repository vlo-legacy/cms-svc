package vn.f19.truecaller.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.entity.Country;

import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<Country, String>, JpaSpecificationExecutor<Country> {
    Optional<Country> findByCodeAndStatus(String code, Status status);

    @Query("SELECT c FROM Country c WHERE c.status = 1")
    Page<Country> findAllByStatus(Pageable pageable);

    Page<Country> findAll(Specification<Country> spec, Pageable pageable);
} 