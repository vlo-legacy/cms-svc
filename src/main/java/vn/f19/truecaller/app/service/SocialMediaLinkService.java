package vn.f19.truecaller.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.app.domain.dto.SocialMediaLinkResDto;
import vn.f19.truecaller.app.domain.payload.request.SocialMediaLinkFilterRequest;
import vn.f19.truecaller.app.domain.payload.request.SocialMediaLinkRequest;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;

import java.util.UUID;

public interface SocialMediaLinkService {
    PagingResponse<SocialMediaLinkResDto> getSocialMediaLinks(Pageable pageable);
    PagingResponse<SocialMediaLinkResDto> filter(SocialMediaLinkFilterRequest filter, Pageable pageable);
    SocialMediaLinkResDto getById(UUID id);
    SocialMediaLinkResDto save(SocialMediaLinkRequest request);
    SocialMediaLinkResDto update(SocialMediaLinkRequest request, UUID id);
    void changeStatus(UUID id);
    void delete(UUID id);
} 