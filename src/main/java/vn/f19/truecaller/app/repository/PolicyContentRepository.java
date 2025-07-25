package vn.f19.truecaller.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.f19.truecaller.app.domain.entity.PolicyContent;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PolicyContentRepository extends JpaRepository<PolicyContent, UUID> {
    Optional<PolicyContent> findByPolicyIdAndLanguageCode(UUID policyId, String languageCode);
    @Query("SELECT pc FROM PolicyContent pc WHERE pc.policy.id = :policyId")
    List<PolicyContent> findAllByPolicyId(@Param("policyId") UUID policyId);
    @Query("SELECT pc FROM PolicyContent pc WHERE pc.policy.id IN :policyIds")
    List<PolicyContent> findAllByPolicyIds(@Param("policyIds") List<UUID> policyIds);
}