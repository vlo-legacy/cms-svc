package vn.f19.truecaller.app.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Status {

    INACTIVE, ACTIVE, DELETED;

    public static Status changeStatus(Status currentStatus) {
        return switch (currentStatus) {
            case ACTIVE -> INACTIVE;
            case INACTIVE -> ACTIVE;
            default -> currentStatus;
        };
    }

    public static Status getDeleted() {
        return Status.DELETED;
    }

}
