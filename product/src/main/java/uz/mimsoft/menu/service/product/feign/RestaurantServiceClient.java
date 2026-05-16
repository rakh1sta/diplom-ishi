package uz.mimsoft.menu.service.product.feign;

import java.util.List;
import java.util.UUID;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import uz.mimsoft.menu.service.common.util.restaurant.BranchResponse;
import uz.mimsoft.menu.service.common.util.restaurant.CountryCategoryResponse;
import uz.mimsoft.menu.service.product.context.WebClientConfig;

@Service
@Log4j2
public class RestaurantServiceClient {

  private final WebClient webClient;

  @Autowired
  public RestaurantServiceClient(
      final WebClient.Builder webClientBuilder,
      @Value("${application.restaurant-service.base-url}") final String baseUrl) {
    this.webClient =
        webClientBuilder.baseUrl(baseUrl).filter(WebClientConfig.errorHandler()).build();
  }

  public Flux<BranchResponse> findAllBranchInList(List<UUID> uuids) {
    log.info(uuids);
    return this.webClient
        .post()
        .uri(uriBuilder -> uriBuilder.path("/api/restaurant/v1/local/branch/in-list").build())
        .bodyValue(uuids)
        .retrieve()
        .bodyToFlux(BranchResponse.class);
  }

  public Flux<CountryCategoryResponse> findAllCountryInList(List<UUID> uuids) {
    log.info(uuids);
    return this.webClient
        .post()
        .uri(uriBuilder -> uriBuilder.path("/api/restaurant/v1/local/country/in-list").build())
        .bodyValue(uuids)
        .retrieve()
        .bodyToFlux(CountryCategoryResponse.class);
  }
}
