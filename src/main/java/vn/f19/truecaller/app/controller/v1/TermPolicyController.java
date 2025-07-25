package vn.f19.truecaller.app.controller.v1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.common.enums.PolicyType;
import vn.f19.truecaller.app.domain.payload.request.PolicyChangeStatus;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;
import vn.f19.truecaller.app.domain.payload.request.SearchPolicyRequest;
import vn.f19.truecaller.app.service.TermPolicyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.UUID;
import jakarta.validation.Valid;

@Slf4j
@RestController
@RequestMapping("/v1/policy")
@CrossOrigin("*")
@RequiredArgsConstructor
@Tag(name = "TermPolicyController", description = "Quản lý chính sách/điều khoản sử dụng")
public class TermPolicyController {
    private final TermPolicyService termPolicyService;

    @GetMapping
    @Operation(summary = "Lấy danh sách chính sách theo phân trang", description = "Trả về danh sách chính sách/điều khoản sử dụng với phân trang.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Thành công")
    })
    public BaseResponse<?> getTermPolicy(Pageable pageable) {
        log.info("Request POST /policy: {}", pageable);
        var response = termPolicyService.getTermPolicies(pageable);
        log.info("Response POST /policy: {}", response);
        return BaseResponse.ok(response);
    }

    @GetMapping("/list")
    @Operation(summary = "Tìm kiếm danh sách chính sách", description = "Tìm kiếm chính sách/điều khoản sử dụng theo điều kiện và phân trang.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Thành công")
    })
    public BaseResponse<?> getListTermPolicy(@ModelAttribute SearchPolicyRequest searchPolicyRequest, Pageable pageable) {
        log.info("Request GET /policy/list: {}", searchPolicyRequest);
        var response = termPolicyService.getLists(searchPolicyRequest, pageable);
        log.info("Response GET /policy/list: {}", searchPolicyRequest);
        return BaseResponse.ok(response);
    }

    @GetMapping("/webview/{type}")
    @Operation(summary = "Xem nội dung chính sách theo loại", description = "Trả về nội dung HTML của chính sách theo loại (type), chỉ cho phép chọn trong enum PolicyType.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Thành công")
    })
    public ResponseEntity<?> webViewByVersion(
            @Parameter(
                name = "type",
                description = "Loại chính sách",
                required = true,
                in = ParameterIn.PATH,
                schema = @Schema(implementation = PolicyType.class, allowableValues = {"TERMS_OF_SERVICE", "PRIVACY_POLICY", "TERMS_OF_USE"})
            )
            @PathVariable PolicyType type,
            @RequestParam(value = "languageCode", required = false, defaultValue = "vn") String languageCode) {
        return ResponseEntity.ok()
                .header("Content-Type", "text/html; charset=UTF-8")
                .body(termPolicyService.detail(type, languageCode));
    }

    @PostMapping
    @Operation(summary = "Tạo mới chính sách", description = "Tạo mới một chính sách/điều khoản sử dụng.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Thành công")
    })
    public BaseResponse<?> save(@RequestBody @Valid TermPolicyRequest termPolicyRequest) {
        log.info("Request POST /policy: {}", termPolicyRequest);
        var response = termPolicyService.save(termPolicyRequest);
        log.info("Response POST /policy: {}", response);
        return BaseResponse.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cập nhật chính sách", description = "Cập nhật thông tin một chính sách/điều khoản sử dụng.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Thành công")
    })
    public BaseResponse<?> update(@RequestBody @Valid TermPolicyRequest termPolicyRequest, @PathVariable UUID id) {
        log.info("Request PUT /policy: {}", termPolicyRequest);
        var response = termPolicyService.update(termPolicyRequest, id);
        log.info("Response PUT /policy: {}", termPolicyRequest);
        return BaseResponse.ok(response);
    }

    @PutMapping("/status/{id}")
    @Operation(summary = "Thay đổi trạng thái chính sách", description = "Thay đổi trạng thái (ACTIVE/INACTIVE) của chính sách.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Thành công")
    })
    public ResponseEntity<Void> changeStatus(@PathVariable UUID id, @RequestBody PolicyChangeStatus policyChangeStatus) {
        log.info("Request PUT /policy {} change status: {}", id, policyChangeStatus.getStatus());
        termPolicyService.changeStatus(id, policyChangeStatus);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Xóa chính sách", description = "Xóa mềm một chính sách/điều khoản sử dụng.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Thành công")
    })
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("Request DELETE /policy: {}", id);
        termPolicyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
