package vn.f19.contrast.util;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;

import vn.f19.contrast.dto.UserDTO;
import vn.f19.contrast.entity.UserEntity;

public class UserUtil {
    
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    
    /**
     * Convert UserEntity to UserDTO
     */
    public static UserDTO convertToDTO(UserEntity entity) {
        if (entity == null) {
            return null;
        }
        
        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setUserName(entity.getUserName());
        
        // Combine firstName and lastName for fullName
        String firstName = entity.getFirstName() != null ? entity.getFirstName() : "";
        String lastName = entity.getLastName() != null ? entity.getLastName() : "";
        dto.setFullName(firstName + " " + lastName);
        
        dto.setEmail(entity.getEmail());
        dto.setPhone(entity.getPhone());
        dto.setPosition(entity.getPosition());
        dto.setUnitManagement(entity.getUnitManagement());
        dto.setDes(entity.getDes());
        
        // Convert lastLoginTime from Date to formatted String
        if (entity.getLastLoginTime() != null) {
            dto.setLastLoginTime(DATE_FORMAT.format(entity.getLastLoginTime()));
        }
        
        // Convert comma-separated groups to List
        if (entity.getGroups() != null && !entity.getGroups().isEmpty()) {
            dto.setGroup(Arrays.asList(entity.getGroups().split(",")));
        } else {
            dto.setGroup(Collections.emptyList());
        }
        
        // Convert comma-separated group names to List
        if (entity.getGroupNames() != null && !entity.getGroupNames().isEmpty()) {
            dto.setGroupName(Arrays.asList(entity.getGroupNames().split(",")));
        } else {
            dto.setGroupName(Collections.emptyList());
        }
        
        return dto;
    }
    
    /**
     * Convert UserDTO to UserEntity
     */
    public static UserEntity convertToEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }
        
        UserEntity entity = new UserEntity();
        entity.setId(dto.getId());
        entity.setUserName(dto.getUserName());
        
        // Split fullName into firstName and lastName
        if (dto.getFullName() != null && !dto.getFullName().isEmpty()) {
            String[] nameParts = dto.getFullName().split(" ", 2);
            entity.setFirstName(nameParts[0]);
            if (nameParts.length > 1) {
                entity.setLastName(nameParts[1]);
            }
        }
        
        entity.setEmail(dto.getEmail());
        entity.setEnabled(true);
        entity.setCreatedTimestamp(System.currentTimeMillis());
        
        // Set transient fields
        entity.setPhone(dto.getPhone());
        entity.setPosition(dto.getPosition());
        entity.setUnitManagement(dto.getUnitManagement());
        entity.setDes(dto.getDes());
        
        // Convert lastLoginTime from String to Date
        if (dto.getLastLoginTime() != null) {
            try {
                entity.setLastLoginTime(DATE_FORMAT.parse(dto.getLastLoginTime()));
            } catch (Exception e) {
                // Handle parsing exception
                entity.setLastLoginTime(new Date());
            }
        }
        
        // Convert List of groups to comma-separated string
        if (dto.getGroup() != null && !dto.getGroup().isEmpty()) {
            entity.setGroups(String.join(",", dto.getGroup()));
        }
        
        // Convert List of group names to comma-separated string
        if (dto.getGroupName() != null && !dto.getGroupName().isEmpty()) {
            entity.setGroupNames(String.join(",", dto.getGroupName()));
        }
        
        return entity;
    }
} 