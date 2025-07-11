package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import vn.f19.truecaller.app.domain.dto.CountryResDto;
import vn.f19.truecaller.app.domain.entity.Bank;
import vn.f19.truecaller.app.domain.entity.Country;
import vn.f19.truecaller.app.domain.payload.request.CountryRequest;
import vn.f19.truecaller.fw.mapper.EntityMapper;
import vn.f19.truecaller.fw.utils.FileUrlUtils;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class CountryMapper implements EntityMapper<CountryRequest, Country> {
    @Autowired
    protected FileUrlUtils fileUrlUtils;

    @Mapping(target = "imageUrl", expression = "java(buildAvatarUrl(country))")
    public abstract CountryResDto toResDto(Country country);
    public abstract List<CountryResDto> toResDto(List<Country> countries);

    protected String buildAvatarUrl(Country country) {
        if (country == null || country.getImageUrl() == null) return null;
        return fileUrlUtils.buildFileUrl(country.getImageUrl());
    }
} 