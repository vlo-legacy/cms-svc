package vn.f19.truecaller.app.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "policy_contents")
@AllArgsConstructor
@NoArgsConstructor
public class PolicyContent {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_id", nullable = false)
    private TermPolicy policy;

    @Column(name = "language_code", length = 5, nullable = false)
    private String languageCode;

    @Column(name = "content", columnDefinition = "TEXT", nullable = false)
    private String content;
} 