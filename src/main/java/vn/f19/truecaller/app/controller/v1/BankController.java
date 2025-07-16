package vn.f19.truecaller.app.controller.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.domain.dto.BankResDto;
import vn.f19.truecaller.fw.web.rest.base.PagingResponse;
import vn.f19.truecaller.app.domain.payload.request.BankRequest;
import vn.f19.truecaller.app.service.BankService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/banks")
@Tag(name = "Bank Controller", description = "Bank management APIs")
public class BankController {
//    private final BankService bankService;
//
//    @GetMapping
//    @Operation(summary = "Get all banks")
//    public BaseResponse<PagingResponse<BankResDto>> getBanks(Pageable pageable) {
//        log.info("Request GET /banks");
//        var response = bankService.getBanks(pageable);
//        log.info("Response GET /banks: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @GetMapping("/{id}")
//    @Operation(summary = "Get bank by ID")
//    public BaseResponse<BankResDto> getById(@PathVariable String id) {
//        log.info("Request GET /banks/{}", id);
//        var response = bankService.getById(id);
//        log.info("Response GET /banks/{}: {}", id, response);
//        return BaseResponse.ok(response);
//    }
//
//    @PostMapping
//    @Operation(summary = "Create new bank")
//    public BaseResponse<BankResDto> save(@RequestBody BankRequest bankRequest) {
//        log.info("Request POST /banks: {}", bankRequest);
//        var response = bankService.save(bankRequest);
//        log.info("Response POST /banks: {}", response);
//        return BaseResponse.ok(response);
//    }
//
//    @PutMapping("/{id}")
//    @Operation(summary = "Update bank")
//    public BaseResponse<BankResDto> update(@RequestBody BankRequest bankRequest, @PathVariable String id) {
//        log.info("Request PUT /banks/{}: {}", id, bankRequest);
//        var response = bankService.update(bankRequest, id);
//        log.info("Response PUT /banks/{}: {}", id, response);
//        return BaseResponse.ok(response);
//    }
//
//    @PatchMapping("/{id}")
//    @Operation(summary = "Change bank status")
//    public ResponseEntity<Void> changeStatus(@PathVariable String id) {
//        log.info("Request PATCH /banks/{}", id);
//        bankService.changeStatus(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @DeleteMapping("/{id}")
//    @Operation(summary = "Delete bank")
//    public ResponseEntity<Void> delete(@PathVariable String id) {
//        log.info("Request DELETE /banks/{}", id);
//        bankService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
} 