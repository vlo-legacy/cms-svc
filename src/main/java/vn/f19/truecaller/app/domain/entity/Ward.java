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
@Table(name = "ward")
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
public class Ward extends Audit {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "old_code")
    private String oldCode;

    @Column(name = "old_name")
    private String oldName;

    @Column(name = "order_index")
    private Integer orderIndex;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "code", nullable = false, unique = true)
    private String code;

    @Column(name = "note", columnDefinition = "TEXT")
    private String note;

    @Column(name = "status")
    private Status status = Status.ACTIVE;

    @Column(name = "province_code")
    private String provinceCode;
} 