package vn.f19.truecaller.app.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.CountryResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.entity.Country;
import vn.f19.truecaller.app.domain.mapper.CountryMapper;
import vn.f19.truecaller.app.domain.payload.request.CountryRequest;
import vn.f19.truecaller.app.repository.CountryRepository;
import vn.f19.truecaller.app.service.CountryService;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {
    private final CountryMapper countryMapper;
    private final CountryRepository countryRepository;

    @Override
    public PagingResponse<CountryResDto> getCountries(Pageable pageable) {
        Page<Country> countries = countryRepository.findAllByStatus(pageable);
        return new PagingResponse<>(countries, countryMapper.toResDto(countries.getContent()));
    }

    @Override
    public CountryResDto getById(String id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy quốc gia: " + id));
        return countryMapper.toResDto(country);
    }

    @Override
    public String save(CountryRequest countryRequest) {
        Country country = countryMapper.toEntity(countryRequest);
        countryRepository.save(country);
        return country.getId().toString();
    }

    @Override
    public String update(CountryRequest countryRequest, String id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy quốc gia: " + id));
        countryMapper.partialUpdate(country, countryRequest);
        countryRepository.save(country);
        return country.getId().toString();
    }

    @Override
    public void changeStatus(String id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy quốc gia: " + id));
        country.setStatus(country.getStatus().equals(Status.INACTIVE) ? Status.ACTIVE : Status.INACTIVE);
        countryRepository.save(country);
    }

    @Override
    public void delete(String id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy quốc gia: " + id));
        country.setStatus(Status.DELETED);
        countryRepository.save(country);
    }
} 