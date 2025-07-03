package vn.f19.truecaller.app.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.WardResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.entity.Ward;
import vn.f19.truecaller.app.domain.mapper.WardMapper;
import vn.f19.truecaller.app.domain.payload.request.WardRequest;
import vn.f19.truecaller.app.domain.repository.WardRepository;
import vn.f19.truecaller.app.service.WardService;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

@Service
@RequiredArgsConstructor
public class WardServiceImpl implements WardService {
    private final WardMapper wardMapper;
    private final WardRepository wardRepository;

    @Override
    public PagingResponse<WardResDto> getWards(Pageable pageable) {
        Page<Ward> wards = wardRepository.findAll(pageable);
        return new PagingResponse<>(wards, wardMapper.toResDto(wards.getContent()));
    }

    @Override
    public WardResDto getById(String id) {
        Ward ward = wardRepository.findById(java.util.UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phường/xã: " + id));
        return wardMapper.toResDto(ward);
    }

    @Override
    public String save(WardRequest wardRequest) {
        Ward ward = wardMapper.toEntity(wardRequest);
        wardRepository.save(ward);
        return ward.getId().toString();
    }

    @Override
    public String update(WardRequest wardRequest, String id) {
        Ward ward = wardRepository.findById(java.util.UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phường/xã: " + id));
        wardMapper.partialUpdate(ward, wardRequest);
        wardRepository.save(ward);
        return ward.getId().toString();
    }

    @Override
    public void changeStatus(String id) {
        Ward ward = wardRepository.findById(java.util.UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phường/xã: " + id));
        ward.setStatus(ward.getStatus() == Status.INACTIVE ? Status.ACTIVE : Status.INACTIVE);
        wardRepository.save(ward);
    }

    @Override
    public void delete(String id) {
        Ward ward = wardRepository.findById(java.util.UUID.fromString(id))
                .orElseThrow(() -> new NotFoundException("Không tìm thấy phường/xã: " + id));
        ward.setStatus(Status.DELETED);
        wardRepository.save(ward);
    }

    @Override
    public PagingResponse<WardResDto> getWardsByProvinceCode(String provinceCode, Pageable pageable) {
        Page<Ward> wards = wardRepository.findByProvinceCode(provinceCode, pageable);
        return new PagingResponse<>(wards, wardMapper.toResDto(wards.getContent()));
    }

    @Override
    public PagingResponse<WardResDto> searchWards(String keyword, Pageable pageable) {
        Page<Ward> wards = wardRepository.findByNameContainingIgnoreCaseOrCodeContainingIgnoreCaseOrOldNameContainingIgnoreCaseOrOldCodeContainingIgnoreCase(
            keyword, keyword, keyword, keyword, pageable);
        return new PagingResponse<>(wards, wardMapper.toResDto(wards.getContent()));
    }
} 