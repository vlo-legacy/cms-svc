package vn.f19.truecaller.app.controller.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.domain.dto.ProvinceResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.payload.request.ProvinceRequest;
import vn.f19.truecaller.app.service.ProvinceService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/provinces")
@Tag(name = "Province Controller", description = "Province management APIs")
public class ProvinceController {
    private final ProvinceService provinceService;

    @GetMapping
    @Operation(summary = "Get all provinces")
    public BaseResponse<PagingResponse<ProvinceResDto>> getProvinces(Pageable pageable) {
        log.info("Request GET /provinces");
        var response = provinceService.getProvinces(pageable);
        log.info("Response GET /provinces: {}", response);
        return BaseResponse.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get province by ID")
    public BaseResponse<ProvinceResDto> getById(@PathVariable String id) {
        log.info("Request GET /provinces/{}", id);
        var response = provinceService.getById(id);
        log.info("Response GET /provinces/{}: {}", id, response);
        return BaseResponse.ok(response);
    }

    @PostMapping
    @Operation(summary = "Create new province")
    public BaseResponse<?> save(@RequestBody ProvinceRequest provinceRequest) {
        log.info("Request POST /provinces: {}", provinceRequest);
        var response = provinceService.save(provinceRequest);
        log.info("Response POST /provinces: {}", response);
        return BaseResponse.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update province")
    public BaseResponse<?> update(@RequestBody ProvinceRequest provinceRequest, @PathVariable String id) {
        log.info("Request PUT /provinces/{}: {}", id, provinceRequest);
        var response = provinceService.update(provinceRequest, id);
        log.info("Response PUT /provinces/{}: {}", id, response);
        return BaseResponse.ok(response);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Change province status")
    public ResponseEntity<Void> changeStatus(@PathVariable String id) {
        log.info("Request PATCH /provinces/{}", id);
        provinceService.changeStatus(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete province")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        log.info("Request DELETE /provinces/{}", id);
        provinceService.delete(id);
        return ResponseEntity.noContent().build();
    }
} 