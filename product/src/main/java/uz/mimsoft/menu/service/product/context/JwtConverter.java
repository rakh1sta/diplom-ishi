package uz.mimsoft.menu.service.product.context;

import java.util.function.Function;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.exception.UnauthorizedException;
import uz.mimsoft.menu.service.common.util.user.UserPrincipal;
import uz.mimsoft.menu.service.common.util.user.UserResponse;

public class JwtConverter implements Function<ServerWebExchange, Mono<Authentication>> {

  private final WebClient webClient;

  public JwtConverter(final WebClient webClient) {
    this.webClient = webClient;
  }

  @Override
  public Mono<Authentication> apply(ServerWebExchange exchange) {
    return Mono.justOrEmpty(exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION))
        .filter(authHeader -> authHeader.startsWith("Bearer "))
        .flatMap(this::convert);
  }

  private Mono<Authentication> convert(String authToken) {
    return webClient
        .get()
        .uri("/api/users/v1/users/me")
        .header("Authorization", authToken)
        .retrieve()
        .bodyToMono(UserResponse.class)
        .switchIfEmpty(Mono.error(new UnauthorizedException("User not found or unauthorized")))
        .onErrorMap(
            Exception.class, e -> new UnauthorizedException("Failed to authenticate user", e))
        .map(
            user ->
                new CurrentUserAuthenticationToken(
                    new UserPrincipal(user, user.device().id(), authToken, null)));
  }
}
