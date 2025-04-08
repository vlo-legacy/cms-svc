package vn.f19.contrast.service;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RolesResource;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import vn.f19.contrast.dto.RoleDTO;
import vn.f19.contrast.entity.RoleEntity;
import vn.f19.contrast.exception.ResourceNotFoundException;
import vn.f19.contrast.repository.RoleRepository;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class RoleService {

	private static final Logger logger = LoggerFactory.getLogger(RoleService.class);

	@Autowired
	private Keycloak keycloak;

	@Value("${keycloak.realm}")
	private String realm;

	@Value("${keycloak.clientId}")
	private String clientId;

	private String clientUUID;

	@Autowired
	private RoleRepository roleRepository;

	public RoleService(@Value("${keycloak.realm}") String realm, @Value("${keycloak.clientId}") String clientId) {
		this.realm = realm;
		this.clientId = clientId;
	}

	private synchronized String getClientUUID() {
		if (clientUUID == null) {
			try {
				logger.info("Initializing clientUUID for realm: {} and clientId: {}", realm, clientId);
				clientUUID = keycloak.realm(realm).clients().findByClientId(clientId).get(0).getId();
				logger.info("Successfully initialized clientUUID: {}", clientUUID);
			} catch (IndexOutOfBoundsException e) {
				logger.error("Client with ID '{}' not found in realm '{}'", clientId, realm, e);
				tryGetClientUUIDFromDatabase();
				if (clientUUID == null) {
					throw new IllegalStateException(
							"Client with ID '" + clientId + "' not found in realm '" + realm + "'", e);
				}
			} catch (Exception e) {
				logger.error("Error getting clientUUID from Keycloak", e);
				tryGetClientUUIDFromDatabase();
				if (clientUUID == null) {
					throw new IllegalStateException("Error getting clientUUID", e);
				}
			}
		}
		return clientUUID;
	}

	private void tryGetClientUUIDFromDatabase() {
		try {
			logger.info("Attempting to get clientUUID from database for realm: {} and clientId: {}", realm, clientId);
			String dbClientUUID = roleRepository.findClientUUID(realm, clientId);
			if (dbClientUUID != null && !dbClientUUID.isEmpty()) {
				clientUUID = dbClientUUID;
				logger.info("Successfully retrieved clientUUID from database: {}", clientUUID);
			} else {
				logger.warn("Could not find clientUUID in database for realm: {} and clientId: {}", realm, clientId);
			}
		} catch (Exception e) {
			logger.error("Error getting clientUUID from database", e);
		}
	}

	public List<RoleDTO> getAllRoles() {
		List<RoleRepresentation> roles = keycloak.realm(realm).clients().get(getClientUUID()).roles().list(false);

		Map<String, RoleDTO> roleDTOMap = new HashMap<>();

		RolesResource rolesResource = keycloak.realm(realm).clients().get(getClientUUID()).roles();

		Map<String, Set<RoleRepresentation>> compositeRolesMap = new HashMap<>();

		roles.stream().filter(RoleRepresentation::isComposite).forEach(role -> {
			compositeRolesMap.put(role.getName(), rolesResource.get(role.getName()).getRoleComposites());
		});

		List<RoleDTO> result = roles.parallelStream().map(this::convertToRoleDTO)
				.collect(java.util.stream.Collectors.toList());

		for (RoleDTO roleDTO : result) {
			roleDTOMap.put(roleDTO.getName(), roleDTO);
		}

		for (Map.Entry<String, Set<RoleRepresentation>> entry : compositeRolesMap.entrySet()) {
			String parentRoleName = entry.getKey();
			Set<RoleRepresentation> childRoles = entry.getValue();

			for (RoleRepresentation childRole : childRoles) {
				RoleDTO childRoleDTO = roleDTOMap.get(childRole.getName());
				if (childRoleDTO != null) {
					childRoleDTO.setParentRoleName(parentRoleName);
				}
			}
		}

		return result;
	}

	private void processRoleTree(String type, List<RoleDTO> roles, Map<String, RoleDTO> roleDTOMap) {
		for (RoleDTO role : roles) {
			if (role.getSubRoles() == null || role.getSubRoles().isEmpty()) {
				role.setLeaf(true);
				continue;
			}

			boolean allSubRolesAreLeaves = true;
			for (RoleDTO subRole : role.getSubRoles()) {
				if (subRole.getSubRoles() != null && !subRole.getSubRoles().isEmpty()) {
					allSubRolesAreLeaves = false;
					break;
				}
			}

			List<String> actions = new ArrayList<>();
			if (Objects.equals(type, "ADD")) {
				for (RoleDTO subRole : role.getSubRoles()) {
					if (subRole.getName().contains("VIEW")) {
						actions.add(subRole.getName());
					}
				}
			}
			role.setAction(actions);

			processRoleTree(type, role.getSubRoles(), roleDTOMap);

			if (allSubRolesAreLeaves) {
				for (RoleDTO subRole : role.getSubRoles()) {
					subRole.setParentRoleName(role.getName());
					subRole.setLeaf(true);
				}
				role.setSubRoles(new ArrayList<>());
			}
		}
	}

	public RoleDTO createRole(RoleDTO roleDTO) {
		RoleRepresentation role = new RoleRepresentation();
		role.setName(roleDTO.getName());
		role.setDescription(roleDTO.getDescription());

		if (roleDTO.getAttributes() != null && !roleDTO.getAttributes().isEmpty()) {
			role.setAttributes(roleDTO.getAttributes());
		}

		keycloak.realm(realm).clients().get(getClientUUID()).roles().create(role);

		if (roleDTO.getParentRoleName() != null && !roleDTO.getParentRoleName().isEmpty()) {
			RoleRepresentation parentRole = keycloak.realm(realm).clients().get(getClientUUID()).roles()
					.get(roleDTO.getParentRoleName()).toRepresentation();

			if (parentRole != null) {
				RoleRepresentation createdRole = keycloak.realm(realm).clients().get(getClientUUID()).roles()
						.get(roleDTO.getName()).toRepresentation();

				keycloak.realm(realm).clients().get(getClientUUID()).roles().get(parentRole.getName())
						.addComposites(Collections.singletonList(createdRole));
			}
		}

		return roleDTO;
	}

	public RoleDTO updateRole(String roleName, RoleDTO roleDTO) {
		try {
			RoleRepresentation role = keycloak.realm(realm).clients().get(getClientUUID()).roles().get(roleName)
					.toRepresentation();

			role.setDescription(roleDTO.getDescription());

			if (roleDTO.getAttributes() != null) {
				role.setAttributes(roleDTO.getAttributes());
			}

			keycloak.realm(realm).clients().get(getClientUUID()).roles().get(roleName).update(role);

			return roleDTO;
		} catch (Exception e) {
			throw new ResourceNotFoundException("Role", "name", roleName);
		}
	}

	public void deleteRole(String roleName) {
		try {
			List<RoleRepresentation> allRoles = keycloak.realm(realm).clients().get(getClientUUID()).roles().list();

			RoleRepresentation roleToDelete = keycloak.realm(realm).clients().get(getClientUUID()).roles().get(roleName)
					.toRepresentation();

			for (RoleRepresentation potentialParent : allRoles) {
				if (potentialParent.isComposite()) {
					Set<RoleRepresentation> composites = keycloak.realm(realm).clients().get(getClientUUID()).roles()
							.get(potentialParent.getName()).getRoleComposites();

					boolean isParent = composites.stream().anyMatch(r -> r.getName().equals(roleName));

					if (isParent) {
						keycloak.realm(realm).clients().get(getClientUUID()).roles().get(potentialParent.getName())
								.deleteComposites(Collections.singletonList(roleToDelete));
					}
				}
			}

			keycloak.realm(realm).clients().get(getClientUUID()).roles().get(roleName).remove();
		} catch (Exception e) {
			throw new ResourceNotFoundException("Role", "name", roleName);
		}
	}

	public void addChildRole(String parentRoleName, String childRoleName) {
		try {
			RoleRepresentation parentRole = keycloak.realm(realm).clients().get(getClientUUID()).roles()
					.get(parentRoleName).toRepresentation();

			RoleRepresentation childRole = keycloak.realm(realm).clients().get(getClientUUID()).roles()
					.get(childRoleName).toRepresentation();

			keycloak.realm(realm).clients().get(getClientUUID()).roles().get(parentRoleName)
					.addComposites(Collections.singletonList(childRole));
		} catch (Exception e) {
			if (e instanceof ResourceNotFoundException) {
				throw e;
			}
			throw new ResourceNotFoundException("Role", "name", parentRoleName + " or " + childRoleName);
		}
	}

	public void removeChildRole(String parentRoleName, String childRoleName) {
		try {
			RoleRepresentation parentRole = keycloak.realm(realm).clients().get(getClientUUID()).roles()
					.get(parentRoleName).toRepresentation();

			RoleRepresentation childRole = keycloak.realm(realm).clients().get(getClientUUID()).roles()
					.get(childRoleName).toRepresentation();

			keycloak.realm(realm).clients().get(getClientUUID()).roles().get(parentRoleName)
					.deleteComposites(Collections.singletonList(childRole));
		} catch (Exception e) {
			if (e instanceof ResourceNotFoundException) {
				throw e;
			}
			throw new ResourceNotFoundException("Role", "name", parentRoleName + " or " + childRoleName);
		}
	}

	public List<Map<String, Object>> getUsersWithRole(String roleName) {
		List<Map<String, Object>> result = new ArrayList<>();

		List<UserRepresentation> users = keycloak.realm(realm).clients().get(getClientUUID()).roles().get(roleName)
				.getUserMembers();

		for (UserRepresentation user : users) {
			Map<String, Object> userMap = new HashMap<>();
			userMap.put("id", user.getId());
			userMap.put("username", user.getUsername());
			userMap.put("firstName", user.getFirstName());
			userMap.put("lastName", user.getLastName());
			userMap.put("email", user.getEmail());
			userMap.put("attributes", user.getAttributes());

			result.add(userMap);
		}

		return result;
	}

	public void assignRoleToUser(String roleName, String userId) {
		RoleRepresentation role = keycloak.realm(realm).clients().get(getClientUUID()).roles().get(roleName)
				.toRepresentation();

		keycloak.realm(realm).users().get(userId).roles().clientLevel(getClientUUID())
				.add(Collections.singletonList(role));
	}

	public void removeRoleFromUser(String roleName, String userId) {
		RoleRepresentation role = keycloak.realm(realm).clients().get(getClientUUID()).roles().get(roleName)
				.toRepresentation();

		keycloak.realm(realm).users().get(userId).roles().clientLevel(getClientUUID())
				.remove(Collections.singletonList(role));
	}

	public RoleDTO getRole(String roleName) {
		try {
			RoleRepresentation role = keycloak.realm(realm).clients().get(getClientUUID()).roles().get(roleName)
					.toRepresentation();

			return convertToRoleDTO(role);
		} catch (Exception e) {
			throw new ResourceNotFoundException("Role", "name", roleName);
		}
	}

	private RoleDTO convertToRoleDTO(RoleRepresentation role) {
		RoleDTO roleDTO = new RoleDTO();
		roleDTO.setName(role.getName());
		roleDTO.setDescription(role.getDescription());

		if (role.getAttributes() != null) {
			Map<String, List<String>> attributes = role.getAttributes();
			roleDTO.setAttributes(attributes);

			if (attributes.containsKey("attributes")) {
				roleDTO.setAttributesList(attributes.get("attributes"));
			} else if (!attributes.isEmpty()) {
				List<String> allValues = new ArrayList<>();
				for (List<String> values : attributes.values()) {
					allValues.addAll(values);
				}
				roleDTO.setAttributesList(allValues);
			}
		}

		roleDTO.setLeaf(false);

		return roleDTO;
	}

	public List<RoleDTO> getFlatRoleList() {
		try {
			// Get all roles for the client from the database
			List<RoleEntity> allRoles = roleRepository.findAllClientRoles(realm, clientId);
			logger.info("Found {} roles for realm {} and clientId {}", allRoles.size(), realm, clientId);

			// Extract role IDs for batch attribute query
			List<String> roleIds = allRoles.stream().map(RoleEntity::getId)
					.collect(java.util.stream.Collectors.toList());

			// Get all role attributes in a single query
			Map<String, Map<String, List<String>>> roleAttributesMap = new HashMap<>();
			if (!roleIds.isEmpty()) {
				List<Object[]> allAttributes = roleRepository.getRoleAttributesBatch(roleIds);
				logger.info("Found {} role attributes", allAttributes.size());

				// Organize attributes by role ID
				for (Object[] attr : allAttributes) {
					String roleId = (String) attr[0];
					String name = (String) attr[1];
					String value = (String) attr[2];

					if (roleId == null || name == null || value == null) {
						continue;
					}

					roleAttributesMap.computeIfAbsent(roleId, k -> new HashMap<>())
							.computeIfAbsent(name, k -> new ArrayList<>()).add(value);
				}
			}

			List<RoleDTO> flatRoles = new ArrayList<>();

			// Convert all roles to DTOs with attributes from the batch query
			for (RoleEntity role : allRoles) {
				RoleDTO roleDTO = new RoleDTO();
				roleDTO.setName(role.getName());
				roleDTO.setDescription(role.getDescription());
				roleDTO.setLeaf(false);

				// Add attributes from the batch query
				Map<String, List<String>> attributes = roleAttributesMap.get(role.getId());
				if (attributes != null && !attributes.isEmpty()) {
					roleDTO.setAttributes(attributes);

					if (attributes.containsKey("attributes")) {
						roleDTO.setAttributesList(attributes.get("attributes"));
					} else {
						List<String> allValues = new ArrayList<>();
						for (List<String> values : attributes.values()) {
							allValues.addAll(values);
						}
						roleDTO.setAttributesList(allValues);
					}
				}

				flatRoles.add(roleDTO);
			}

			return flatRoles;
		} catch (Exception e) {
			logger.error("Error getting flat role list", e);
			return new ArrayList<>();
		}
	}

	public RoleDTO convertRoleRepresentationToDTO(RoleRepresentation role) {
		return convertToRoleDTO(role);
	}

	public List<RoleDTO> getRoleTreeFromDatabase(String type) throws Exception {
		try {
			List<RoleEntity> allRoles = roleRepository.findAllClientRoles(realm, clientId);

			List<String> roleIds = allRoles.stream().map(RoleEntity::getId)
					.collect(java.util.stream.Collectors.toList());

			Map<String, Map<String, List<String>>> roleAttributesMap = new HashMap<>();
			if (!roleIds.isEmpty()) {
				List<Object[]> allAttributes = roleRepository.getRoleAttributesBatch(roleIds);

				for (Object[] attr : allAttributes) {
					String roleId = (String) attr[0];
					String name = (String) attr[1];
					String value = (String) attr[2];

					if (roleId == null || name == null || value == null) {
						continue;
					}

					roleAttributesMap.computeIfAbsent(roleId, k -> new HashMap<>())
							.computeIfAbsent(name, k -> new ArrayList<>()).add(value);
				}
			}

			Map<String, RoleEntity> roleEntityMap = new HashMap<>();
			Map<String, RoleDTO> roleDTOMap = new HashMap<>();
			List<RoleDTO> rootRoles = new ArrayList<>();

			for (RoleEntity role : allRoles) {
				roleEntityMap.put(role.getId(), role);

				RoleDTO roleDTO = new RoleDTO();
				roleDTO.setName(role.getName());
				roleDTO.setDescription(role.getDescription());
				roleDTO.setLeaf(false);

				Map<String, List<String>> attributes = roleAttributesMap.get(role.getId());
				if (attributes != null && !attributes.isEmpty()) {
					roleDTO.setAttributes(attributes);

					if (attributes.containsKey("attributes")) {
						roleDTO.setAttributesList(attributes.get("attributes"));
					} else {
						List<String> allValues = new ArrayList<>();
						for (List<String> values : attributes.values()) {
							allValues.addAll(values);
						}
						roleDTO.setAttributesList(allValues);
					}
				}

				roleDTOMap.put(roleDTO.getName(), roleDTO);
			}

			List<Object[]> compositeRoles = roleRepository.getCompositeRoles(realm, clientId);

			for (Object[] composite : compositeRoles) {
				String parentId = (String) composite[0];
				String childId = (String) composite[1];
				String parentName = (String) composite[2];
				String childName = (String) composite[3];

				RoleEntity parentEntity = roleEntityMap.get(parentId);
				RoleEntity childEntity = roleEntityMap.get(childId);

				if (parentEntity != null && childEntity != null) {
					RoleDTO parentDTO = roleDTOMap.get(parentName);
					RoleDTO childDTO = roleDTOMap.get(childName);

					if (parentDTO != null && childDTO != null) {
						childDTO.setParentRoleName(parentName);
						parentDTO.addSubRole(childDTO);
					}
				}
			}

			for (RoleDTO roleDTO : roleDTOMap.values()) {
				if (roleDTO.getParentRoleName() == null) {
					rootRoles.add(roleDTO);
				}
			}

			processRoleTree(type, rootRoles, roleDTOMap);

			return rootRoles;
		} catch (Exception e) {
			logger.error("Error getting role tree from database", e);
			throw new Exception("Lỗi: " + e.getMessage());
		}
	}

	public String getRealm() {
		return realm;
	}

	public String getClientId() {
		return clientId;
	}

	public RoleRepository getRoleRepository() {
		return roleRepository;
	}
}