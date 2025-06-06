package vn.f19.truecaller.app.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.hibernate.annotations.UuidGenerator;
import vn.f19.truecaller.app.common.enums.Status;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "country")
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
public class Country extends Audit {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "code", nullable = false, unique = true)
    private String code;

    @Column(name = "phone_code")
    private String phoneCode;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "status", nullable = false)
    private Status status = Status.ACTIVE;
} 