package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.*;
import vn.f19.truecaller.app.domain.dto.FamilyRelationshipResDto;
import vn.f19.truecaller.app.domain.entity.FamilyRelationship;
import vn.f19.truecaller.app.domain.payload.request.FamilyRelationshipRequest;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FamilyRelationshipMapper {
    @Mapping(target = "id", ignore = true)
    FamilyRelationship toEntity(FamilyRelationshipRequest request);

    FamilyRelationshipResDto toResDto(FamilyRelationship entity);

    List<FamilyRelationshipResDto> toResDto(List<FamilyRelationship> entities);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void partialUpdate(@MappingTarget FamilyRelationship entity, FamilyRelationshipRequest request);
} 