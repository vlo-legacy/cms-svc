package vn.f19.truecaller.app.domain.dto.res;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TermPolicyResDto {
    private String id;
    private String policyName;
    private Integer version;
    private String content;
    private String status;
    private Date createdDate;

    public TermPolicyResDto(String id, String policyName, Integer version, String content, Boolean status, Date createdDate) {
        this.id = id;
        this.policyName = policyName;
        this.version = version;
        this.content = content;
        this.status = status.toString();
        this.createdDate = createdDate;
    }
}
