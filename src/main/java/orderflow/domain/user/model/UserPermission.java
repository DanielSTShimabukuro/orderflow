package orderflow.domain.user.model;

public enum UserPermission {
  ADMIN_CREATE("admin:create"),
  ADMIN_DELETE("admin:delete"),
  ADMIN_READ("admin:read"),
  ADMIN_UPDATE("admin:update");

  private final String permission;

  private UserPermission(String permission) {
    this.permission = permission;
  }

  public String getPermission() {
    return this.permission;
  }
}
