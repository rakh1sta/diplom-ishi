package uz.mimsoft.menu.service.order.feign;

import java.util.List;
import java.util.UUID;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import uz.mimsoft.menu.service.common.util.restaurant.BranchResponse;
import uz.mimsoft.menu.service.common.util.restaurant.MerchantResponse;
import uz.mimsoft.menu.service.order.context.WebClientConfig;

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

  //  orders by user
  public Flux<BranchResponse> findAllBranchInList(List<UUID> uuids) {
    log.info("request Restaurant client with branch in-list {}", uuids);
    return this.webClient
        .post()
        .uri(uriBuilder -> uriBuilder.path("/api/restaurant/v1/local/branch/in-list").build())
        .bodyValue(uuids)
        .retrieve()
        .bodyToFlux(BranchResponse.class);
  }

  // orders by user
  public Flux<MerchantResponse> findAllMerchantInList(List<UUID> uuids) {
    log.info("request Restaurant client with merchant in-list {}", uuids);
    return this.webClient
        .post()
        .uri(uriBuilder -> uriBuilder.path("/api/restaurant/v1/local/merchant/in-list").build())
        .bodyValue(uuids)
        .retrieve()
        .bodyToFlux(MerchantResponse.class);
  }

  //  order by user
  public Mono<BranchResponse> findBranchById(UUID id) {
    log.info("request Restaurant client with branch id {}", id);
    return this.webClient
        .get()
        .uri(uriBuilder -> uriBuilder.path("/api/restaurant/v1/local/branch/{id}").build(id))
        .retrieve()
        .bodyToMono(BranchResponse.class);
  }

  // order by user
  public Mono<MerchantResponse> findMerchantById(UUID id) {
    log.info("request Restaurant client with merchant id {}", id);
    return this.webClient
        .get()
        .uri(uriBuilder -> uriBuilder.path("/api/restaurant/v1/local/merchant/{id}").build(id))
        .retrieve()
        .bodyToMono(MerchantResponse.class);
  }
}
