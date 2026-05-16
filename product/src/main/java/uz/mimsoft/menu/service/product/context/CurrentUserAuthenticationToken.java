package uz.mimsoft.menu.service.product.context;

import java.io.Serializable;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import uz.mimsoft.menu.service.common.util.user.UserPrincipal;

public class CurrentUserAuthenticationToken extends AbstractAuthenticationToken
    implements Serializable {

  private final UserPrincipal userPrincipal;
  private final String token;

  @Override
  public Object getCredentials() {
    return this.token;
  }

  @Override
  public Object getPrincipal() {
    return this.userPrincipal;
  }

  public CurrentUserAuthenticationToken(UserPrincipal userPrincipal) {
    super(
        Stream.of(userPrincipal.user().role())
            .map(SimpleGrantedAuthority::new)
            .collect(Collectors.toSet()));
    this.userPrincipal = userPrincipal;
    this.token = userPrincipal.token();
    super.setAuthenticated(true);
  }
}
