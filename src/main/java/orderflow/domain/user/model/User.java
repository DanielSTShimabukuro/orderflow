package orderflow.domain.user.model;

import orderflow.domain.Generic.DomainModel;

public class User extends DomainModel {
  private final String email;

  private String username;
  private String password;

  private final UserRole userRole;
  
  public User(String email, String username, String password) {
    super();
    this.email = email;
    this.username = username;
    this.password = password;
    this.userRole = UserRole.USER;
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
    this.username = username;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public static class Builder extends DomainModel.Builder<User, Builder> {
    private String email;
    private String username;
    private String password;
    private UserRole userRole;

    public Builder email(String email) {
      this.email = requireNonBlank(email, "Email");

      return this.self();
    }

    public Builder username(String username) {
      this.username = requireNonBlank(username, "Username");

      return this.self();
    }

    protected Builder self() {
      return this;
    }
  }
}
