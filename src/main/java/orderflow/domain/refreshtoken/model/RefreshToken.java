package orderflow.domain.refreshtoken.model;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

import orderflow.domain.generic.model.DomainModel;
import orderflow.domain.user.model.User;

public class RefreshToken extends DomainModel {
  private static final Duration DEFAULT_EXPIRATION = Duration.ofDays(7);

  private final String token;
  private final Instant expiresAt;
  private final User user;

  public RefreshToken(Builder builder) {
    super(builder);
    
    this.token = validateLength(builder.token, 42, 44, "Token");
    this.expiresAt = requireNonNull(builder.expiresAt, "Expires at");
    this.user = requireNonNull(builder.user, "User");
  }

  public RefreshToken(String token, Clock clock, User user) {
    super();
    this.token = validateLength(token, 42, 44, "Token");
    this.expiresAt = clock.instant().plus(DEFAULT_EXPIRATION);
    this.user = requireNonNull(user, "User");
  }

  public String getToken() {
    return this.token;
  }

  public Instant getExpiresAt() {
    return this.expiresAt;
  }

  public User getUser() {
    return this.getUser();
  }

  public static class Builder extends DomainModel.Builder<RefreshToken, Builder> {
    private String token;
    private Instant expiresAt;
    private User user;

    public Builder token(String token) {
      this.token = validateLength(token, 42, 44, "Token");

      return this.self();
    }

    public Builder expiresAt(Instant expiresAt) {
      this.expiresAt = requireNonNull(expiresAt, "Expires at");

      return this.self();
    }

    public Builder user(User user) {
      this.user = requireNonNull(user, "User");

      return this.self();
    }

    protected Builder self() {
      return this;
    }

    protected RefreshToken domain() {
      validateLength(this.token, 42, 44, "Token");
      requireNonNull(this.expiresAt, "Expires at");
      requireNonNull(this.user, "User");

      return new RefreshToken(this.self());
    }
  }
}
