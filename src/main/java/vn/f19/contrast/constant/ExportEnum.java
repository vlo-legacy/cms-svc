package vn.f19.contrast.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ExportEnum {

    USERS("users.xlsx","Danh_sach_tai_khoan"),
    ROLES("roles.xlsx","Danh_sach_nhom_quyen");

    private String templateName;
    private String outputFileName;

}
