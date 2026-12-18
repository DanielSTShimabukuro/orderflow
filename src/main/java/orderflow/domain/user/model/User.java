package orderflow.domain.user.model;

import orderflow.domain.generic.model.DomainModel;

public class User extends DomainModel {
  private final String email;

  private String username;
  private String password;

  private final UserRole userRole;
  
  public User(String email, String username, String password) {
    super();
    this.email = validateLength(email, null, 254, "Email");
    this.username = validateLength(username, 3, 50, "Username");
    this.password = validateLength(password, null, 255, "Password");
    this.userRole = UserRole.USER;
  }

  public User(Builder builder) {
    super(builder);
    this.email = validateLength(builder.email, null, 254, "Email");
    this.username = validateLength(builder.username, 3, 50, "Username");
    this.password = validateLength(builder.password, null, 255, "Password");
    this.userRole = requireNonNull(builder.userRole, "User role");
  }

  public String getEmail() {
    return this.email;
  }

  public String getUsername() {
    return this.username;
  }

  public String getPassword() {
    return this.password;
  }

  public UserRole getUserRole() {
    return this.userRole;
  }

  public void setUsername(String username) {
    this.username = validateLength(username, 3, 50, "Username");
  }

  public void setPassword(String password) {
    this.password = validateLength(password, null, 255, "Password");
  }

  public static class Builder extends DomainModel.Builder<User, Builder> {
    private String email;
    private String username;
    private String password;
    private UserRole userRole;

    public Builder email(String email) {
      this.email = validateLength(email, null, 254, "Email");

      return this.self();
    }

    public Builder username(String username) {
      this.username = validateLength(username, 3, 50, "Username");

      return this.self();
    }

    public Builder password(String password) {
      this.password = validateLength(password, null, 255, "Password");

      return this.self();
    }

    public Builder userRole(UserRole userRole) {
      this.userRole = requireNonNull(userRole, "User role");

      return this.self();
    }

    protected Builder self() {
      return this;
    }

    protected User domain() {
      validateLength(this.email, null, 254, "Email");
      validateLength(this.username, 3, 50, "Username");
      validateLength(this.password, null, 255, "Password");
      requireNonNull(this.userRole, "User role");

      return new User(this.self());
    }
  }
}
