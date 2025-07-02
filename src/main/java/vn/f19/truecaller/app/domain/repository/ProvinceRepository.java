package vn.f19.truecaller.app.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.f19.truecaller.app.domain.entity.Province;
import java.util.UUID;

public interface ProvinceRepository extends JpaRepository<Province, UUID> {
} 