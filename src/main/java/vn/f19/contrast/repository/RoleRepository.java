package vn.f19.contrast.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.f19.contrast.entity.RoleEntity;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, String> {

    @Query(value = "SELECT DISTINCT r.* FROM keycloak_role r " +
           "LEFT JOIN role_attribute ra ON r.id = ra.role_id " +
           "JOIN client c ON r.client = c.id " +
           "JOIN realm realm ON c.realm_id = realm.id " +
           "WHERE realm.name = :realmName AND c.client_id = :clientId " +
           "ORDER BY r.name", nativeQuery = true)
    List<RoleEntity> findAllClientRoles(@Param("realmName") String realmName, @Param("clientId") String clientId);
    
    @Query(value = "SELECT name, value FROM role_attribute " +
            "WHERE role_id = :roleId", nativeQuery = true)
    List<Object[]> getRoleAttributesNative(@Param("roleId") String roleId);
    
    @Query(value = "SELECT cr.composite, cr.child_role, r1.name as parent_name, r2.name as child_name " +
            "FROM composite_role cr " +
            "JOIN keycloak_role r1 ON cr.composite = r1.id " +
            "JOIN keycloak_role r2 ON cr.child_role = r2.id " +
            "JOIN client c ON r1.client = c.id " +
            "JOIN realm realm ON c.realm_id = realm.id " +
            "WHERE realm.name = :realmName AND c.client_id = :clientId", nativeQuery = true)
    List<Object[]> getCompositeRoles(@Param("realmName") String realmName, @Param("clientId") String clientId);
    
    @Query(value = "SELECT c.id FROM client c " +
            "JOIN realm r ON c.realm_id = r.id " +
            "WHERE r.name = :realmName AND c.client_id = :clientId", nativeQuery = true)
    String findClientUUID(@Param("realmName") String realmName, @Param("clientId") String clientId);

    @Query(value = "SELECT role_id, name, value FROM role_attribute " +
            "WHERE role_id IN (:roleIds)", nativeQuery = true)
    List<Object[]> getRoleAttributesBatch(@Param("roleIds") List<String> roleIds);
} 