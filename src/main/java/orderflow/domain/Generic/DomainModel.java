package orderflow.domain.Generic;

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

      return requireNonNull(this.domain(), "Domain");
    }

    protected abstract B self();

    protected abstract D domain();
  }

  protected static <T> T requireNonNull(T value, String field) {
    return Objects.requireNonNull(value, field + " must not be null.");
  }

  protected static String requireNonBlank(String value, String field) {
    requireNonNull(value, field);

    if (value.isBlank()) throw new IllegalArgumentException(field + " must not be blank.");

    return value.strip();
  }
}
