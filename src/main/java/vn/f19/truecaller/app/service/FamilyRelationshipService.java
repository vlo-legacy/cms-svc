package vn.f19.truecaller.app.service;

import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.app.domain.dto.FamilyRelationshipResDto;
import vn.f19.truecaller.app.domain.payload.request.FamilyRelationshipFilterRequest;
import vn.f19.truecaller.app.domain.payload.request.FamilyRelationshipRequest;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;

import java.util.UUID;

public interface FamilyRelationshipService {
    PagingResponse<FamilyRelationshipResDto> getFamilyRelationships(Pageable pageable);
    PagingResponse<FamilyRelationshipResDto> filter(FamilyRelationshipFilterRequest filter, Pageable pageable);
    FamilyRelationshipResDto getById(UUID id);
    FamilyRelationshipResDto save(FamilyRelationshipRequest request);
    FamilyRelationshipResDto update(FamilyRelationshipRequest request, UUID id);
    void changeStatus(UUID id);
    void delete(UUID id);
} 