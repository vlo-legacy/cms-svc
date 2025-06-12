package vn.f19.truecaller.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.entity.FamilyRelationship;

import java.util.UUID;

@Repository
public interface FamilyRelationshipRepository extends JpaRepository<FamilyRelationship, UUID>, JpaSpecificationExecutor<FamilyRelationship> {
    Page<FamilyRelationship> findAllByStatus(Status status, Pageable pageable);
}