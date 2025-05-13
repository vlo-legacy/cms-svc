package vn.f19.truecaller.app.controller.v1;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.app.domain.dto.PaginateDataDto;

@RestController
@RequestMapping("/v1/logging")
public class LoggingController {

    @GetMapping
    public ResponseEntity<PaginateDataDto> search() {
        return ResponseEntity.ok().build();
    }
}