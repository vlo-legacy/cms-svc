package vn.f19.truecaller.app.controller.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.domain.dto.FamilyRelationshipResDto;
import vn.f19.truecaller.app.domain.payload.request.FamilyRelationshipFilterRequest;
import vn.f19.truecaller.app.domain.payload.request.FamilyRelationshipRequest;
import vn.f19.truecaller.app.service.FamilyRelationshipService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/family-relationships")
@Tag(name = "Family Relationship Controller", description = "APIs for managing family relationships")
@SecurityRequirement(name = "Bearer Authentication")
public class FamilyRelationshipController {
//    private final FamilyRelationshipService familyRelationshipService;
//
//    @GetMapping
//    @Operation(summary = "Get all family relationships", description = "Retrieve a paginated list of all family relationships")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully retrieved family relationships",
//            content = @Content(schema = @Schema(implementation = PagingResponse.class))),
//        @ApiResponse(responseCode = "400", description = "Invalid request parameters"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<PagingResponse<FamilyRelationshipResDto>> getFamilyRelationships(
//            @Parameter(description = "Pagination and sorting parameters") Pageable pageable) {
//        log.info("Request GET /family-relationships");
//        var response = familyRelationshipService.getFamilyRelationships(pageable);
//        log.info("Response GET /family-relationships: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @PostMapping("/filter")
//    @Operation(summary = "Filter family relationships", description = "Filter family relationships by name, code, and status")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully filtered family relationships",
//            content = @Content(schema = @Schema(implementation = PagingResponse.class))),
//        @ApiResponse(responseCode = "400", description = "Invalid request body"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<PagingResponse<FamilyRelationshipResDto>> filter(
//            @Parameter(description = "Filter criteria", required = true)
//            @RequestBody FamilyRelationshipFilterRequest filter,
//            @Parameter(description = "Pagination and sorting parameters")
//            Pageable pageable) {
//        log.info("Request POST /family-relationships/filter: {}", filter);
//        var response = familyRelationshipService.filter(filter, pageable);
//        log.info("Response POST /family-relationships/filter: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @GetMapping("/{id}")
//    @Operation(summary = "Get family relationship by ID", description = "Retrieve a specific family relationship by its ID")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully retrieved family relationship",
//            content = @Content(schema = @Schema(implementation = FamilyRelationshipResDto.class))),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "404", description = "Family relationship not found"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<FamilyRelationshipResDto> getById(
//            @Parameter(description = "ID of the family relationship to retrieve", required = true)
//            @PathVariable UUID id) {
//        log.info("Request GET /family-relationships/{}", id);
//        var response = familyRelationshipService.getById(id);
//        log.info("Response GET /family-relationships/{}: {}", id, response);
//        return BaseResponse.ok(response);
//    }
//
//    @PostMapping
//    @Operation(summary = "Create new family relationship", description = "Create a new family relationship")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully created family relationship",
//            content = @Content(schema = @Schema(implementation = FamilyRelationshipResDto.class))),
//        @ApiResponse(responseCode = "400", description = "Invalid request body"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<FamilyRelationshipResDto> save(
//            @Parameter(description = "Family relationship details", required = true)
//            @RequestBody FamilyRelationshipRequest request) {
//        log.info("Request POST /family-relationships: {}", request);
//        var response = familyRelationshipService.save(request);
//        log.info("Response POST /family-relationships: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @PutMapping("/{id}")
//    @Operation(summary = "Update family relationship", description = "Update an existing family relationship by ID")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully updated family relationship",
//            content = @Content(schema = @Schema(implementation = FamilyRelationshipResDto.class))),
//        @ApiResponse(responseCode = "400", description = "Invalid request body"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "404", description = "Family relationship not found"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<FamilyRelationshipResDto> update(
//            @Parameter(description = "Family relationship details", required = true)
//            @RequestBody FamilyRelationshipRequest request,
//            @Parameter(description = "ID of the family relationship to update", required = true)
//            @PathVariable UUID id) {
//        log.info("Request PUT /family-relationships/{}: {}", id, request);
//        var response = familyRelationshipService.update(request, id);
//        log.info("Response PUT /family-relationships/{}: {}", id, response);
//        return BaseResponse.ok(response);
//    }
//
//    @PatchMapping("/{id}")
//    @Operation(summary = "Change family relationship status", description = "Toggle the status of a family relationship between ACTIVE and INACTIVE")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "204", description = "Successfully changed status"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "404", description = "Family relationship not found"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public ResponseEntity<Void> changeStatus(
//            @Parameter(description = "ID of the family relationship to change status", required = true)
//            @PathVariable UUID id) {
//        log.info("Request PATCH /family-relationships/{}", id);
//        familyRelationshipService.changeStatus(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @DeleteMapping("/{id}")
//    @Operation(summary = "Delete family relationship", description = "Soft delete a family relationship by ID")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "204", description = "Successfully deleted family relationship"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "404", description = "Family relationship not found"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public ResponseEntity<Void> delete(
//            @Parameter(description = "ID of the family relationship to delete", required = true)
//            @PathVariable UUID id) {
//        log.info("Request DELETE /family-relationships/{}", id);
//        familyRelationshipService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
}