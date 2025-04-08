package vn.f19.contrast.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequest {
    private String phoneNumber;
    private String password;
    private String confirmPassword;
    private String fullName;
    private String occupation;
    private String email;
    private LocalDate dateOfBirth;
    private String gender;
    private String otpCode;
} 