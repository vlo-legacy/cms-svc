package vn.f19.contrast.dto.export;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class UserExportDTO extends ExportDto {

    private String userName;
    private String fullName;
    private List<String> groupName;
    private String unitManagement;
    private String position;
    private String lastLoginTime;
    private String groups;

}
