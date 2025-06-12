package vn.f19.truecaller.app.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.FamilyRelationshipResDto;
import vn.f19.truecaller.app.domain.entity.FamilyRelationship;
import vn.f19.truecaller.app.domain.mapper.FamilyRelationshipMapper;
import vn.f19.truecaller.app.domain.payload.request.FamilyRelationshipFilterRequest;
import vn.f19.truecaller.app.domain.payload.request.FamilyRelationshipRequest;
import vn.f19.truecaller.app.repository.FamilyRelationshipRepository;
import vn.f19.truecaller.app.service.FamilyRelationshipService;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class FamilyRelationshipServiceImpl implements FamilyRelationshipService {
    private final FamilyRelationshipRepository familyRelationshipRepository;
    private final FamilyRelationshipMapper familyRelationshipMapper;

    @Override
    public PagingResponse<FamilyRelationshipResDto> getFamilyRelationships(Pageable pageable) {
        Page<FamilyRelationship> page = familyRelationshipRepository.findAllByStatus(Status.ACTIVE, pageable);
        return PagingResponse.<FamilyRelationshipResDto>builder()
                .content(page.getContent().stream().map(familyRelationshipMapper::toResDto).toList())
                .total(page.getTotalElements())
                .page(page.getNumber())
                .size(page.getSize())
                .totalPages(page.getTotalPages())
                .build();
    }

    @Override
    public PagingResponse<FamilyRelationshipResDto> filter(FamilyRelationshipFilterRequest filter, Pageable pageable) {
        Specification<FamilyRelationship> spec = Specification.where(null);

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

        Page<FamilyRelationship> page = familyRelationshipRepository.findAll(spec, pageable);
        return PagingResponse.<FamilyRelationshipResDto>builder()
                .content(page.getContent().stream().map(familyRelationshipMapper::toResDto).toList())
                .total(page.getTotalElements())
                .page(page.getNumber())
                .size(page.getSize())
                .totalPages(page.getTotalPages())
                .build();
    }

    @Override
    public FamilyRelationshipResDto getById(UUID id) {
        FamilyRelationship relationship = familyRelationshipRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy mối quan hệ gia đình: " + id));
        return familyRelationshipMapper.toResDto(relationship);
    }

    @Override
    public FamilyRelationshipResDto save(FamilyRelationshipRequest request) {
        FamilyRelationship relationship = familyRelationshipMapper.toEntity(request);
        relationship = familyRelationshipRepository.save(relationship);
        return familyRelationshipMapper.toResDto(relationship);
    }

    @Override
    public FamilyRelationshipResDto update(FamilyRelationshipRequest request, UUID id) {
        FamilyRelationship relationship = familyRelationshipRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy mối quan hệ gia đình: " + id));
        familyRelationshipMapper.partialUpdate(relationship, request);
        relationship = familyRelationshipRepository.save(relationship);
        return familyRelationshipMapper.toResDto(relationship);
    }

    @Override
    public void changeStatus(UUID id) {
        FamilyRelationship relationship = familyRelationshipRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy mối quan hệ gia đình: " + id));
        relationship.setStatus(relationship.getStatus().equals(Status.ACTIVE) ? Status.INACTIVE : Status.ACTIVE);
        familyRelationshipRepository.save(relationship);
    }

    @Override
    public void delete(UUID id) {
        FamilyRelationship relationship = familyRelationshipRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy mối quan hệ gia đình: " + id));
        relationship.setStatus(Status.DELETED);
        familyRelationshipRepository.save(relationship);
    }
} 