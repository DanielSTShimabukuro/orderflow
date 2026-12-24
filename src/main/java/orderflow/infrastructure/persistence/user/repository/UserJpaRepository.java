package orderflow.infrastructure.persistence.user.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import orderflow.infrastructure.persistence.user.entity.UserJpaEntity;

public interface UserJpaRepository extends JpaRepository<UserJpaEntity, UUID> {
  boolean existsByEmail(String email);
}
