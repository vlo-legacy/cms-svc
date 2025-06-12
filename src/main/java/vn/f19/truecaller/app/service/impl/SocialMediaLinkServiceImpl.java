package vn.f19.truecaller.app.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.SocialMediaLinkResDto;
import vn.f19.truecaller.app.domain.entity.SocialMediaLink;
import vn.f19.truecaller.app.domain.mapper.SocialMediaLinkMapper;
import vn.f19.truecaller.app.domain.payload.request.SocialMediaLinkFilterRequest;
import vn.f19.truecaller.app.domain.payload.request.SocialMediaLinkRequest;
import vn.f19.truecaller.app.repository.SocialMediaLinkRepository;
import vn.f19.truecaller.app.service.SocialMediaLinkService;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class SocialMediaLinkServiceImpl implements SocialMediaLinkService {
    private final SocialMediaLinkRepository socialMediaLinkRepository;
    private final SocialMediaLinkMapper socialMediaLinkMapper;

    @Override
    public PagingResponse<SocialMediaLinkResDto> getSocialMediaLinks(Pageable pageable) {
        Page<SocialMediaLink> page = socialMediaLinkRepository.findAllByStatus(Status.ACTIVE, pageable);
        return PagingResponse.<SocialMediaLinkResDto>builder()
                .content(page.getContent().stream().map(socialMediaLinkMapper::toResDto).toList())
                .total(page.getTotalElements())
                .page(page.getNumber())
                .size(page.getSize())
                .totalPages(page.getTotalPages())
                .build();
    }

    @Override
    public PagingResponse<SocialMediaLinkResDto> filter(SocialMediaLinkFilterRequest filter, Pageable pageable) {
        Specification<SocialMediaLink> spec = Specification.where(null);

        if (filter.getName() != null && !filter.getName().isEmpty()) {
            spec = spec.and((root, query, cb) -> 
                cb.like(cb.lower(root.get("name")), "%" + filter.getName().toLowerCase() + "%"));
        }

        if (filter.getCode() != null && !filter.getCode().isEmpty()) {
            spec = spec.and((root, query, cb) -> 
                cb.like(cb.lower(root.get("code")), "%" + filter.getCode().toLowerCase() + "%"));
        }

        if (filter.getStatus() != null) {
            spec = spec.and((root, query, cb) -> 
                cb.equal(root.get("status"), filter.getStatus()));
        }

        Page<SocialMediaLink> page = socialMediaLinkRepository.findAll(spec, pageable);
        return PagingResponse.<SocialMediaLinkResDto>builder()
                .content(page.getContent().stream().map(socialMediaLinkMapper::toResDto).toList())
                .total(page.getTotalElements())
                .page(page.getNumber())
                .size(page.getSize())
                .totalPages(page.getTotalPages())
                .build();
    }

    @Override
    public SocialMediaLinkResDto getById(UUID id) {
        SocialMediaLink link = socialMediaLinkRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy mạng xã hội: " + id));
        return socialMediaLinkMapper.toResDto(link);
    }

    @Override
    public SocialMediaLinkResDto save(SocialMediaLinkRequest request) {
        SocialMediaLink link = socialMediaLinkMapper.toEntity(request);
        link = socialMediaLinkRepository.save(link);
        return socialMediaLinkMapper.toResDto(link);
    }

    @Override
    public SocialMediaLinkResDto update(SocialMediaLinkRequest request, UUID id) {
        SocialMediaLink link = socialMediaLinkRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy mạng xã hội: " + id));
        socialMediaLinkMapper.partialUpdate(link, request);
        link = socialMediaLinkRepository.save(link);
        return socialMediaLinkMapper.toResDto(link);
    }

    @Override
    public void changeStatus(UUID id) {
        SocialMediaLink link = socialMediaLinkRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy mạng xã hội: " + id));
        link.setStatus(link.getStatus().equals(Status.ACTIVE) ? Status.INACTIVE : Status.ACTIVE);
        socialMediaLinkRepository.save(link);
    }

    @Override
    public void delete(UUID id) {
        SocialMediaLink link = socialMediaLinkRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy mạng xã hội: " + id));
        link.setStatus(Status.DELETED);
        socialMediaLinkRepository.save(link);
    }
} 