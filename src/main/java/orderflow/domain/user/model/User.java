package orderflow.domain.user.model;

import orderflow.domain.Generic.DomainModel;

public class User extends DomainModel {
  private String email;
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
}
