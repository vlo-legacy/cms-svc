package vn.f19.truecaller.app.controller.v1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.common.enums.PolicyStatus;
import vn.f19.truecaller.app.common.enums.PolicyType;
import vn.f19.truecaller.app.domain.payload.request.PolicyChangeStatus;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;
import vn.f19.truecaller.app.domain.payload.request.SearchPolicyRequest;
import vn.f19.truecaller.app.service.TermPolicyService;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/v1/policy")
@CrossOrigin("*")
@RequiredArgsConstructor
public class TermPolicyController {
    private final TermPolicyService termPolicyService;

    @GetMapping
    public BaseResponse<?> getTermPolicy(Pageable pageable) {
        log.info("Request POST /policy: {}", pageable);
        var response = termPolicyService.getTermPolicies(pageable);
        log.info("Response POST /policy: {}", response);
        return BaseResponse.ok(response);
    }

    @GetMapping("/list")
    public BaseResponse<?> getListTermPolicy(@ModelAttribute SearchPolicyRequest searchPolicyRequest, Pageable pageable) {
        log.info("Request GET /policy/list: {}", searchPolicyRequest);
        var response = termPolicyService.getLists(searchPolicyRequest, pageable);
        log.info("Response GET /policy/list: {}", searchPolicyRequest);
        return BaseResponse.ok(response);
    }

    @GetMapping("/{type}")
    public ResponseEntity<?> webViewByVersion(@PathVariable PolicyType type) {
        return ResponseEntity.ok()
                .header("Content-Type", "text/html; charset=UTF-8")
                .body(termPolicyService.detail(type));
    }

    @PostMapping
    public BaseResponse<?> save(@RequestBody TermPolicyRequest termPolicyRequest) {
        log.info("Request POST /policy: {}", termPolicyRequest);
        var response = termPolicyService.save(termPolicyRequest);
        log.info("Response POST /policy: {}", response);
        return BaseResponse.ok(response);
    }

    @PutMapping("/{id}")
    public BaseResponse<?> update(@RequestBody TermPolicyRequest termPolicyRequest, @PathVariable UUID id) {
        log.info("Request PUT /policy: {}", termPolicyRequest);
        var response = termPolicyService.update(termPolicyRequest, id);
        log.info("Response PUT /policy: {}", termPolicyRequest);
        return BaseResponse.ok(response);
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<Void> changeStatus(@PathVariable UUID id, @RequestBody PolicyChangeStatus policyChangeStatus) {
        log.info("Request PUT /policy {} change status: {}", id, policyChangeStatus.getStatus());
        termPolicyService.changeStatus(id, policyChangeStatus);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        log.info("Request DELETE /policy: {}", id);
        termPolicyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
