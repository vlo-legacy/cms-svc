package vn.f19.contrast.service.impl;

import java.util.List;
import java.util.HashMap;
import java.util.Optional;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.Random;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.keycloak.representations.idm.UserSessionRepresentation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.transaction.annotation.Transactional;

import vn.f19.contrast.dto.ChangePasswordRequest;
import vn.f19.contrast.dto.LoginRequest;
import vn.f19.contrast.dto.LoginResponse;
import vn.f19.contrast.dto.ResponseDTO;
import vn.f19.contrast.service.AuthService;
import vn.f19.contrast.util.JwtUtil;
import vn.f19.contrast.dto.ForgotPasswordRequest;
import vn.f19.contrast.dto.ResetPasswordRequest;
import vn.f19.contrast.entity.PasswordResetToken;
import vn.f19.contrast.repository.PasswordResetTokenRepository;
import vn.f19.contrast.dto.SendOtpRequest;
import vn.f19.contrast.dto.SendOtpResponse;
import vn.f19.contrast.entity.OtpEntity;
import vn.f19.contrast.repository.OtpRepository;
import vn.f19.contrast.dto.VerifyOtpRequest;
import vn.f19.contrast.dto.VerifyOtpResponse;

@Service
public class AuthServiceImpl implements AuthService {

	@Value("${keycloak.auth-server-url}")
	private String BASE_URL;
	@Value("${keycloak.token-path}")
	private String TOKEN_PATH;
	@Value("${keycloak.clientSecret}")
	private String CLIENT_SECRET;
	@Value("${keycloak.grant-type}")
	private String GRANT_TYPE;
	@Value("${keycloak.clientId}")
	private String CLIENT_ID;

	@Value("${keycloak.realm}")
	private String keycloakRealm;
	@Value("${keycloak.max-concurent-sessions}")
	private int maxConcurentSessions;

	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	private Keycloak keycloak;


	@Autowired
	private PasswordResetTokenRepository passwordResetTokenRepository;

	@Autowired
	private OtpRepository otpRepository;

