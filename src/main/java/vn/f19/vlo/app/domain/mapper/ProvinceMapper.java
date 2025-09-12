package vn.f19.vlo.app.domain.mapper;

import org.mapstruct.Mapper;
import vn.f19.vlo.app.domain.dto.ProvinceResDto;
import vn.f19.vlo.app.domain.entity.Province;
import vn.f19.vlo.app.domain.payload.request.ProvinceRequest;
import vn.f19.vlo.fw.mapper.EntityMapper;
import java.util.List;

@Mapper(componentModel = "spring")
public abstract class ProvinceMapper implements EntityMapper<ProvinceRequest, Province> {
    public abstract ProvinceResDto toResDto(Province province);
    public abstract List<ProvinceResDto> toResDto(List<Province> provinces);
} 