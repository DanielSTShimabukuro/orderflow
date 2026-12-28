package orderflow.domain.refreshtoken.repository;

import java.util.Optional;

import orderflow.domain.generic.repository.Repository;
import orderflow.domain.refreshtoken.model.RefreshToken;

public interface RefreshTokenRepository extends Repository<RefreshToken> {
  Optional<RefreshToken> findByToken(String token);
}
