package vn.f19.truecaller.app.controller.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.domain.dto.CountryResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.payload.request.CountryRequest;
import vn.f19.truecaller.app.service.CountryService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/countries")
@Tag(name = "Country Controller", description = "Country management APIs")
public class CountryController {
//    private final CountryService countryService;
//
//    @GetMapping
//    @Operation(summary = "Get all countries")
//    public BaseResponse<PagingResponse<CountryResDto>> getCountries(Pageable pageable) {
//        log.info("Request GET /countries");
//        var response = countryService.getCountries(pageable);
//        log.info("Response GET /countries: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @GetMapping("/{id}")
//    @Operation(summary = "Get country by ID")
//    public BaseResponse<CountryResDto> getById(@PathVariable String id) {
//        log.info("Request GET /countries/{}", id);
//        var response = countryService.getById(id);
//        log.info("Response GET /countries/{}: {}", id, response);
//        return BaseResponse.ok(response);
//    }
//
//    @PostMapping
//    @Operation(summary = "Create new country")
//    public BaseResponse<?> save(@RequestBody CountryRequest countryRequest) {
//        log.info("Request POST /countries: {}", countryRequest);
//        var response = countryService.save(countryRequest);
//        log.info("Response POST /countries: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @PutMapping("/{id}")
//    @Operation(summary = "Update country")
//    public BaseResponse<?> update(@RequestBody CountryRequest countryRequest, @PathVariable String id) {
//        log.info("Request PUT /countries/{}: {}", id, countryRequest);
//        var response = countryService.update(countryRequest, id);
//        log.info("Response PUT /countries/{}: {}", id, response);
//        return BaseResponse.ok(response);
//    }
//
//    @PatchMapping("/{id}")
//    @Operation(summary = "Change country status")
//    public ResponseEntity<Void> changeStatus(@PathVariable String id) {
//        log.info("Request PATCH /countries/{}", id);
//        countryService.changeStatus(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @DeleteMapping("/{id}")
//    @Operation(summary = "Delete country")
//    public ResponseEntity<Void> delete(@PathVariable String id) {
//        log.info("Request DELETE /countries/{}", id);
//        countryService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
} 