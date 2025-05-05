package vn.f19.truecaller.app.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.fw.web.rest.base.ResponseDto;
import vn.f19.truecaller.app.domain.dto.req.SearchPolicyReqDto;
import vn.f19.truecaller.app.domain.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.app.service.TermPolicyService;

@RestController
@RequestMapping("/v1/policy")
@CrossOrigin("*")
@RequiredArgsConstructor
public class TermPolicyController {
    private final TermPolicyService termPolicyService;

    @GetMapping("")
    public ResponseEntity<ResponseDto> getTermPolicy(Pageable pageable) {
        return ResponseEntity.ok(termPolicyService.getTermPolicies(pageable));
    }

    @GetMapping("/list")
    public ResponseEntity<ResponseDto> getListTermPolicy(@ModelAttribute SearchPolicyReqDto searchPolicyReqDto, Pageable pageable) {
        return ResponseEntity.ok(termPolicyService.getLists(searchPolicyReqDto, pageable));
    }

    @GetMapping("/{version}")
    public ResponseEntity<?> webViewByVersion(@PathVariable Integer version) {
        return ResponseEntity.ok()
                .header("Content-Type", "text/html")
                .body(termPolicyService.detail(version));
    }

    @PostMapping
    public ResponseEntity<ResponseDto> save(@RequestBody TermPolicyReqDto termPolicyReqDto) {
        return ResponseEntity.ok(termPolicyService.save(termPolicyReqDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDto> update(@RequestBody TermPolicyReqDto termPolicyReqDto, @PathVariable String id) {
        return ResponseEntity.ok(termPolicyService.update(termPolicyReqDto, id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> changeStatus(@PathVariable String id) {
        termPolicyService.changeStatus(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        termPolicyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
