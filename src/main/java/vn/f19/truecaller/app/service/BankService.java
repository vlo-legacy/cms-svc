package vn.f19.truecaller.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.app.domain.dto.BankResDto;
import vn.f19.truecaller.app.domain.payload.request.BankRequest;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;

public interface BankService {
    PagingResponse<BankResDto> getBanks(Pageable pageable);
    BankResDto getById(String id);
    BankResDto save(BankRequest bankRequest);
    BankResDto update(BankRequest bankRequest, String id);
    void changeStatus(String id);
    void delete(String id);
} 