package vn.f19.contrast.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "role_attribute")
@Data
@ToString(exclude = "role") // Exclude role to prevent circular reference in toString
public class RoleAttributeEntity {
    
    @Id
    @Column(name = "id")
    private String id;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "value")
    private String value;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id")
    private RoleEntity role;
    
    public RoleAttributeEntity() {
    }
    
    public RoleAttributeEntity(String name, String value) {
        this.name = name;
        this.value = value;
    }
} 