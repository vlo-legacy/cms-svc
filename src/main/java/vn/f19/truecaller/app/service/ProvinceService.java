package vn.f19.truecaller.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.app.domain.dto.ProvinceResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.payload.request.ProvinceRequest;

public interface ProvinceService {
    PagingResponse<ProvinceResDto> getProvinces(Pageable pageable);
    ProvinceResDto getById(String id);
    String save(ProvinceRequest provinceRequest);
    String update(ProvinceRequest provinceRequest, String id);
    void changeStatus(String id);
    void delete(String id);
} 