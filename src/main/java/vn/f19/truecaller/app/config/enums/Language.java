package vn.f19.truecaller.app.config.enums;

import lombok.Getter;

@Getter
public enum Language {
    VI("vi"),
    EN("en");

    private String code;

    Language(String code) {
        this.code = code;
    }

}
