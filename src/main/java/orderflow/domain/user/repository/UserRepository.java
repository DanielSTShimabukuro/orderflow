package orderflow.domain.user.repository;

import java.util.Optional;

import orderflow.domain.generic.repository.Repository;
import orderflow.domain.user.model.User;

public interface UserRepository extends Repository<User> {
  Optional<User> findByUsername(String username);

  boolean existsByEmail(String email);
}
