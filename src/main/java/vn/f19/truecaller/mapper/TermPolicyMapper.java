package vn.f19.truecaller.mapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import vn.f19.truecaller.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.entity.TermPolicy;

@Mapper(componentModel = "spring")
public abstract class TermPolicyMapper {
    public abstract TermPolicy toEntity(TermPolicyReqDto termPolicyReqDto);

//    @Mapping(target = "id", ignore = true)
    public abstract void update(@MappingTarget TermPolicy termPolicy, TermPolicyReqDto termPolicyReqDto);
}
