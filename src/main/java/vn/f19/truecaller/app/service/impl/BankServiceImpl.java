package vn.f19.truecaller.app.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.BankResDto;
import vn.f19.truecaller.app.domain.entity.Bank;
import vn.f19.truecaller.app.domain.mapper.BankMapper;
import vn.f19.truecaller.app.domain.payload.request.BankRequest;
import vn.f19.truecaller.app.repository.BankRepository;
import vn.f19.truecaller.app.service.BankService;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

@Slf4j
@Service
@RequiredArgsConstructor
public class BankServiceImpl implements BankService {
    private final BankRepository bankRepository;
    private final BankMapper bankMapper;

    @Override
    public PagingResponse<BankResDto> getBanks(Pageable pageable) {
        var banks = bankRepository.findAllByStatus(pageable);
        return new PagingResponse<>(banks, bankMapper.toResDto(banks.getContent()));
    }

    @Override
    public BankResDto getById(String id) {
        var bank = bankRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy ngân hàng: " + id));
        return bankMapper.toResDto(bank);
    }

    @Override
    public BankResDto save(BankRequest bankRequest) {
        var bank = bankMapper.toEntity(bankRequest);
        var savedBank = bankRepository.save(bank);
        return bankMapper.toResDto(savedBank);
    }

    @Override
    public BankResDto update(BankRequest bankRequest, String id) {
        var bank = bankRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy ngân hàng: " + id));
        bankMapper.partialUpdate(bank, bankRequest);
        var updatedBank = bankRepository.save(bank);
        return bankMapper.toResDto(updatedBank);
    }

    @Override
    public void changeStatus(String id) {
        var bank = bankRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy ngân hàng: " + id));
        bank.setStatus(bank.getStatus());
        bankRepository.save(bank);
    }

    @Override
    public void delete(String id) {
        bankRepository.deleteById(id);
    }
} 