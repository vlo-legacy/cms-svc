package vn.f19.contrast.dto;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class RoleDTO {
	private String name;
	private String description;
	private List<RoleDTO> subRoles;
	private String parentRoleName;
	
	@JsonIgnore
	private Map<String, List<String>> attributes;
	
	@JsonProperty("attributes")
	private List<String> attributesList;
	
	private List<String> action;
	
	private boolean isLeaf;

	public List<String> getAction() {
		return action;
	}

	public void setAction(List<String> action) {
		this.action = action;
	}

	public RoleDTO() {
		this.subRoles = new ArrayList<>();
		this.attributes = new HashMap<>();
		this.attributesList = new ArrayList<>();
		this.action = new ArrayList<>();
		this.isLeaf = false;
	}

	public RoleDTO(String name, String description) {
		this.name = name;
		this.description = description;
		this.subRoles = new ArrayList<>();
		this.attributes = new HashMap<>();
		this.attributesList = new ArrayList<>();
		this.action = new ArrayList<>();
		this.isLeaf = false;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<RoleDTO> getSubRoles() {
		return subRoles;
	}

	public void setSubRoles(List<RoleDTO> subRoles) {
		this.subRoles = subRoles;
	}

	public void addSubRole(RoleDTO subRole) {
		this.subRoles.add(subRole);
	}

	public String getParentRoleName() {
		return parentRoleName;
	}

	public void setParentRoleName(String parentRoleName) {
		this.parentRoleName = parentRoleName;
	}

	@JsonIgnore
	public Map<String, List<String>> getAttributes() {
		return attributes;
	}

	public void setAttributes(Map<String, List<String>> attributes) {
		this.attributes = attributes;
	}

	public void addAttribute(String key, List<String> values) {
		this.attributes.put(key, values);
	}

	public void addAttributeValue(String key, String value) {
		if (!this.attributes.containsKey(key)) {
			this.attributes.put(key, new ArrayList<>());
		}
		this.attributes.get(key).add(value);
	}

	public List<String> getAttribute(String key) {
		return this.attributes.get(key);
	}

	public void removeAttribute(String key) {
		this.attributes.remove(key);
	}

	@JsonProperty("attributes")
	public List<String> getAttributesList() {
		return attributesList;
	}

	public void setAttributesList(List<String> attributesList) {
		this.attributesList = attributesList;
	}

	public void addAttributeToList(String attribute) {
		this.attributesList.add(attribute);
	}

	public void addAction(String actionItem) {
		if (this.action == null) {
			this.action = new ArrayList<>();
		}
		this.action.add(actionItem);
	}

	public boolean isLeaf() {
		return isLeaf;
	}

	public void setLeaf(boolean isLeaf) {
		this.isLeaf = isLeaf;
	}
}