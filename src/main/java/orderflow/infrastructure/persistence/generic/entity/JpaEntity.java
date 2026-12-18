package orderflow.infrastructure.persistence.generic.entity;

import java.util.UUID;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(of = "id")
@MappedSuperclass
public abstract class JpaEntity {
  @Id
  private UUID id;

  @Version
  private long version;

  protected JpaEntity(UUID id) {
    this.id = id;
  }
}
