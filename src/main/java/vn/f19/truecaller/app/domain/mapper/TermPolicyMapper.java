package vn.f19.truecaller.app.domain.mapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import vn.f19.truecaller.app.domain.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.app.domain.dto.res.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.TermPolicy;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class TermPolicyMapper {
    @Mapping(target = "id", ignore = true)
    public abstract TermPolicy toEntity(TermPolicyReqDto termPolicyReqDto);

    @Mapping(target = "id", ignore = true)
    public abstract void update(@MappingTarget TermPolicy termPolicy, TermPolicyReqDto termPolicyReqDto);

    public abstract List<TermPolicyResDto> toResDto(List<TermPolicy> termPolicies);
}
