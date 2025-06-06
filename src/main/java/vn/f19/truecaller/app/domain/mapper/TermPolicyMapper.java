package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.Mapper;
import vn.f19.truecaller.app.domain.dto.TermPolicyResDto;
import vn.f19.truecaller.app.domain.entity.TermPolicy;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.fw.mapper.EntityMapper;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class TermPolicyMapper implements EntityMapper<TermPolicyRequest, TermPolicy> {
    public abstract TermPolicyResDto toResDto(TermPolicy termPolicies);
    public abstract List<TermPolicyResDto> toResDto(List<TermPolicy> termPolicies);
}
