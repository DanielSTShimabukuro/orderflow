package orderflow.domain.Generic;

import java.util.Objects;

public abstract class DomainModel {
  protected static <T> T requireNonNull(T value, String field) {
    return Objects.requireNonNull(value, field + " must not be null.");
  }

  protected static String requireNonBlank(String value, String field) {
    requireNonNull(value, field);

    if (value.isBlank()) throw new IllegalArgumentException(field + "must not be blank.");

    return value.strip();
  }
}
