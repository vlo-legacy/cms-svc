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
import vn.f19.truecaller.app.domain.dto.SocialMediaLinkResDto;
import vn.f19.truecaller.app.domain.payload.request.SocialMediaLinkFilterRequest;
import vn.f19.truecaller.app.domain.payload.request.SocialMediaLinkRequest;
import vn.f19.truecaller.app.service.SocialMediaLinkService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/social-media-links")
@Tag(name = "Social Media Link Controller", description = "APIs for managing social media links")
@SecurityRequirement(name = "Bearer Authentication")
public class SocialMediaLinkController {
//    private final SocialMediaLinkService socialMediaLinkService;
//
//    @GetMapping
//    @Operation(summary = "Get all social media links", description = "Retrieve a paginated list of all social media links")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully retrieved social media links",
//            content = @Content(schema = @Schema(implementation = PagingResponse.class))),
//        @ApiResponse(responseCode = "400", description = "Invalid request parameters"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<PagingResponse<SocialMediaLinkResDto>> getSocialMediaLinks(
//            @Parameter(description = "Pagination and sorting parameters") Pageable pageable) {
//        log.info("Request GET /social-media-links");
//        var response = socialMediaLinkService.getSocialMediaLinks(pageable);
//        log.info("Response GET /social-media-links: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @PostMapping("/filter")
//    @Operation(summary = "Filter social media links", description = "Filter social media links by name, code, and status")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully filtered social media links",
//            content = @Content(schema = @Schema(implementation = PagingResponse.class))),
//        @ApiResponse(responseCode = "400", description = "Invalid request body"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<PagingResponse<SocialMediaLinkResDto>> filter(
//            @Parameter(description = "Filter criteria", required = true)
//            @RequestBody SocialMediaLinkFilterRequest filter,
//            @Parameter(description = "Pagination and sorting parameters")
//            Pageable pageable) {
//        log.info("Request POST /social-media-links/filter: {}", filter);
//        var response = socialMediaLinkService.filter(filter, pageable);
//        log.info("Response POST /social-media-links/filter: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @GetMapping("/{id}")
//    @Operation(summary = "Get social media link by ID", description = "Retrieve a specific social media link by its ID")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully retrieved social media link",
//            content = @Content(schema = @Schema(implementation = SocialMediaLinkResDto.class))),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "404", description = "Social media link not found"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<SocialMediaLinkResDto> getById(
//            @Parameter(description = "ID of the social media link to retrieve", required = true)
//            @PathVariable UUID id) {
//        log.info("Request GET /social-media-links/{}", id);
//        var response = socialMediaLinkService.getById(id);
//        log.info("Response GET /social-media-links/{}: {}", id, response);
//        return BaseResponse.ok(response);
//    }
//
//    @PostMapping
//    @Operation(summary = "Create new social media link", description = "Create a new social media link")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully created social media link",
//            content = @Content(schema = @Schema(implementation = SocialMediaLinkResDto.class))),
//        @ApiResponse(responseCode = "400", description = "Invalid request body"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<SocialMediaLinkResDto> save(
//            @Parameter(description = "Social media link details", required = true)
//            @RequestBody SocialMediaLinkRequest request) {
//        log.info("Request POST /social-media-links: {}", request);
//        var response = socialMediaLinkService.save(request);
//        log.info("Response POST /social-media-links: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @PutMapping("/{id}")
//    @Operation(summary = "Update social media link", description = "Update an existing social media link by ID")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Successfully updated social media link",
//            content = @Content(schema = @Schema(implementation = SocialMediaLinkResDto.class))),
//        @ApiResponse(responseCode = "400", description = "Invalid request body"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "404", description = "Social media link not found"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public BaseResponse<SocialMediaLinkResDto> update(
//            @Parameter(description = "Social media link details", required = true)
//            @RequestBody SocialMediaLinkRequest request,
//            @Parameter(description = "ID of the social media link to update", required = true)
//            @PathVariable UUID id) {
//        log.info("Request PUT /social-media-links/{}: {}", id, request);
//        var response = socialMediaLinkService.update(request, id);
//        log.info("Response PUT /social-media-links/{}: {}", id, response);
//        return BaseResponse.ok(response);
//    }
//
//    @PatchMapping("/{id}")
//    @Operation(summary = "Change social media link status", description = "Toggle the status of a social media link between ACTIVE and INACTIVE")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "204", description = "Successfully changed status"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "404", description = "Social media link not found"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public ResponseEntity<Void> changeStatus(
//            @Parameter(description = "ID of the social media link to change status", required = true)
//            @PathVariable UUID id) {
//        log.info("Request PATCH /social-media-links/{}", id);
//        socialMediaLinkService.changeStatus(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @DeleteMapping("/{id}")
//    @Operation(summary = "Delete social media link", description = "Soft delete a social media link by ID")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "204", description = "Successfully deleted social media link"),
//        @ApiResponse(responseCode = "401", description = "Unauthorized - Bearer token is missing or invalid"),
//        @ApiResponse(responseCode = "404", description = "Social media link not found"),
//        @ApiResponse(responseCode = "500", description = "Internal server error")
//    })
//    public ResponseEntity<Void> delete(
//            @Parameter(description = "ID of the social media link to delete", required = true)
//            @PathVariable UUID id) {
//        log.info("Request DELETE /social-media-links/{}", id);
//        socialMediaLinkService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
} 