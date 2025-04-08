package vn.f19.contrast.dto;

import java.util.List;
import java.util.Map;

public class UserRequestPost {
	private String username;
	private String firstName;
	private String lastName;
	private boolean enabled;
	private List<Credential> credentials;
	private Map<String, String> attributes;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public List<Credential> getCredentials() {
		return credentials;
	}

	public void setCredentials(List<Credential> credentials) {
		this.credentials = credentials;
	}

	public Map<String, String> getAttributes() {
		return attributes;
	}

	public void setAttributes(Map<String, String> attributes) {
		this.attributes = attributes;
	}

	public static class Credential {

		private String type;
		private String value;
		private boolean temporary;

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public String getValue() {
			return value;
		}

		public void setValue(String value) {
			this.value = value;
		}

		public boolean isTemporary() {
			return temporary;
		}

		public void setTemporary(boolean temporary) {
			this.temporary = temporary;
		}

		public Credential(String type, String value, boolean temporary) {
			super();
			this.type = type;
			this.value = value;
			this.temporary = temporary;
		}

	}
}
