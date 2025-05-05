package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaginateDataDto<T> {
    private int page;
    private int pageSize;
    private long totalElements;
    private long totalPages;
    private List<T> list;

    public PaginateDataDto(Page<T> page) {
        this.page = page.getNumber();
        this.pageSize = page.getSize();
        this.totalElements = page.getTotalElements();
        this.totalPages = page.getTotalPages();
        this.list = page.getContent();
    }

    public PaginateDataDto(Page<?> page, List<T> list) {
        this.page = page.getNumber();
        this.pageSize = page.getSize();
        this.totalElements = page.getTotalElements();
        this.totalPages = page.getTotalPages();
        this.list = list;
    }

    public static PaginateDataDto<String> errorResponse(String errorMessage) {
        return new PaginateDataDto<>(0, 0, 0, 0, List.of(errorMessage));
    }
}