	@Override
	public ResponseEntity<ResponseDTO<LoginResponse>> login(LoginRequest request) {
		if (getActiveSessionsCount(request.getUsername()) >= maxConcurentSessions) {
			// return
			// ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ResponseDTO.error("Maximum
			// concurrent sessions reached"));
		}

		String tokenUrl = BASE_URL.concat(TOKEN_PATH);
		try {
			HttpEntity<MultiValueMap<String, String>> httpEntity = createLoginRequest(request.getUsername(),
					request.getPassword(), CLIENT_ID, CLIENT_SECRET, GRANT_TYPE, request.isRememberMe());

			ResponseEntity<LoginResponse> loginResponse = restTemplate.postForEntity(tokenUrl, httpEntity,
					LoginResponse.class);

			return ResponseEntity.ok(ResponseDTO.success(loginResponse.getBody()));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.OK).body(ResponseDTO.error("Sai tài khoản hoặc mật khẩu !"));
		}
	}

	private HttpEntity<MultiValueMap<String, String>> createLoginRequest(String username, String password,
			String clientId, String clientSecret, String grantType, boolean rememberMe) {

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

		MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
		map.add("username", username);
		map.add("password", password);
		map.add("client_id", clientId);
		map.add("client_secret", clientSecret);
		map.add("grant_type", grantType);

		if (rememberMe) {
			map.add("scope", "offline_access");
			map.add("remember_me", "true");
		}

		return new HttpEntity<>(map, headers);
	}

	private int getActiveSessionsCount(String username) {
		try {
			List<UserRepresentation> getUser = keycloak.realm(keycloakRealm).users().search(username);
			if (getUser.isEmpty()) {
				return 0;
			}
			String userId = getUser.get(0).getId();

			List<UserSessionRepresentation> sessions = keycloak.realm(keycloakRealm).users().get(userId)
					.getUserSessions();
			return sessions.size();
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@Override
	public ResponseEntity<ResponseDTO<String>> logout(String refreshToken, String authHeader) {
		String logoutUrl = BASE_URL + "/realms/" + keycloakRealm + "/protocol/openid-connect/logout";

		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

			MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
			map.add("client_id", CLIENT_ID);
			map.add("client_secret", CLIENT_SECRET);

			// Extract access token from Authorization header if present
			String accessToken = null;
			if (authHeader != null && authHeader.startsWith("Bearer ")) {
				accessToken = authHeader.substring(7);
			}

			// Add tokens to the request
			if (accessToken != null) {
				map.add("token", accessToken);
				map.add("token_type_hint", "access_token");
			}

			if (refreshToken != null && !refreshToken.isEmpty()) {
				// If both tokens are provided, prioritize refresh token for logout
				// as it will invalidate the entire session
				map.add("refresh_token", refreshToken);
			}

			HttpEntity<MultiValueMap<String, String>> httpEntity = new HttpEntity<>(map, headers);
			restTemplate.postForEntity(logoutUrl, httpEntity, String.class);

			// Optionally, you can also call the token revocation endpoint
			revokeToken(accessToken, refreshToken);

			return ResponseEntity.ok(ResponseDTO.success("Đăng xuất thành công !"));
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ResponseDTO.error("Lỗi: " + e.getMessage()));
		}
	}

	private void revokeToken(String accessToken, String refreshToken) {
		String revocationUrl = BASE_URL + "/realms/" + keycloakRealm + "/protocol/openid-connect/revoke";

		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

			// First revoke the access token if available
			if (accessToken != null && !accessToken.isEmpty()) {
				MultiValueMap<String, String> accessTokenMap = new LinkedMultiValueMap<>();
				accessTokenMap.add("client_id", CLIENT_ID);
				accessTokenMap.add("client_secret", CLIENT_SECRET);
				accessTokenMap.add("token", accessToken);
				accessTokenMap.add("token_type_hint", "access_token");

				HttpEntity<MultiValueMap<String, String>> accessTokenEntity = new HttpEntity<>(accessTokenMap, headers);
				restTemplate.postForEntity(revocationUrl, accessTokenEntity, String.class);
			}

			// Then revoke the refresh token if available
			if (refreshToken != null && !refreshToken.isEmpty()) {
				MultiValueMap<String, String> refreshTokenMap = new LinkedMultiValueMap<>();
				refreshTokenMap.add("client_id", CLIENT_ID);
				refreshTokenMap.add("client_secret", CLIENT_SECRET);
				refreshTokenMap.add("token", refreshToken);
				refreshTokenMap.add("token_type_hint", "refresh_token");

				HttpEntity<MultiValueMap<String, String>> refreshTokenEntity = new HttpEntity<>(refreshTokenMap,
						headers);
				restTemplate.postForEntity(revocationUrl, refreshTokenEntity, String.class);
			}
		} catch (Exception e) {
			// Log the error but don't fail the entire logout process
			System.err.println("Lỗi: " + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ResponseDTO<LoginResponse>> refreshToken(String refreshToken) {
		String tokenUrl = BASE_URL.concat(TOKEN_PATH);
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

			MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
			map.add("client_id", CLIENT_ID);
			map.add("client_secret", CLIENT_SECRET);
			map.add("grant_type", "refresh_token");
			map.add("refresh_token", refreshToken);

			HttpEntity<MultiValueMap<String, String>> httpEntity = new HttpEntity<>(map, headers);
			ResponseEntity<LoginResponse> loginResponse = restTemplate.postForEntity(tokenUrl, httpEntity,
					LoginResponse.class);

			return ResponseEntity.ok(ResponseDTO.success(loginResponse.getBody()));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ResponseDTO.error("Lỗi: " + e.getMessage()));
		}
	}

	/**
	 * Validates the current password for a user directly with Keycloak
	 * 
	 * @param username The username
	 * @param password The password to validate
	 * @return true if the password is valid, false otherwise
	 */
	private boolean validatePassword(String username, String password) {
		try {
			String tokenUrl = BASE_URL.concat(TOKEN_PATH);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

			MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
			map.add("username", username);
			map.add("password", password);
			map.add("client_id", CLIENT_ID);
			map.add("client_secret", CLIENT_SECRET);
			map.add("grant_type", "password");

			HttpEntity<MultiValueMap<String, String>> httpEntity = new HttpEntity<>(map, headers);

			restTemplate.postForEntity(tokenUrl, httpEntity, Object.class);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public ResponseEntity<ResponseDTO<String>> changePassword(ChangePasswordRequest request, String authHeader) {
		try {
			// Validate request
			if (request.getNewPassword() == null || request.getNewPassword().isEmpty()) {
				return ResponseEntity.badRequest().body(ResponseDTO.error("Mật khẩu mới không được để trống !"));
			}

			if (!request.getNewPassword().equals(request.getConfirmPassword())) {
				return ResponseEntity.badRequest()
						.body(ResponseDTO.error("Mật khẩu mới và xác nhận mật khẩu không trùng khớp !"));
			}

			if (authHeader == null || !authHeader.startsWith("Bearer ")) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ResponseDTO.error("Không có quyền !"));
			}

			String token = authHeader.substring(7);

			String userId = JwtUtil.extractUserId(token);
			if (userId == null) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ResponseDTO.error("Không có quyền !"));
			}

			String username = JwtUtil.extractUsername(token);
			if (username == null) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ResponseDTO.error("Không có quyền !"));
			}

			if (!validatePassword(username, request.getCurrentPassword())) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(ResponseDTO.error("Mật khẩu hiện tại không chính xác !"));
			}

			CredentialRepresentation credential = new CredentialRepresentation();
			credential.setType(CredentialRepresentation.PASSWORD);
			credential.setValue(request.getNewPassword());
			credential.setTemporary(false);

			keycloak.realm(keycloakRealm).users().get(userId).resetPassword(credential);

			// Set the passwordChanged attribute to true to indicate that the user has
			// changed their password
			UserRepresentation user = keycloak.realm(keycloakRealm).users().get(userId).toRepresentation();
			if (user.getAttributes() == null) {
				user.setAttributes(new java.util.HashMap<>());
			}
			user.getAttributes().put("passwordChanged", java.util.List.of("true"));
			keycloak.realm(keycloakRealm).users().get(userId).update(user);

			return ResponseEntity.ok(ResponseDTO.success("Đổi mật khẩu thành công !"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ResponseDTO.error("Lỗi : " + e.getMessage()));
		}
	}

	@Override
	@Transactional
	public ResponseEntity<ResponseDTO<String>> forgotPassword(ForgotPasswordRequest request) {
		try {
			String phoneNumber = request.getPhoneNumber();
			
			// Validate phone number
			if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
				return ResponseEntity.badRequest()
						.body(ResponseDTO.error("Số điện thoại không được để trống !"));
			}
			
			// Create and send OTP
			SendOtpRequest otpRequest = new SendOtpRequest(phoneNumber);
			ResponseEntity<ResponseDTO<SendOtpResponse>> otpResponse = sendOtp(otpRequest);
			
			if (otpResponse.getStatusCode() == HttpStatus.OK && otpResponse.getBody() != null 
					&& otpResponse.getBody().getStatus() == 1) {
				return ResponseEntity.ok(ResponseDTO.success("Mã OTP đã được gửi đến số điện thoại của bạn"));
			} else {
				// If there was an error sending OTP, return the error
				String errorMsg = otpResponse.getBody() != null ? otpResponse.getBody().getError() : "Không thể gửi OTP";
				return ResponseEntity.status(otpResponse.getStatusCode()).body(ResponseDTO.error(errorMsg));
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.internalServerError().body(ResponseDTO.error("Lỗi: " + e.getMessage()));
		}
	}

	@Override
	@Transactional
	public ResponseEntity<ResponseDTO<String>> resetPassword(ResetPasswordRequest request) {
		try {
			String phoneNumber = request.getPhoneNumber();
			String otpCode = request.getOtpCode();
			String newPassword = request.getNewPassword();
			String confirmPassword = request.getConfirmPassword();

			// Validate inputs
			if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
				return ResponseEntity.badRequest().body(ResponseDTO.error("Số điện thoại không được để trống"));
			}

			if (otpCode == null || otpCode.trim().isEmpty()) {
				return ResponseEntity.badRequest().body(ResponseDTO.error("Mã OTP không được để trống"));
			}

			if (newPassword == null || newPassword.trim().isEmpty()) {
				return ResponseEntity.badRequest().body(ResponseDTO.error("Mật khẩu mới không được để trống"));
			}

			if (!newPassword.equals(confirmPassword)) {
				return ResponseEntity.badRequest()
						.body(ResponseDTO.error("Mật khẩu mới và xác nhận mật khẩu không trùng khớp"));
			}

			// First, verify the OTP
			VerifyOtpRequest verifyRequest = new VerifyOtpRequest();
			verifyRequest.setPhoneNumber(phoneNumber);
			verifyRequest.setOtpCode(otpCode);
			
			ResponseEntity<ResponseDTO<VerifyOtpResponse>> verifyResponse = verifyOtp(verifyRequest);
			
			// Check if OTP verification was successful
			if (verifyResponse.getStatusCode() != HttpStatus.OK || 
					verifyResponse.getBody() == null || 
					verifyResponse.getBody().getStatus() != 1 ||
					verifyResponse.getBody().getData() == null ||
					!verifyResponse.getBody().getData().isVerified()) {
				
				String errorMsg = (verifyResponse.getBody() != null && verifyResponse.getBody().getData() != null) 
						? verifyResponse.getBody().getData().getMessage() 
						: "Mã OTP không hợp lệ hoặc đã hết hạn";
				
				return ResponseEntity.badRequest().body(ResponseDTO.error(errorMsg));
			}
			
			// Find the user by phone number
			List<UserRepresentation> users = keycloak.realm(keycloakRealm).users().search(phoneNumber, null, null, null, 0, 1);
			if (users.isEmpty()) {
				return ResponseEntity.badRequest().body(ResponseDTO.error("Không tìm thấy tài khoản với số điện thoại này"));
			}
			
			UserRepresentation user = users.get(0);
			String userId = user.getId();
			
			// Update the password
			CredentialRepresentation credential = new CredentialRepresentation();
			credential.setType(CredentialRepresentation.PASSWORD);
			credential.setValue(newPassword);
			credential.setTemporary(false);

			keycloak.realm(keycloakRealm).users().get(userId).resetPassword(credential);

			// Update user attributes
			if (user.getAttributes() == null) {
				user.setAttributes(new HashMap<>());
			}
			user.getAttributes().put("passwordChanged", java.util.List.of("true"));
			keycloak.realm(keycloakRealm).users().get(userId).update(user);

			return ResponseEntity.ok(ResponseDTO.success("Đặt lại mật khẩu thành công. Vui lòng đăng nhập với mật khẩu mới."));
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.internalServerError().body(ResponseDTO.error("Lỗi: " + e.getMessage()));
		}
	}

	@Override
	@Transactional
	public ResponseEntity<ResponseDTO<SendOtpResponse>> sendOtp(SendOtpRequest request) {
		try {
			// Validate phone number
			if (request.getPhoneNumber() == null || request.getPhoneNumber().trim().isEmpty()) {
				return ResponseEntity.badRequest()
						.body(ResponseDTO.error("Số điện thoại không được để trống !"));
			}
			
			// Generate 6-digit OTP
			String otpCode = generateOtp();
			
			// Set OTP expiry time (5 minutes from now)
			LocalDateTime now = LocalDateTime.now();
			LocalDateTime expiryTime = now.plusMinutes(5);
			
			// Save OTP to database
			OtpEntity otpEntity = new OtpEntity();
			otpEntity.setPhoneNumber(request.getPhoneNumber());
			otpEntity.setOtpCode(otpCode);
			otpEntity.setCreatedAt(now);
			otpEntity.setExpiryDate(expiryTime);
			otpEntity.setUsed(false);
			
			otpRepository.save(otpEntity);
			
			// In a real application, this is where you would call an SMS service to send the OTP
			// For example: smsService.sendSms(request.getPhoneNumber(), "Your OTP is: " + otpCode);
			
			// Create response
			SendOtpResponse response = new SendOtpResponse();
			response.setMessage("OTP gửi thành công đến số điện thoại " + request.getPhoneNumber());
			response.setOtpId(otpEntity.getId().toString());
			response.setExpiryTimeInMillis(expiryTime.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli());
			
			return ResponseEntity.ok(ResponseDTO.success(response));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ResponseDTO.error("Lỗi: " + e.getMessage()));
		}
	}
	
	private String generateOtp() {
		// Generate a random 6-digit number
		Random random = new Random();
		int otp = 100000 + random.nextInt(900000);
		return String.valueOf(otp);
	}

	@Override
	@Transactional
	public ResponseEntity<ResponseDTO<VerifyOtpResponse>> verifyOtp(VerifyOtpRequest request) {
		try {
			// Validate phone number and OTP
			if (request.getPhoneNumber() == null || request.getPhoneNumber().trim().isEmpty()) {
				VerifyOtpResponse response = new VerifyOtpResponse(false, "Số điện thoại không được để trống !");
				return ResponseEntity.badRequest().body(ResponseDTO.success(response));
			}
			
			if (request.getOtpCode() == null || request.getOtpCode().trim().isEmpty()) {
				VerifyOtpResponse response = new VerifyOtpResponse(false, "Mã OTP không được để trống !");
				return ResponseEntity.badRequest().body(ResponseDTO.success(response));
			}
			
			// Check if OTP is valid
			Optional<OtpEntity> otpOptional = otpRepository.findByPhoneNumberAndOtpCodeAndUsedFalseAndExpiryDateAfter(
					request.getPhoneNumber(), 
					request.getOtpCode(), 
					LocalDateTime.now()
			);
			
			if (otpOptional.isEmpty()) {
				VerifyOtpResponse response = new VerifyOtpResponse(false, "Mã OTP không hợp lệ hoặc đã hết hạn !");
				return ResponseEntity.ok(ResponseDTO.success(response));
			}
			
			// Mark OTP as used
			OtpEntity otp = otpOptional.get();
			otp.setUsed(true);
			otpRepository.save(otp);
			
			// OTP is valid
			VerifyOtpResponse response = new VerifyOtpResponse(true, "Xác thực OTP thành công !");
			return ResponseEntity.ok(ResponseDTO.success(response));
		} catch (Exception e) {
			VerifyOtpResponse response = new VerifyOtpResponse(false, "Lỗi: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ResponseDTO.success(response));
		}
	}
}
