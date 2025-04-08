package vn.f19.contrast.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.f19.contrast.dto.export.GroupExportDTO;
import vn.f19.contrast.entity.GroupEntity;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<GroupEntity, String> {

    @Query(value = "WITH filtered_groups AS (" + "  SELECT g.id FROM keycloak_group g "
            + "  JOIN realm r ON g.realm_id = r.id " + "  WHERE r.name = :realmName "
            + "  AND (:name IS NULL OR LOWER(g.name) LIKE LOWER(CONCAT('%', :name, '%'))) " + "  ORDER BY g.name "
            + "  LIMIT :limit OFFSET :offset" + ") "
            + "SELECT g.id, g.name, ga.name as attr_name, ga.value as attr_value, "
            + "r.id as role_id, r.name as role_name " + "FROM filtered_groups fg "
            + "JOIN keycloak_group g ON fg.id = g.id " + "LEFT JOIN group_attribute ga ON g.id = ga.group_id "
            + "LEFT JOIN group_role_mapping grm ON g.id = grm.group_id "
            + "LEFT JOIN keycloak_role r ON grm.role_id = r.id "
            + "LEFT JOIN client c ON r.client = c.id AND c.client_id = :clientId "
            + "ORDER BY g.name", nativeQuery = true)
    List<Object[]> searchGroups(@Param("realmName") String realmName, @Param("name") String name,
                                @Param("clientId") String clientId, @Param("limit") int limit, @Param("offset") int offset);

    @Query(value = "SELECT COUNT(DISTINCT g.id) FROM keycloak_group g " + "JOIN realm r ON g.realm_id = r.id "
            + "WHERE r.name = :realmName "
            + "AND (:name IS NULL OR LOWER(g.name) LIKE LOWER(CONCAT('%', :name, '%')))", nativeQuery = true)
    Long countGroups(@Param("realmName") String realmName, @Param("name") String name);

    @Query(value = "SELECT ROW_NUMBER() OVER (ORDER BY g.name, g.id) AS stt, g.id, g.name, a.value as description FROM keycloak_group g "
            + " JOIN realm r ON g.realm_id = r.id "
            + " LEFT JOIN group_attribute a on a.group_id = g.id and a.name = 'description' "
            + "WHERE r.name = :realmName " + "AND (:name IS NULL OR LOWER(g.name) LIKE LOWER(CONCAT('%', :name, '%'))) "
            + "ORDER BY g.name ", nativeQuery = true)
    List<GroupExportDTO> search(@Param("realmName") String realmName, @Param("name") String name);
}