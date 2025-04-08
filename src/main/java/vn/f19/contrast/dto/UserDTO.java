package vn.f19.contrast.dto;

import java.util.List;

public class UserDTO {
	private String userName;
	private String fullName;
	private List<String> group;
	private List<String> groupName;
	private String unitManagement;
	private String nameUnitManagement;
	private String email;
	private String phone;
	private String position;
	private String id;
	private String des;
	private String lastLoginTime;

	public String getNameUnitManagement() {
		return nameUnitManagement;
	}

	public void setNameUnitManagement(String nameUnitManagement) {
		this.nameUnitManagement = nameUnitManagement;
	}

	public String getLastLoginTime() {
		return lastLoginTime;
	}

	public void setLastLoginTime(String lastLoginTime) {
		this.lastLoginTime = lastLoginTime;
	}

	public String getDes() {
		return des;
	}

	public void setDes(String des) {
		this.des = des;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public List<String> getGroup() {
		return group;
	}

	public void setGroup(List<String> group) {
		this.group = group;
	}

	public List<String> getGroupName() {
		return groupName;
	}

	public void setGroupName(List<String> groupName) {
		this.groupName = groupName;
	}

	public String getUnitManagement() {
		return unitManagement;
	}

	public void setUnitManagement(String unitManagement) {
		this.unitManagement = unitManagement;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public UserDTO() {
		super();
	}

}
