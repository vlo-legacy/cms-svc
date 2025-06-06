package vn.f19.truecaller.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.app.domain.dto.CountryResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.payload.request.CountryRequest;

public interface CountryService {
    PagingResponse<CountryResDto> getCountries(Pageable pageable);
    CountryResDto getById(String id);
    String save(CountryRequest countryRequest);
    String update(CountryRequest countryRequest, String id);
    void changeStatus(String id);
    void delete(String id);
} 