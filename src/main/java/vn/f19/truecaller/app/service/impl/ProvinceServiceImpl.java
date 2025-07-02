package vn.f19.truecaller.app.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.ProvinceResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.entity.Province;
import vn.f19.truecaller.app.domain.mapper.ProvinceMapper;
import vn.f19.truecaller.app.domain.payload.request.ProvinceRequest;
import vn.f19.truecaller.app.domain.repository.ProvinceRepository;
import vn.f19.truecaller.app.service.ProvinceService;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

@Service
@RequiredArgsConstructor
public class ProvinceServiceImpl implements ProvinceService {
    private final ProvinceMapper provinceMapper;
    private final ProvinceRepository provinceRepository;

    @Override
    public PagingResponse<ProvinceResDto> getProvinces(Pageable pageable) {
        Page<Province> provinces = provinceRepository.findAll(pageable);
        return new PagingResponse<>(provinces, provinceMapper.toResDto(provinces.getContent()));
    }

    @Override
    public ProvinceResDto getById(String id) {
        Province province = provinceRepository.findById(java.util.UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException("Không tìm thấy tỉnh/thành phố: " + id));
        return provinceMapper.toResDto(province);
    }

    @Override
    public String save(ProvinceRequest provinceRequest) {
        Province province = provinceMapper.toEntity(provinceRequest);
        provinceRepository.save(province);
        return province.getId().toString();
    }

    @Override
    public String update(ProvinceRequest provinceRequest, String id) {
        Province province = provinceRepository.findById(java.util.UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException("Không tìm thấy tỉnh/thành phố: " + id));
        provinceMapper.partialUpdate(province, provinceRequest);
        provinceRepository.save(province);
        return province.getId().toString();
    }

    @Override
    public void changeStatus(String id) {
        Province province = provinceRepository.findById(java.util.UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException("Không tìm thấy tỉnh/thành phố: " + id));
        province.setStatus(province.getStatus() == Status.INACTIVE ? Status.ACTIVE : Status.INACTIVE);
        provinceRepository.save(province);
    }

    @Override
    public void delete(String id) {
        Province province = provinceRepository.findById(java.util.UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException("Không tìm thấy tỉnh/thành phố: " + id));
        province.setStatus(Status.DELETED);
        provinceRepository.save(province);
    }
} 