package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.*;
import vn.f19.truecaller.app.domain.dto.SocialMediaLinkResDto;
import vn.f19.truecaller.app.domain.entity.SocialMediaLink;
import vn.f19.truecaller.app.domain.payload.request.SocialMediaLinkRequest;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SocialMediaLinkMapper {
    @Mapping(target = "id", ignore = true)
    SocialMediaLink toEntity(SocialMediaLinkRequest request);

    SocialMediaLinkResDto toResDto(SocialMediaLink entity);

    List<SocialMediaLinkResDto> toResDto(List<SocialMediaLink> entities);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void partialUpdate(@MappingTarget SocialMediaLink entity, SocialMediaLinkRequest request);
} 