package vn.f19.contrast.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.ArrayList;

@AllArgsConstructor
public class QueryUserDTO {
	@Schema(description = "Page number", defaultValue = "0")
	private int page = 0;

	@Schema(description = "Page size", defaultValue = "10")
	private int size = 10;

	@Schema(description = "Filter by username")
	private String userName;

	@Schema(description = "Filter by fullname")
	private String fullName;

	@Schema(description = "Filter by unit managements")
	private List<String> unitManagements;
	
	@Schema(description = "Filter by group name")
	private String groupName;

//    @Schema(description = "Sort field (e.g., 'username', 'fullname', 'email')")
//    private String sortBy;
//    
//    @Schema(description = "Sort direction ('asc' or 'desc')", defaultValue = "asc")
//    private String sortDirection = "asc";
//    
//    @Schema(description = "Filter by enabled status")
//    private Boolean enabled;

	public QueryUserDTO() {
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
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

	public List<String> getUnitManagements() {
		return unitManagements;
	}

	public void setUnitManagements(List<String> unitManagements) {
		this.unitManagements = unitManagements;
	}
	
	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	// For backward compatibility
	@Deprecated
	public List<String> getParentUnits() {
		return unitManagements;
	}

	// For backward compatibility
	@Deprecated
	public void setParentUnits(List<String> parentUnits) {
		this.unitManagements = parentUnits;
	}

	// For backward compatibility
	@Deprecated
	public String getParentUnit() {
		return unitManagements != null && !unitManagements.isEmpty() ? unitManagements.get(0) : null;
	}

	// For backward compatibility
	@Deprecated
	public void setParentUnit(String parentUnit) {
		if (parentUnit != null) {
			if (unitManagements == null) {
				unitManagements = new ArrayList<>();
			}
			if (unitManagements.isEmpty()) {
				unitManagements.add(parentUnit);
			} else {
				unitManagements.set(0, parentUnit);
			}
		}
	}
}