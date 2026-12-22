package orderflow.domain.pagination;

import java.util.List;

public record PageOutput<T> (List<T> content, int page, int size, long totalElements) {
  public long totalPages() {
    long remainder = (totalElements % size == 0 ? 0 : 1);

    return totalElements / size + remainder;
  }
}
