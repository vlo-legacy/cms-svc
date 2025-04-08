package vn.f19.contrast.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "keycloak_role")
@Data
@ToString
public class RoleEntity {
    
    @Id
    @Column(name = "id")
    private String id;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "client")
    private String client;
    
    @Column(name = "client_role")
    private Boolean clientRole;
    
    @Column(name = "realm")
    private String realm;
    
    @OneToMany(mappedBy = "role", fetch = FetchType.EAGER)
    private List<RoleAttributeEntity> roleAttributes;
    
    // Transient fields for additional data
    @Transient
    private List<RoleEntity> subRoles;
    
    @Transient
    private String parentRoleName;
    
    @Transient
    private Map<String, List<String>> attributes;
    
    @Transient
    private List<String> attributesList;
    
    @Transient
    private List<String> action;
    
    @Transient
    private boolean isLeaf;
    
    public RoleEntity() {
        this.subRoles = new ArrayList<>();
        this.attributes = new HashMap<>();
        this.attributesList = new ArrayList<>();
        this.action = new ArrayList<>();
        this.isLeaf = false;
        this.roleAttributes = new ArrayList<>();
    }
    
    public void addSubRole(RoleEntity subRole) {
        if (this.subRoles == null) {
            this.subRoles = new ArrayList<>();
        }
        this.subRoles.add(subRole);
    }
    
    /**
     * Converts roleAttributes to a map of attribute name to list of values
     * @return Map of attribute name to list of values
     */
    public Map<String, List<String>> getAttributesMap() {
        Map<String, List<String>> attributeMap = new HashMap<>();
        List<String> allValues = new ArrayList<>();
        
        if (roleAttributes != null) {
            for (RoleAttributeEntity attr : roleAttributes) {
                if (attr.getName() == null || attr.getValue() == null)
                    continue;
                
                if (!attributeMap.containsKey(attr.getName())) {
                    attributeMap.put(attr.getName(), new ArrayList<>());
                }
                attributeMap.get(attr.getName()).add(attr.getValue());
                allValues.add(attr.getValue());
            }
        }
        
        return attributeMap;
    }
    
    /**
     * Gets all attribute values as a flat list
     * @return List of all attribute values
     */
    public List<String> getAllAttributeValues() {
        List<String> allValues = new ArrayList<>();
        
        if (roleAttributes != null) {
            for (RoleAttributeEntity attr : roleAttributes) {
                if (attr.getValue() != null) {
                    allValues.add(attr.getValue());
                }
            }
        }
        
        return allValues;
    }
} 