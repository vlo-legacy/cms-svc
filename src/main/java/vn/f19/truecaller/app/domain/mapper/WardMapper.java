package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.Mapper;
import vn.f19.truecaller.app.domain.dto.WardResDto;
import vn.f19.truecaller.app.domain.entity.Ward;
import vn.f19.truecaller.app.domain.payload.request.WardRequest;
import vn.f19.truecaller.fw.mapper.EntityMapper;
import java.util.List;

@Mapper(componentModel = "spring")
public abstract class WardMapper implements EntityMapper<WardRequest, Ward> {
    public abstract WardResDto toResDto(Ward ward);
    public abstract List<WardResDto> toResDto(List<Ward> wards);
} 