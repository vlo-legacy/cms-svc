package vn.f19.truecaller.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import vn.f19.truecaller.app.domain.entity.SocialMediaLink;
import vn.f19.truecaller.app.common.enums.Status;

import java.util.UUID;

@Repository
public interface SocialMediaLinkRepository extends JpaRepository<SocialMediaLink, UUID>, JpaSpecificationExecutor<SocialMediaLink> {
    Page<SocialMediaLink> findAllByStatus(Status status, Pageable pageable);
}