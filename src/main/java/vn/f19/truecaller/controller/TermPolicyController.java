package vn.f19.truecaller.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.dto.PaginatedResponseDto;
import vn.f19.truecaller.dto.ResponseDto;
import vn.f19.truecaller.dto.req.TermPolicyReqDto;
import vn.f19.truecaller.entity.TermPolicy;
import vn.f19.truecaller.service.TermPolicyService;

@RestController
@RequestMapping("/v1/policy")
@CrossOrigin("*")
@RequiredArgsConstructor
public class TermPolicyController {
    private final TermPolicyService termPolicyService;

    @GetMapping("")
    public ResponseEntity<PaginatedResponseDto<TermPolicy>> getTermPolicy(Pageable pageable) {
        return ResponseEntity.ok(termPolicyService.getTermPolicies(pageable));
    }

    @GetMapping("/list")
    public ResponseEntity<PaginatedResponseDto<TermPolicy>> getListTermPolicy(Pageable pageable) {
        return ResponseEntity.ok(termPolicyService.getLists(pageable));
    }

    @GetMapping("/{version}")
    public ResponseEntity<ResponseDto> detailByVersion(@PathVariable Integer version) {
        return ResponseEntity.ok(termPolicyService.detail(version));
    }

    @PostMapping
    public ResponseEntity<ResponseDto> save(@RequestBody TermPolicyReqDto termPolicyReqDto) {
        return ResponseEntity.ok(termPolicyService.save(termPolicyReqDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDto> update(@RequestBody TermPolicyReqDto termPolicyReqDto, @PathVariable Long id) {
        return ResponseEntity.ok(termPolicyService.update(termPolicyReqDto, id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> changeStatus(@PathVariable Long id) {
        termPolicyService.changeStatus(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        termPolicyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
