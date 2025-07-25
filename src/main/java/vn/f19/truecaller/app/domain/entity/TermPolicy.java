package vn.f19.truecaller.app.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.hibernate.annotations.UuidGenerator;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;

import java.util.ArrayList;
import java.util.UUID;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "term_policy")
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
public class TermPolicy extends Audit {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String version;

    @Column(name = "name", nullable = false)
    private String name;

    @OneToMany(mappedBy = "policy", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PolicyContent> contents = new ArrayList<>();

    @Column(name = "status", nullable = false)
    private PolicyStatus status = PolicyStatus.DRAFT;

    @Column(name = "type", nullable = false)
    private PolicyType type;
}