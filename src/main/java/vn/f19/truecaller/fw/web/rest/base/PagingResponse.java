package vn.f19.truecaller.fw.web.rest.base;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import vn.f19.truecaller.app.domain.dto.BankResDto;
import vn.f19.truecaller.app.domain.entity.Bank;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagingResponse<T> {
    private List<T> content;
    private long total;
    private int page;
    private int size;
    private int totalPages;

    public <E> PagingResponse(Page<E> page, List<T> resDto) {
        this.page = page.getNumber();
        this.size = page.getSize();
        this.totalPages = page.getTotalPages();
        this.total = page.getTotalElements();
        this.content = resDto;
    }
}