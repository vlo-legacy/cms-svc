//package vn.f19.contrast.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.Resource;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.beans.factory.annotation.Value;
//
//import vn.f19.contrast.dto.GroupDTO;
//import vn.f19.contrast.dto.ResponseDTO;
//import vn.f19.contrast.service.GroupService;
//import vn.f19.contrast.dto.PaginatedResponse;
//import vn.f19.contrast.dto.QueryGroupDTO;
//
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/groups")
//public class GroupController {
//
//	@Autowired
//	private GroupService groupService;
//
//	@Value("${keycloak.realm}")
//	private String realm;
//
//	@Value("${keycloak.clientId}")
//	private String clientId;
//
//	// @GetMapping
//	public ResponseDTO<List<GroupDTO>> getAllGroups() {
//		try {
//			List<GroupDTO> groups = groupService.getAllGroups();
//			return ResponseDTO.success(groups);
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@GetMapping("/{groupId}")
//	public ResponseDTO<GroupDTO> getGroup(@PathVariable String groupId) {
//		try {
//			GroupDTO group = groupService.getGroup(groupId);
//			return ResponseDTO.success(group);
//		} catch (Exception e) {
//			return ResponseDTO.error("Không tìm thấy nhóm");
//		}
//	}
//
//	@PostMapping
//	public ResponseDTO<GroupDTO> createGroup(@RequestBody GroupDTO groupDTO) {
//		try {
//			GroupDTO createdGroup = groupService.createGroup(groupDTO);
//			return ResponseDTO.success(createdGroup);
//		} catch (Exception e) {
//			return ResponseDTO.error("Lỗi: " + e.getMessage());
//		}
//	}
//
//	@PutMapping("/{groupId}")
//	public ResponseDTO<GroupDTO> updateGroup(@PathVariable String groupId, @RequestBody GroupDTO groupDTO) {
//		try {
//			GroupDTO updatedGroup = groupService.updateGroup(groupId, groupDTO);
//			return ResponseDTO.success(updatedGroup);
//		} catch (Exception e) {
//			return ResponseDTO.error("Không tìm thấy nhóm");
//		}
//	}
//
//	@DeleteMapping("/{groupId}")
//	public ResponseDTO<String> deleteGroup(@PathVariable String groupId) {
//		try {
//			groupService.deleteGroup(groupId);
//			return ResponseDTO.success("Xóa nhóm thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Không tìm thấy nhóm");
//		}
//	}
//
//	// @PostMapping("/{parentGroupId}/subgroups/{childGroupId}")
//	public ResponseDTO<String> addSubgroup(@PathVariable String parentGroupId, @PathVariable String childGroupId) {
//		try {
//			groupService.addSubgroup(parentGroupId, childGroupId);
//			return ResponseDTO.success("Thêm nhóm con thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Không tìm thấy nhóm");
//		}
//	}
//
//	/**
//	 * Remove a subgroup from a parent group
//	 */
//	// @DeleteMapping("/{parentGroupId}/subgroups/{childGroupId}")
//	public ResponseDTO<String> removeSubgroup(@PathVariable String parentGroupId, @PathVariable String childGroupId) {
//		try {
//			groupService.removeSubgroup(parentGroupId, childGroupId);
//			return ResponseDTO.success("Xóa nhóm con thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Không tìm thấy nhóm");
//		}
//	}
//
//	@GetMapping("/{groupId}/users")
//	public ResponseDTO<List<Map<String, Object>>> getUsersInGroup(@PathVariable String groupId) {
//		try {
//			List<Map<String, Object>> users = groupService.getUsersInGroup(groupId);
//			return ResponseDTO.success(users);
//		} catch (Exception e) {
//			return ResponseDTO.error("Không tìm thấy nhóm");
//		}
//	}
//
//	@PostMapping("/{groupId}/users/{userId}")
//	public ResponseDTO<String> addUserToGroup(@PathVariable String groupId, @PathVariable String userId) {
//		try {
//			groupService.addUserToGroup(groupId, userId);
//			return ResponseDTO.success("Thêm người dùng vào nhóm thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Không tìm thấy nhóm hoặc người dùng");
//		}
//	}
//
//	@DeleteMapping("/{groupId}/users/{userId}")
//	public ResponseDTO<String> removeUserFromGroup(@PathVariable String groupId, @PathVariable String userId) {
//		try {
//			groupService.removeUserFromGroup(groupId, userId);
//			return ResponseDTO.success("Xóa người dùng khỏi nhóm thành công");
//		} catch (Exception e) {
//			return ResponseDTO.error("Không tìm thấy nhóm hoặc người dùng");
//		}
//	}
//
//	@PostMapping("/search")
//	public PaginatedResponse<GroupDTO> searchGroups(@RequestBody QueryGroupDTO queryGroupDTO) {
//		return groupService.searchGroupsFromDatabase(queryGroupDTO);
//	}
//
//}