package vn.f19.truecaller.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.app.domain.dto.WardResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.payload.request.WardRequest;

public interface WardService {
    PagingResponse<WardResDto> getWards(Pageable pageable);
    WardResDto getById(String id);
    String save(WardRequest wardRequest);
    String update(WardRequest wardRequest, String id);
    void changeStatus(String id);
    void delete(String id);
    PagingResponse<WardResDto> getWardsByProvinceCode(String provinceCode, Pageable pageable);
    PagingResponse<WardResDto> searchWards(String keyword, Pageable pageable);
} 