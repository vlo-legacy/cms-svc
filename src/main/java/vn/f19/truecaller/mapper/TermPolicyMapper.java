package vn.f19.truecaller.mapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import vn.f19.truecaller.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.dto.res.TermPolicyResDto;
import vn.f19.truecaller.entity.TermPolicy;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class TermPolicyMapper {
    @Mapping(target = "id", ignore = true)
    public abstract TermPolicy toEntity(TermPolicyReqDto termPolicyReqDto);

    @Mapping(target = "id", ignore = true)
    public abstract void update(@MappingTarget TermPolicy termPolicy, TermPolicyReqDto termPolicyReqDto);

    public abstract List<TermPolicyResDto> toResDto(List<TermPolicy> termPolicies);
}
