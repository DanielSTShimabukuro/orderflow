package orderflow.infrastructure.persistence.refreshToken.mapper;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import orderflow.domain.refreshtoken.model.RefreshToken;
import orderflow.infrastructure.persistence.generic.mapper.PersistenceMapper;
import orderflow.infrastructure.persistence.refreshToken.entity.RefreshTokenJpaEntity;
import orderflow.infrastructure.persistence.user.entity.UserJpaEntity;
import orderflow.infrastructure.persistence.user.mapper.UserPersistenceMapper;

@RequiredArgsConstructor
@Component
public final class RefreshTokenPersistenceMapper implements PersistenceMapper<RefreshToken, RefreshTokenJpaEntity> {
  private final UserPersistenceMapper userPersistenceMapper;

  @Override
  public RefreshTokenJpaEntity toEntity(RefreshToken refreshToken) {
    UserJpaEntity userJpaEntity = this.userPersistenceMapper.toEntity(refreshToken.getUser());

    return RefreshTokenJpaEntity
      .builder()
      .id(refreshToken.getId())
      .token(refreshToken.getToken())
      .expiresAt(refreshToken.getExpiresAt())
      .user(userJpaEntity)
      .build();
  }
}
