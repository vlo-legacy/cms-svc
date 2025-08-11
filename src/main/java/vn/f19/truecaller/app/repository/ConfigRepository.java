package vn.f19.truecaller.app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.ConfigDto;
import vn.f19.truecaller.app.domain.dto.ConfigFilter;
import vn.f19.truecaller.app.domain.entity.Config;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface ConfigRepository extends JpaRepository<Config, UUID> {

    @Query(value = "select new vn.f19.truecaller.app.domain.dto.ConfigDto(c.id, c.key, c.value, c.description, c.status) from Config c " +
            "where (:#{#configFilter.keyword} is null or LOWER(c.key) LIKE LOWER(CONCAT('%', :#{#configFilter.keyword}, '%')) or LOWER(c.value) LIKE LOWER(CONCAT('%', :#{#configFilter.keyword}, '%'))) " +
            "and (:#{#configFilter.status} is null or c.status = :#{#configFilter.status}) ")
    Page<ConfigDto> search(ConfigFilter configFilter, Pageable pageable);

    @Query(value = "select c.key from Config c where c.status <> :excludeStatus order by c.key")
    Set<String> getKeysExcludeStatus(Status excludeStatus);

    Optional<Config> findByKey(String key);
}