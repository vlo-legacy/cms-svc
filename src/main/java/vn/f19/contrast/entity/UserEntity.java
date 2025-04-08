package vn.f19.contrast.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Setter
@Getter
@Table(name = "user_entity")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private String id;
    
    @Column(name = "username")
    private String userName;
    
    @Column(name = "first_name")
    private String firstName;
    
    @Column(name = "last_name")
    private String lastName;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "enabled")
    private Boolean enabled;
    
    @Column(name = "email_verified")
    private Boolean emailVerified;
    
    @Column(name = "created_timestamp")
    private Long createdTimestamp;
    
    @Column(name = "realm_id")
    private String realmId;
    
    @Column(name = "not_before")
    private Long notBefore;
    
    @Column(name = "service_account_client_link")
    private String serviceAccountClientLink;
    
    @Column(name = "federation_link")
    private String federationLink;
    
    // Transient fields that will be populated from other tables
    @Transient
    private String phone;
    
    @Transient
    private String position;
    
    @Transient
    private String unitManagement;
    
    @Transient
    private String des;
    
    @Transient
    private Date lastLoginTime;
    
    @Transient
    private String groups;
    
    @Transient
    private String groupNames;
} 