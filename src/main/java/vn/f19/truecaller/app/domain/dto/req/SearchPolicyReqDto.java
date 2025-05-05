package vn.f19.truecaller.app.domain.dto.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchPolicyReqDto {
    private String keySearch;
    private String version;
    private String startDate;
    private String endDate;
    private Boolean isActive;
}
