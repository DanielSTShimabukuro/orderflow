package orderflow.domain.Generic;

import java.util.Objects;

public abstract class DomainModel {
  protected static <T> T requireNonNull(T value, String field) {
    return Objects.requireNonNull(value, field + " must not be null.");
  }
}
