package vn.f19.contrast.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.Formula;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "keycloak_group")
@ToString
public class GroupEntity {
    
    @Id
    @Column(name = "id")
    private String id;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "parent_group")
    private String parentGroup;
    
    @Column(name = "realm_id")
    private String realmId;
    
    // Transient fields for additional data not directly in the group table
//    @Transient
    @Formula(" (select g.value from group_attribute g where g.group_id = id and ) ")
    private String description;
    
    @Transient
    private List<String> roles;
} 