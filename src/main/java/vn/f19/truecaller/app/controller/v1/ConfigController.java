package vn.f19.truecaller.app.controller.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.common.enums.Status;
import vn.f19.truecaller.app.domain.dto.ConfigDto;
import vn.f19.truecaller.app.domain.dto.ConfigFilter;
import vn.f19.truecaller.app.service.ConfigService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/configs")
@Tag(name = "Config Controller", description = "Config management APIs")
public class ConfigController {
    private final ConfigService service;

    @GetMapping
    @Operation(summary = "Get all configs")
    public BaseResponse<PagingResponse<ConfigDto>> getConfigs(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Status status,
            @RequestParam Pageable pageable) {
        log.info("Request GET /configs");
        var response = service.getConfigs(new ConfigFilter(keyword, status, pageable));
        log.info("Response GET /configs: {}", response);
        return BaseResponse.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get config by ID")
    public BaseResponse<ConfigDto> getById(@PathVariable UUID id) {
        log.info("Request GET /configs/{}", id);
        var response = service.getById(id);
        log.info("Response GET /configs/{}: {}", id, response);
        return BaseResponse.ok(response);
    }

    @PostMapping
    @Operation(summary = "Create new config")
    public BaseResponse<?> save(@RequestBody ConfigDto configRequest) {
        log.info("Request POST /configs: {}", configRequest);
        var response = service.save(configRequest);
        log.info("Response POST /configs: {}", response);
        return BaseResponse.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update config")
    public BaseResponse<?> update(@RequestBody ConfigDto configRequest, @PathVariable UUID id) {
        log.info("Request PUT /configs/{}: {}", id, configRequest);
        configRequest.setId(id);
        var response = service.save(configRequest);
        log.info("Response PUT /wards/{}: {}", id, response);
        return BaseResponse.ok(response);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Change config status")
    public ResponseEntity<Void> changeStatus(@PathVariable UUID id) {
        log.info("Request PATCH /configs/{}", id);
        service.changeStatus(id);
        return ResponseEntity.ok().build();

    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete config")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("Request DELETE /configs/{}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

} 