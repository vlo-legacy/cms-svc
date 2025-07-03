package vn.f19.truecaller.app.controller.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.domain.dto.WardResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.payload.request.WardRequest;
import vn.f19.truecaller.app.service.WardService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/wards")
@Tag(name = "Ward Controller", description = "Ward management APIs")
public class WardController {
    private final WardService wardService;

    @GetMapping
    @Operation(summary = "Get all wards")
    public BaseResponse<PagingResponse<WardResDto>> getWards(Pageable pageable) {
        log.info("Request GET /wards");
        var response = wardService.getWards(pageable);
        log.info("Response GET /wards: {}", response);
        return BaseResponse.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get ward by ID")
    public BaseResponse<WardResDto> getById(@PathVariable String id) {
        log.info("Request GET /wards/{}", id);
        var response = wardService.getById(id);
        log.info("Response GET /wards/{}: {}", id, response);
        return BaseResponse.ok(response);
    }

    @PostMapping
    @Operation(summary = "Create new ward")
    public BaseResponse<?> save(@RequestBody WardRequest wardRequest) {
        log.info("Request POST /wards: {}", wardRequest);
        var response = wardService.save(wardRequest);
        log.info("Response POST /wards: {}", response);
        return BaseResponse.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update ward")
    public BaseResponse<?> update(@RequestBody WardRequest wardRequest, @PathVariable String id) {
        log.info("Request PUT /wards/{}: {}", id, wardRequest);
        var response = wardService.update(wardRequest, id);
        log.info("Response PUT /wards/{}: {}", id, response);
        return BaseResponse.ok(response);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Change ward status")
    public ResponseEntity<Void> changeStatus(@PathVariable String id) {
        log.info("Request PATCH /wards/{}", id);
        wardService.changeStatus(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete ward")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        log.info("Request DELETE /wards/{}", id);
        wardService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-province/{provinceCode}")
    @Operation(summary = "Get wards by province code")
    public BaseResponse<PagingResponse<WardResDto>> getWardsByProvinceCode(@PathVariable String provinceCode, Pageable pageable) {
        log.info("Request GET /wards/by-province/{}", provinceCode);
        var response = wardService.getWardsByProvinceCode(provinceCode, pageable);
        log.info("Response GET /wards/by-province/{}: {}", provinceCode, response);
        return BaseResponse.ok(response);
    }

    @GetMapping("/search")
    @Operation(summary = "Search wards by keyword")
    public BaseResponse<PagingResponse<WardResDto>> searchWards(@RequestParam String keyword, Pageable pageable) {
        log.info("Request GET /wards/search?keyword={}", keyword);
        var response = wardService.searchWards(keyword, pageable);
        log.info("Response GET /wards/search?keyword={}: {}", keyword, response);
        return BaseResponse.ok(response);
    }
} 