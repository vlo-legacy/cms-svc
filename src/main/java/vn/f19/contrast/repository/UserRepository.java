package vn.f19.contrast.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.f19.contrast.entity.UserEntity;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {

	@Query(value = "SELECT DISTINCT u.* FROM user_entity u " + 
			"JOIN realm r ON u.realm_id = r.id " +
			"LEFT JOIN user_attribute a ON u.id = a.user_id AND a.name = 'unitManagement' " +
			"LEFT JOIN user_group_membership ugm ON u.id = ugm.user_id " +
			"LEFT JOIN keycloak_group g ON ugm.group_id = g.id " +
			"WHERE r.name = :realmName AND " +
			"(:userName IS NULL OR LOWER(u.username) LIKE LOWER(CONCAT('%', :userName, '%'))) " +
			"AND u.username <> 'admin' " +
			"AND (:fullName IS NULL OR (LOWER(u.first_name) LIKE LOWER(CONCAT('%', :fullName, '%')) OR " +
			"LOWER(u.last_name) LIKE LOWER(CONCAT('%', :fullName, '%')))) " +
			"AND (:hasUnitManagements = false OR a.value IN (:unitManagements)) " +
			"AND (:groupName IS NULL OR LOWER(g.name) LIKE LOWER(CONCAT('%', :groupName, '%'))) " +
			"ORDER BY u.username " +
			"LIMIT :limit OFFSET :offset", nativeQuery = true)
	List<UserEntity> searchUsers(
			@Param("realmName") String realmName,
			@Param("userName") String userName, 
			@Param("fullName") String fullName,
			@Param("hasUnitManagements") boolean hasUnitManagements,
			@Param("unitManagements") List<String> unitManagements,
			@Param("groupName") String groupName,
			@Param("limit") int limit,
			@Param("offset") int offset);

	@Query(value = "SELECT COUNT(DISTINCT u.id) FROM user_entity u " + 
			"JOIN realm r ON u.realm_id = r.id " +
			"LEFT JOIN user_attribute a ON u.id = a.user_id AND a.name = 'unitManagement' " +
			"LEFT JOIN user_group_membership ugm ON u.id = ugm.user_id " +
			"LEFT JOIN keycloak_group g ON ugm.group_id = g.id " +
			"WHERE r.name = :realmName AND " +
			"(:userName IS NULL OR LOWER(u.username) LIKE LOWER(CONCAT('%', :userName, '%'))) " +
			"AND u.username <> 'admin' " +
			"AND (:fullName IS NULL OR (LOWER(u.first_name) LIKE LOWER(CONCAT('%', :fullName, '%')) OR " +
			"LOWER(u.last_name) LIKE LOWER(CONCAT('%', :fullName, '%')))) " +
			"AND (:hasUnitManagements = false OR a.value IN (:unitManagements)) " +
			"AND (:groupName IS NULL OR LOWER(g.name) LIKE LOWER(CONCAT('%', :groupName, '%')))", nativeQuery = true)
	Long countUsers(
			@Param("realmName") String realmName,
			@Param("userName") String userName, 
			@Param("fullName") String fullName,
			@Param("hasUnitManagements") boolean hasUnitManagements,
			@Param("unitManagements") List<String> unitManagements,
			@Param("groupName") String groupName);

	@Query(value = "SELECT g.id, g.name FROM user_group_membership ugm "
			+ "JOIN keycloak_group g ON ugm.group_id = g.id " + "WHERE ugm.user_id = :userId", nativeQuery = true)
	List<Object[]> getUserGroupsNative(@Param("userId") String userId);

	@Query(value = "SELECT name, value FROM user_attribute " + "WHERE user_id = :userId", nativeQuery = true)
	List<Object[]> getUserAttributesNative(@Param("userId") String userId);
	
	@Query(value = "SELECT user_id, name, value FROM user_attribute " + 
			"WHERE user_id IN (:userIds)", nativeQuery = true)
	List<Object[]> getUserAttributes(@Param("userIds") List<String> userIds);
	
	@Query(value = "SELECT ua.user_id, ua.name, ua.value, o.name as organization_name " +
			"FROM user_attribute ua " +
			"LEFT JOIN organizations_fdw o ON ua.name = 'unitManagement' AND ua.value = o.code " +
			"WHERE ua.user_id IN (:userIds)", nativeQuery = true)
	List<Object[]> getUserAttributesWithOrganization(@Param("userIds") List<String> userIds);
	
	@Query(value = "SELECT user_id, g.id, g.name FROM user_group_membership ugm " + 
			"JOIN keycloak_group g ON ugm.group_id = g.id " + 
			"WHERE ugm.user_id IN (:userIds)", nativeQuery = true)
	List<Object[]> getUserGroups(@Param("userIds") List<String> userIds);
	
	@Query(value = "SELECT u.* FROM user_entity u " + 
			"JOIN realm r ON u.realm_id = r.id " + 
			"WHERE u.id = :userId AND r.name = :realmName", nativeQuery = true)
	UserEntity getUserByIdAndRealm(@Param("userId") String userId, @Param("realmName") String realmName);
	
	@Query(value = "SELECT r.id, r.name FROM user_role_mapping urm " + 
			"JOIN keycloak_role r ON urm.role_id = r.id " + 
			"JOIN client c ON r.client = c.id " + 
			"WHERE urm.user_id = :userId " + 
			"AND c.client_id = :clientId " +
			"ORDER BY r.name", nativeQuery = true)
	List<Object[]> getUserRolesNative(@Param("userId") String userId, @Param("clientId") String clientId);
	
	@Query(value = "SELECT r.id, r.name FROM group_role_mapping grm " + 
			"JOIN keycloak_role r ON grm.role_id = r.id " + 
			"JOIN client c ON r.client = c.id " + 
			"JOIN user_group_membership ugm ON grm.group_id = ugm.group_id " + 
			"WHERE ugm.user_id = :userId " + 
			"AND c.client_id = :clientId " +
			"ORDER BY r.name", nativeQuery = true)
	List<Object[]> getUserGroupRolesNative(@Param("userId") String userId, @Param("clientId") String clientId);
}