package vn.f19.truecaller.app.domain.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.f19.truecaller.app.domain.entity.Ward;
import java.util.List;
import java.util.UUID;

public interface WardRepository extends JpaRepository<Ward, UUID> {
    List<Ward> findByProvinceCode(String provinceCode);
    Page<Ward> findByProvinceCode(String provinceCode, Pageable pageable);
    Page<Ward> findByNameContainingIgnoreCaseOrCodeContainingIgnoreCaseOrOldNameContainingIgnoreCaseOrOldCodeContainingIgnoreCase(String name, String code, String oldName, String oldCode, Pageable pageable);
} 