//package vn.f19.contrast.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import vn.f19.contrast.dto.ResponseDTO;
//import vn.f19.contrast.dto.RoleDTO;
//import vn.f19.contrast.service.RoleService;
//
//import java.util.*;
//
//@RestController
//@RequestMapping("/api/roles")
//public class RoleController {
//
//	@Autowired
//	RoleService roleService;
//
//	@GetMapping
//	public ResponseDTO<List<RoleDTO>> getAllRoles() {
//		try {
//			List<RoleDTO> roles = roleService.getAllRoles();
//			return ResponseDTO.success(roles);
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@GetMapping("/tree")
//	public ResponseDTO<List<RoleDTO>> getRoleTree(@RequestParam String type) {
//		try {
//			List<RoleDTO> roleTree = roleService.getRoleTreeFromDatabase(type);
//			return ResponseDTO.success(roleTree);
//		} catch (Exception e) {
//			System.out.print(e.getMessage());
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@PostMapping
//	public ResponseDTO<RoleDTO> createRole(@RequestBody RoleDTO roleDTO) {
//		try {
//			RoleDTO createdRole = roleService.createRole(roleDTO);
//			return ResponseDTO.success(createdRole);
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@PutMapping("/{roleName}")
//	public ResponseDTO<RoleDTO> updateRole(@PathVariable String roleName, @RequestBody RoleDTO roleDTO) {
//		try {
//			RoleDTO updatedRole = roleService.updateRole(roleName, roleDTO);
//			return ResponseDTO.success(updatedRole);
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@DeleteMapping("/{roleName}")
//	public ResponseDTO<String> deleteRole(@PathVariable String roleName) {
//		try {
//			roleService.deleteRole(roleName);
//			return ResponseDTO.success("Xóa quyền thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@PostMapping("/{parentRoleName}/children/{childRoleName}")
//	public ResponseDTO<String> addChildRole(@PathVariable String parentRoleName, @PathVariable String childRoleName) {
//		try {
//			roleService.addChildRole(parentRoleName, childRoleName);
//			return ResponseDTO.success("Thêm quyền con thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@DeleteMapping("/{parentRoleName}/children/{childRoleName}")
//	public ResponseDTO<String> removeChildRole(@PathVariable String parentRoleName,
//			@PathVariable String childRoleName) {
//		try {
//			roleService.removeChildRole(parentRoleName, childRoleName);
//			return ResponseDTO.success("Xóa quyền con thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@GetMapping("/{roleName}/users")
//	public ResponseDTO<List<Map<String, Object>>> getUsersWithRole(@PathVariable String roleName) {
//		try {
//			List<Map<String, Object>> users = roleService.getUsersWithRole(roleName);
//			return ResponseDTO.success(users);
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@PostMapping("/{roleName}/users/{userId}")
//	public ResponseDTO<String> assignRoleToUser(@PathVariable String roleName, @PathVariable String userId) {
//		try {
//			roleService.assignRoleToUser(roleName, userId);
//			return ResponseDTO.success("Gán quyền cho người dùng thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@DeleteMapping("/{roleName}/users/{userId}")
//	public ResponseDTO<String> removeRoleFromUser(@PathVariable String roleName, @PathVariable String userId) {
//		try {
//			roleService.removeRoleFromUser(roleName, userId);
//			return ResponseDTO.success("Xóa quyền khỏi người dùng thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//}