package vn.f19.contrast.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import vn.f19.contrast.dto.ChangePasswordRequest;
import vn.f19.contrast.dto.ForgotPasswordRequest;
import vn.f19.contrast.dto.LoginRequest;
import vn.f19.contrast.dto.LoginResponse;
import vn.f19.contrast.dto.ResetPasswordRequest;
import vn.f19.contrast.dto.ResponseDTO;
import vn.f19.contrast.dto.SendOtpRequest;
import vn.f19.contrast.dto.SendOtpResponse;
import vn.f19.contrast.dto.TokenRequest;
import vn.f19.contrast.dto.VerifyOtpRequest;
import vn.f19.contrast.dto.VerifyOtpResponse;
import vn.f19.contrast.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	Logger log = LoggerFactory.getLogger(AuthController.class);

	@Autowired
	private AuthService loginService;

	@PostMapping("/login")
	public ResponseEntity<ResponseDTO<LoginResponse>> login(@RequestBody LoginRequest loginRequest) {
		return loginService.login(loginRequest);
	}

	@PostMapping("/refresh")
	public ResponseEntity<ResponseDTO<LoginResponse>> refreshToken(@RequestBody TokenRequest tokenRequest) {
		return loginService.refreshToken(tokenRequest.getRefreshToken());
	}

	@PostMapping("/logout")
	public ResponseEntity<ResponseDTO<String>> logout(@RequestBody TokenRequest tokenRequest,
			@RequestHeader(value = "Authorization", required = false) String authHeader) {
		return loginService.logout(tokenRequest.getRefreshToken(), authHeader);
	}

	@PostMapping("/change-password")
	public ResponseEntity<ResponseDTO<String>> changePassword(@RequestBody ChangePasswordRequest changePasswordRequest,
			@RequestHeader(value = "Authorization", required = true) String authHeader) {
		log.info("Change password request received");
		return loginService.changePassword(changePasswordRequest, authHeader);
	}
	
	@PostMapping("/forgot-password")
	public ResponseEntity<ResponseDTO<String>> forgotPassword(@RequestBody ForgotPasswordRequest request) {
		log.info("Forgot password request received for email: {}", request.getEmail());
		return loginService.forgotPassword(request);
	}
	
	@PostMapping("/reset-password")
	public ResponseEntity<ResponseDTO<String>> resetPassword(@RequestBody ResetPasswordRequest request) {
		log.info("Reset password request received with token");
		return loginService.resetPassword(request);
	}
	
	@PostMapping("/send-otp")
	public ResponseEntity<ResponseDTO<SendOtpResponse>> sendOtp(@RequestBody SendOtpRequest request) {
		log.info("Send OTP request received for phone number: {}", request.getPhoneNumber());
		return loginService.sendOtp(request);
	}

	@PostMapping("/verify-otp")
	public ResponseEntity<ResponseDTO<VerifyOtpResponse>> verifyOtp(@RequestBody VerifyOtpRequest request) {
		log.info("Verify OTP request received for phone number: {}", request.getPhoneNumber());
		return loginService.verifyOtp(request);
	}
}
