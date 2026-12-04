package orderflow.domain.Generic;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public abstract class DomainModel {
  private final UUID id;
  private final Instant createdAt;

  protected DomainModel(Builder<?, ?> builder) {
    requireNonNull(builder, "Builder");

    this.id = requireNonNull(builder.id, "ID");
    this.createdAt = requireNonNull(builder.createdAt, "Created at");
  }

  protected DomainModel(Instant createdAt) {
    this.id = UUID.randomUUID();
    this.createdAt = requireNonNull(createdAt, "Created at");
  }

  public final UUID getId() {
    return this.id;
  }

  public final Instant getCreatedAt() {
    return this.createdAt;
  }

  public static abstract class Builder<
    D extends DomainModel,
    B extends Builder<D, B>  
  > {
    private UUID id;
    private Instant createdAt;

    public final B id(UUID id) {
      this.id = requireNonNull(id, "ID");

      return this.self();
    }

    public final B createdAt(Instant createdAt) {
      this.createdAt = requireNonNull(createdAt, "Created at");

      return this.self();
    }

    public final D build() {
      requireNonNull(id, "ID");
      requireNonNull(createdAt, "Created at");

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
