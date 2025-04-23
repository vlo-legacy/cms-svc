package vn.f19.truecaller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaginatedResponseDto<T> {
    private int page;
    private int pageSize;
    private long totalElements;
	private long totalPages;
    private List<T> data;

	public PaginatedResponseDto(Page<T> page) {
		this.page = page.getNumber();
		this.pageSize = page.getSize();
		this.totalElements = page.getTotalElements();
		this.totalPages = page.getTotalPages();
		this.data = page.getContent();
	}

	public static PaginatedResponseDto<String> errorResponse(String errorMessage) {
	    return new PaginatedResponseDto<>(0, 0, 0, 0, List.of(errorMessage));
	}
}