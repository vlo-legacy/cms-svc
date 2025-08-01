package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.Mapper;
import vn.f19.truecaller.app.domain.dto.ConfigDto;
import vn.f19.truecaller.app.domain.dto.WardResDto;
import vn.f19.truecaller.app.domain.entity.Config;
import vn.f19.truecaller.app.domain.entity.Ward;
import vn.f19.truecaller.app.domain.payload.request.WardRequest;
import vn.f19.truecaller.fw.mapper.EntityMapper;
import java.util.List;

@Mapper(componentModel = "spring")
public abstract class ConfigMapper implements EntityMapper<ConfigDto, Config> {
} 