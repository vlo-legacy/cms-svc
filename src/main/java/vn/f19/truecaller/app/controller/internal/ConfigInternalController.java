package vn.f19.truecaller.app.controller.internal;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.app.domain.dto.ConfigDto;
import vn.f19.truecaller.app.service.ConfigService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;

import java.util.Set;

@Slf4j
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/internal/configs")
@Tag(name = "Config Controller", description = "Config management APIs")
public class ConfigInternalController {
    private final ConfigService service;

    @GetMapping
    @Operation(summary = "Get all configs key")
    public BaseResponse<Set<String>> getKeyConfigs() {
        log.info("Request GET /configs");
        var response = service.getKeys();
        log.info("Response GET /configs: {}", response);
        return BaseResponse.ok(response);
    }

    @GetMapping("/{key}")
    @Operation(summary = "Get config by key")
    public BaseResponse<ConfigDto> getByKey(@Valid @NotEmpty @PathVariable String key) {
        log.info("Request GET /configs/{}", key);
        var response = service.getByKey(key);
        log.info("Response GET /configs/{}: {}", key, response);
        return BaseResponse.ok(response);
    }

    @GetMapping("/value-of-key/{key}")
    @Operation(summary = "Get value of key")
    public BaseResponse<String> getValueOfKey(@Valid @NotEmpty @PathVariable String key) {
        log.info("Request GET /configs/value-of-key/{}", key);
        var response = service.getValOfKey(key);
        log.info("Response GET /configs/value-of-key/{}: {}", key, response);
        return BaseResponse.ok(response);
    }

} 