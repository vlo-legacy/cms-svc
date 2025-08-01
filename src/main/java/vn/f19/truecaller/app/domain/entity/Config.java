package vn.f19.truecaller.app.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldNameConstants;
import org.hibernate.annotations.UuidGenerator;
import vn.f19.truecaller.app.common.enums.Status;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "config")
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
@Builder
public class Config extends Audit {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String key;

    @Column(nullable = false)
    private String value;

    private String description;

    @Column(name = "status", nullable = false)
    private Status status = Status.ACTIVE;
} 