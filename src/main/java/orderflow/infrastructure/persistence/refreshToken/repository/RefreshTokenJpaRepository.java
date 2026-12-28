package orderflow.infrastructure.persistence.refreshToken.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import orderflow.infrastructure.persistence.refreshToken.entity.RefreshTokenJpaEntity;

public interface RefreshTokenJpaRepository extends JpaRepository<UUID, RefreshTokenJpaEntity> {
  Optional<RefreshTokenJpaEntity> findRefreshTokenByToken(String token);
}
