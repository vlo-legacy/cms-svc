package vn.f19.truecaller.app.controller.v1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.domain.payload.request.TermPolicyRequest;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;
import vn.f19.truecaller.app.domain.payload.request.SearchPolicyRequest;
import vn.f19.truecaller.app.service.TermPolicyService;

@Slf4j
@RestController
@RequestMapping("/v1/policy")
@CrossOrigin("*")
@RequiredArgsConstructor
public class TermPolicyController {
    private final TermPolicyService termPolicyService;

    @GetMapping("")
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

    @GetMapping("/{version}")
    public ResponseEntity<?> webViewByVersion(@PathVariable Integer version) {
        return ResponseEntity.ok()
                .header("Content-Type", "text/html")
                .body(termPolicyService.detail(version));
    }

    @PostMapping
    public BaseResponse<?> save(@RequestBody TermPolicyRequest termPolicyRequest) {
        log.info("Request POST /policy: {}", termPolicyRequest);
        var response = termPolicyService.save(termPolicyRequest);
        log.info("Response POST /policy: {}", response);
        return BaseResponse.ok(response);
    }

    @PutMapping("/{id}")
    public BaseResponse<?> update(@RequestBody TermPolicyRequest termPolicyRequest, @PathVariable String id) {
        log.info("Request PUT /policy: {}", termPolicyRequest);
        var response = termPolicyService.update(termPolicyRequest, id);
        log.info("Response PUT /policy: {}", termPolicyRequest);
        return BaseResponse.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> changeStatus(@PathVariable String id) {
        log.info("Request PATCH /policy: {}", id);
        termPolicyService.changeStatus(id);;
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        log.info("Request DELETE /policy: {}", id);
        termPolicyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
