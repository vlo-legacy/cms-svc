package vn.f19.contrast.dto.export;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GroupExportDTO {

    private long stt;
    private String id;
    private String name;
    private String description;

}
