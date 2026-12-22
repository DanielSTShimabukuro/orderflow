package orderflow.domain.pagination;

import java.util.Objects;

public record PageInput(int page, int size, PageDirection pageDirection, String sortBy) {
  private static final int MAX_PAGE_SIZE = 100;

  public static <T> void requireNonNull(T value, String field) {
    Objects.requireNonNull(value, field + " must not be null");
  }
}
