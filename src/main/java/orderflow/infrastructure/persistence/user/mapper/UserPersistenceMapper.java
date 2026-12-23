package orderflow.infrastructure.persistence.user.mapper;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import orderflow.domain.user.model.User;
import orderflow.infrastructure.persistence.generic.mapper.PersistenceMapper;
import orderflow.infrastructure.persistence.user.entity.UserJpaEntity;

@RequiredArgsConstructor
@Component
public final class UserPersistenceMapper implements PersistenceMapper<User, UserJpaEntity> {
  @Override
  public UserJpaEntity toEntity(User user) {
    return UserJpaEntity
      .builder()
      .id(user.getId())
      .email(user.getEmail())
      .username(user.getUsername())
      .password(user.getPassword())
      .userRole(user.getUserRole())
      .build();
  }
}
