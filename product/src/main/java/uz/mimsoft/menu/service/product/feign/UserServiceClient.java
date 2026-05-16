package uz.mimsoft.menu.service.product.feign;

import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.user.UserResponse;
import uz.mimsoft.menu.service.product.context.WebClientConfig;

@Service
@Log4j2
public class UserServiceClient {

  private final WebClient webClient;

  @Autowired
  public UserServiceClient(
      final WebClient.Builder webClientBuilder,
      @Value("${application.user-service.base-url}") final String baseUrl) {
    this.webClient =
        webClientBuilder.baseUrl(baseUrl).filter(WebClientConfig.errorHandler()).build();
  }

  public Mono<UserResponse> findUser(String authToken) {
    return this.webClient
        .get()
        .uri(uriBuilder -> uriBuilder.path("/api/users/v1/users/me").build())
        .header("Authorization", authToken)
        .retrieve()
        .bodyToMono(UserResponse.class);
  }
}
