package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import vn.f19.truecaller.app.domain.dto.PolicyContentDto;
import vn.f19.truecaller.app.domain.dto.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.PolicyContent;
import vn.f19.truecaller.app.domain.entity.TermPolicy;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.fw.mapper.EntityMapper;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class TermPolicyMapper implements EntityMapper<TermPolicyRequest, TermPolicy> {
    public abstract TermPolicyResDto toResDto(TermPolicy termPolicies);
    public abstract List<TermPolicyResDto> toResDto(List<TermPolicy> termPolicies);
    public abstract PolicyContentDto toContentDto(PolicyContent content);
    public abstract List<PolicyContentDto> toContentDtoList(List<PolicyContent> contents);

    @Mapping(target = "id", ignore = true)
    public abstract TermPolicy toEntity(TermPolicyRequest request);

    @Mapping(target = "contents", ignore = true)
    @Mapping(target = "status", ignore = true)
    public abstract void partialUpdate(@MappingTarget TermPolicy entity, TermPolicyRequest dto);
}
