package vn.f19.truecaller.app.domain.mapper;

import org.mapstruct.Mapper;
import vn.f19.truecaller.app.domain.dto.BankResDto;
import vn.f19.truecaller.app.domain.entity.Bank;
import vn.f19.truecaller.app.domain.payload.request.BankRequest;
import vn.f19.truecaller.fw.mapper.EntityMapper;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class BankMapper implements EntityMapper<BankRequest, Bank> {
    public abstract BankResDto toResDto(Bank bank);
    public abstract List<BankResDto> toResDto(List<Bank> banks);
} 