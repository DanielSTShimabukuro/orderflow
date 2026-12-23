package orderflow.infrastructure.persistence.user.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import orderflow.domain.user.model.UserRole;
import orderflow.infrastructure.persistence.generic.entity.JpaEntity;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserJpaEntity extends JpaEntity {
  @Column(nullable = false, length = 254, unique = true)
  private String email;

  @Column(nullable = false, length = 50)
  private String username;

  @Column(nullable = false, length = 255)
  private String password;

  @Column(nullable = false)
  @Enumerated(EnumType.STRING)
  private UserRole userRole;

  @Builder
  public UserJpaEntity(
    UUID id, 
    String email, 
    String username,
    String password, 
    UserRole userRole
  ) {
    super(id);
    this.email = email;
    this.username = username;
    this.password = password;
    this.userRole = userRole;
  }
}
