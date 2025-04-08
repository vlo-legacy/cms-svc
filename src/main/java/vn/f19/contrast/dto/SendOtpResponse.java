package vn.f19.contrast.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SendOtpResponse {
    private String message;
    private String otpId;
    private long expiryTimeInMillis;
} 