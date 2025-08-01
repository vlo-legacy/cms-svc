package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Pageable;
import vn.f19.truecaller.app.common.enums.Status;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConfigFilter {
    private String keyword;
    private Status status;
    private Pageable pageable;
}
