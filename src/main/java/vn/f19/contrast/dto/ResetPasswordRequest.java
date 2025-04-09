package vn.f19.contrast.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResetPasswordRequest {
    private String phoneNumber;
    private String otpCode;
    private String newPassword;
    private String confirmPassword;
} 