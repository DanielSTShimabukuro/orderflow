package orderflow.domain.user.model;

public enum UserPermission {
  ADMIN_CREATE("ADMIN_CREATE"),
  ADMIN_DELETE("ADMIN_DELETE"),
  ADMIN_READ("ADMIN_READ"),
  ADMIN_UPDATE("ADMIN_UPDATE");

  private final String name;

  private UserPermission(String name) {
    this.name = name;
  }
}
