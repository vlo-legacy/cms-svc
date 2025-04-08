package vn.f19.contrast.dto;

import java.util.ArrayList;
import java.util.List;

public class GroupRolesDTO {
    private List<String> roleNames;
    private String clientId;
    
    public GroupRolesDTO() {
        this.roleNames = new ArrayList<>();
    }
    
    public List<String> getRoleNames() {
        return roleNames;
    }
    
    public void setRoleNames(List<String> roleNames) {
        this.roleNames = roleNames;
    }
    
    public String getClientId() {
        return clientId;
    }
    
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
} 