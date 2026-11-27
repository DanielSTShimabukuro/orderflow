package orderflow.domain.user.model;

import java.util.Set;

public enum UserRole {
  USER(Set.of()),
  ADMIN(Set.of(
    UserPermission.ADMIN_CREATE,
    UserPermission.ADMIN_DELETE,
    UserPermission.ADMIN_READ,
    UserPermission.ADMIN_UPDATE
  ));

  private final Set<UserPermission> userPermissions;

  private UserRole(Set<UserPermission> userPermissions) {
    this.userPermissions = Set.copyOf(userPermissions);
  }
}
