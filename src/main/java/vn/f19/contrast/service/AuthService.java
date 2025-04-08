package vn.f19.contrast.service;

import org.springframework.http.ResponseEntity;

import vn.f19.contrast.dto.ChangePasswordRequest;
import vn.f19.contrast.dto.ForgotPasswordRequest;
import vn.f19.contrast.dto.LoginRequest;
import vn.f19.contrast.dto.LoginResponse;
import vn.f19.contrast.dto.ResetPasswordRequest;
import vn.f19.contrast.dto.ResponseDTO;
import vn.f19.contrast.dto.SendOtpRequest;
import vn.f19.contrast.dto.SendOtpResponse;
import vn.f19.contrast.dto.VerifyOtpRequest;
import vn.f19.contrast.dto.VerifyOtpResponse;


public interface AuthService {

	ResponseEntity<ResponseDTO<LoginResponse>> login(LoginRequest request);

	ResponseEntity<ResponseDTO<String>> logout(String refreshToken, String authHeader);

	ResponseEntity<ResponseDTO<LoginResponse>> refreshToken(String refreshToken);
	
	ResponseEntity<ResponseDTO<String>> changePassword(ChangePasswordRequest request, String authHeader);
	
	ResponseEntity<ResponseDTO<String>> forgotPassword(ForgotPasswordRequest request);
	
	ResponseEntity<ResponseDTO<String>> resetPassword(ResetPasswordRequest request);
	
	ResponseEntity<ResponseDTO<SendOtpResponse>> sendOtp(SendOtpRequest request);
	
	ResponseEntity<ResponseDTO<VerifyOtpResponse>> verifyOtp(VerifyOtpRequest request);

}
