package pl.mkryvenia.notes;

import org.springframework.data.domain.Page;
import pl.mkryvenia.notes.dto.PageResponse;

import java.util.function.Function;

public class PageMapper {
    public static <E, D> PageResponse<D> map(Page<E> page, Function<E, D> mapFn) {
        return new PageResponse<>(
                page.getContent().stream().map(mapFn).toList(),
                page.getNumber(),
                page.getSize(),            // <-- вместо content.size()
                page.getTotalElements(),
                page.getTotalPages(),
                page.isLast()
        );
    }
}

