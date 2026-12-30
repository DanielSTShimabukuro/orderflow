package orderflow.infrastructure.persistence.refreshToken.repository;

import orderflow.domain.refreshtoken.model.RefreshToken;
import orderflow.domain.refreshtoken.repository.RefreshTokenRepository;
import orderflow.infrastructure.persistence.generic.repository.RepositoryImpl;
import orderflow.infrastructure.persistence.refreshToken.entity.RefreshTokenJpaEntity;
import orderflow.infrastructure.persistence.refreshToken.mapper.RefreshTokenPersistenceMapper;

public class RefreshTokenRepositoryImpl extends RepositoryImpl<
  RefreshToken, 
  RefreshTokenJpaEntity, 
  RefreshTokenPersistenceMapper, 
  RefreshTokenJpaRepository
> implements RefreshTokenRepository {
  public RefreshTokenRepositoryImpl(RefreshTokenPersistenceMapper mapper, RefreshTokenJpaRepository jpaRepository) {
    super(mapper, jpaRepository);
  }

  
}
