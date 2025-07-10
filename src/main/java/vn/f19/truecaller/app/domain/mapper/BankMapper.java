package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import vn.f19.truecaller.app.domain.dto.BankResDto;
import vn.f19.truecaller.app.domain.entity.Bank;
import vn.f19.truecaller.app.domain.payload.request.BankRequest;
import vn.f19.truecaller.fw.mapper.EntityMapper;
import vn.f19.truecaller.fw.utils.FileUrlUtils;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class BankMapper implements EntityMapper<BankRequest, Bank> {
    @Autowired
    protected FileUrlUtils fileUrlUtils;

    @Mapping(target = "imageUrl", expression = "java(buildAvatarUrl(bank))")
    public abstract BankResDto toResDto(Bank bank);

    public abstract List<BankResDto> toResDto(List<Bank> banks);

    protected String buildAvatarUrl(Bank bank) {
        if (bank == null || bank.getImageUrl() == null) return null;
        return fileUrlUtils.buildFileUrl(bank.getImageUrl());
    }
} 