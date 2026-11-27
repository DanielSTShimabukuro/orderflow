package orderflow.domain.user.model;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum UserPermission {
  ADMIN_CREATE("admin:create"),
  ADMIN_DELETE("admin:delete"),
  ADMIN_READ("admin:read"),
  ADMIN_UPDATE("admin:update");
  
  private static final Map<String, UserPermission> PERMISSIONS = Arrays.stream(values()).collect(Collectors.toUnmodifiableMap(UserPermission::getPermission, Function.identity()));
  
  private final String permission;

  private UserPermission(String permission) {
    this.permission = permission;
  }

  public String getPermission() {
    return this.permission;
  }

  public static UserPermission fromPermission(String permission) {
    UserPermission value = PERMISSIONS.get(Objects.requireNonNull(permission, "Permission must not be null"));

    if (value == null) throw new IllegalArgumentException("Invalid permission: " + permission);

    return value;
  }
}
