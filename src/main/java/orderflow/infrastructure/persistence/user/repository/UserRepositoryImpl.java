package orderflow.infrastructure.persistence.user.repository;

import lombok.RequiredArgsConstructor;
import orderflow.domain.user.model.User;
import orderflow.domain.user.repository.UserRepository;
import orderflow.infrastructure.persistence.generic.repository.RepositoryImpl;
import orderflow.infrastructure.persistence.user.entity.UserJpaEntity;
import orderflow.infrastructure.persistence.user.mapper.UserPersistenceMapper;

@RequiredArgsConstructor
public class UserRepositoryImpl extends RepositoryImpl<User, UserJpaEntity, UserPersistenceMapper, UserJpaRepository> implements UserRepository {
  public UserRepositoryImpl(UserPersistenceMapper persistenceMapper, UserJpaRepository jpaRepository) {
    super(persistenceMapper, jpaRepository);
  }
}
