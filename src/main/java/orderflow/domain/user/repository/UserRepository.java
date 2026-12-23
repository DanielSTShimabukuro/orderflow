package orderflow.domain.user.repository;

import orderflow.domain.generic.repository.Repository;
import orderflow.domain.user.model.User;

public interface UserRepository extends Repository<User> {
  boolean existsByEmail(String email);
}
