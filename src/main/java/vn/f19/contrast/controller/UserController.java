package vn.f19.contrast.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.f19.contrast.dto.PaginatedResponse;
import vn.f19.contrast.dto.QueryUserDTO;
import vn.f19.contrast.dto.ResponseDTO;
import vn.f19.contrast.dto.UserDTO;
import vn.f19.contrast.service.UserService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping
	public ResponseDTO<String> createUser(@RequestBody UserDTO userDTO) {
		return userService.createUser(userDTO);
	}

	@GetMapping("/{userId}")
	public ResponseDTO<UserDTO> getUser(@PathVariable String userId) {
		return userService.getUser(userId);
	}

	@GetMapping("/getAll")
	public ResponseDTO<List<UserDTO>> getAllUsers() {
		return userService.getAllUsers();
	}

	@PostMapping("/search")
	public PaginatedResponse<UserDTO> searchUsers(@RequestBody QueryUserDTO queryUserDTO) {
		return userService.searchUsersFromDatabase(queryUserDTO);
	}

	@PutMapping("/{userId}")
	public ResponseDTO<String> updateUser(@PathVariable String userId, @RequestBody UserDTO userDTO) {
		return userService.updateUser(userId, userDTO);
	}

	@DeleteMapping("/{userId}")
	public ResponseDTO<String> deleteUser(@PathVariable String userId) {
		return userService.deleteUser(userId);
	}

	@GetMapping("/currentUser")
	public ResponseDTO<Map<String, Object>> getCurrentUserInfo(@RequestHeader("Authorization") String authHeader) {
		return userService.getCurrentUserInfoFromDatabase(authHeader);
	}

	@GetMapping("/current/role-tree")
	public ResponseDTO<List<Map<String, Object>>> getCurrentUserRoleTree(
			@RequestHeader("Authorization") String authHeader) {
		return userService.getCurrentUserRoleTreeFromDatabase(authHeader);
	}

}