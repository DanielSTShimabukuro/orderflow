package orderflow.infrastructure.persistence.pagination.mapper;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import orderflow.domain.pagination.PageInput;

@Component
public final class PagePersistenceMapper {
  private PagePersistenceMapper() {

  }

  public static Pageable toPageable(PageInput pageInput) {
    Sort sort = Sort.by(Sort.Direction.valueOf(pageInput.pageDirection().name()), pageInput.sortBy());

    return PageRequest.of(pageInput.page(), pageInput.size(), sort);
  }
}
