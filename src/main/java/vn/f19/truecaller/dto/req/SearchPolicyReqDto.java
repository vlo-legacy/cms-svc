package vn.f19.truecaller.dto.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchPolicyReqDto {
    private String keySearch;
    private String version;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive;
}
