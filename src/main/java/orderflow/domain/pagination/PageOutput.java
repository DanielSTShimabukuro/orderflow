package orderflow.domain.pagination;

import java.util.List;
import java.util.Objects;

public record PageOutput<T> (List<T> content, int page, int size, long totalElements) {
  public PageOutput {
    content = List.copyOf(Objects.requireNonNull(content, "Content must not be null"));

    if (page < 0 || size <= 0 || totalElements < 0) throw new IllegalArgumentException("Invalid values");

    if (page > 0 && page >= this.totalPages()) throw new IllegalArgumentException("Page exceeds available pages.");
  }

  public long totalPages() {
    long remainder = (totalElements % size == 0 ? 0 : 1);

    return totalElements / size + remainder;
  }

  public boolean first() {
    return page == 0;
  }

  public boolean last() {
    return this.totalPages() > 0 && page == this.totalPages() - 1;
  }

  public boolean hasNext() {
    return page < this.totalPages() - 1;
  }
}
