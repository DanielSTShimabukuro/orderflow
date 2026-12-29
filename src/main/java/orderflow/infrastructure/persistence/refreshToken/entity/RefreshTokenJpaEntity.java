package orderflow.infrastructure.persistence.refreshToken.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import orderflow.infrastructure.persistence.generic.entity.JpaEntity;
import orderflow.infrastructure.persistence.user.entity.UserJpaEntity;

@Entity
@Table(name = "refreshTokens")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RefreshTokenJpaEntity extends JpaEntity {
  @Column(nullable = false, length = 43, updatable = false)
  private String token;

  @Column(nullable = false, updatable = false)
  private Instant expiresAt;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(nullable = false, updatable = false, name = "user_id")
  private UserJpaEntity user;

  @Builder
  public RefreshTokenJpaEntity(UUID id, String token, Instant expiresAt, UserJpaEntity user) {
    super(id);
    this.token = token;
    this.expiresAt = expiresAt;
    this.user = user;
  }
}
