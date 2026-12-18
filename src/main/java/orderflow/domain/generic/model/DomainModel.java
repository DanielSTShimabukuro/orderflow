package orderflow.domain.generic.model;

import java.util.Objects;
import java.util.UUID;

public abstract class DomainModel {
  private final UUID id;

  protected DomainModel(Builder<?, ?> builder) {
    requireNonNull(builder, "Builder");

    this.id = requireNonNull(builder.id, "ID");
  }

  protected DomainModel() {
    this.id = UUID.randomUUID();
  }

  public final UUID getId() {
    return this.id;
  }

  public static abstract class Builder<
    D extends DomainModel,
    B extends Builder<D, B>  
  > {
    private UUID id;

    public final B id(UUID id) {
      this.id = requireNonNull(id, "ID");

      return this.self();
    }

    public final D build() {
      requireNonNull(id, "ID");

      return this.domain();
    }

    protected abstract B self();

    protected abstract D domain();
  }

  protected static <T> T requireNonNull(T value, String field) {
    return Objects.requireNonNull(value, field + " must not be null");
  }

  protected static String requireNonBlank(String value, String field) {
    requireNonNull(value, field);

    if (value.isBlank()) throw new IllegalArgumentException(field + " must not be blank");

    return value.strip();
  }

  protected static String validateLength(String value, Integer min, Integer max, String field) {
    if (min == null && max == null) throw new IllegalArgumentException("Min and max must not be null");

    if (min != null && max != null && min > max) throw new IllegalArgumentException("Min must not be greater than max");

    value = requireNonBlank(value, field);

    int length = value.codePointCount(0, value.length());

    if (min != null) {
      if (min < 0) throw new IllegalArgumentException("Min must not be lower than 0"); 

      if (length < min) throw new IllegalArgumentException(field + " length must not be lower than " + min);
    }

    if (max != null) {
      if (max < 0) throw new IllegalArgumentException("Max must not be lower than 0");

      if (length > max) throw new IllegalArgumentException(field + " length must not be greater than " + max);
    }
    
    return  value;
  }
}
