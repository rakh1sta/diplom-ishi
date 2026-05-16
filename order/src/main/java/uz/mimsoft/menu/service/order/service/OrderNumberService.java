package uz.mimsoft.menu.service.order.service;

import java.text.DecimalFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuples;
import uz.mimsoft.menu.service.order.repository.OrderRepository;

@Log4j2
@Service
@RequiredArgsConstructor
public class OrderNumberService {
  private final OrderRepository repository;
  private static final HashMap<UUID, Pair<AtomicInteger, Instant>> numbersConfig = new HashMap<>();

  public Mono<String> generateNumber(UUID merchantId) {
    return getLastOrder(merchantId)
        .flatMap(
            tuple -> {
              Pair<AtomicInteger, Instant> config =
                  numbersConfig.getOrDefault(merchantId, Pair.of(tuple.getT1(), tuple.getT2()));

              return Mono.just(config)
                  .flatMap(
                      pair -> {
                        AtomicInteger atomicInteger = tuple.getT1();
                        Integer nextId = atomicInteger.incrementAndGet();

                        Instant lastUsedInst = tuple.getT2();

                        Instant lastUsedDay =
                            lastUsedInst.plus(5, ChronoUnit.HOURS).truncatedTo(ChronoUnit.DAYS);
                        Instant now = Instant.now();
                        Instant startOfDay =
                            now.plus(5, ChronoUnit.HOURS).truncatedTo(ChronoUnit.DAYS);

                        if (startOfDay.isAfter(lastUsedDay)) {

                          atomicInteger.set(1);
                          numbersConfig.put(merchantId, Pair.of(atomicInteger, now));

                          return clear().thenReturn(formatNumber(1, now));
                        }
                        numbersConfig.put(merchantId, Pair.of(atomicInteger, now));
                        return clear().thenReturn(formatNumber(nextId, now));
                      });
            });
  }

  private String formatNumber(int id, Instant now) {
    var zoneDate = now.atZone(ZoneId.of("Asia/Tashkent"));
    return new DecimalFormat("00").format(zoneDate.getDayOfMonth())
        + new DecimalFormat("00").format(zoneDate.getMonthValue())
        + (zoneDate.getYear() - 2000)
        + "-"
        + new DecimalFormat("0000").format(id);
  }

  private Mono<Void> clear() {
    return Flux.fromIterable(new HashMap<>(numbersConfig).entrySet())
        .filter(entry -> entry.getValue().getSecond().isBefore(Instant.now().minusSeconds(86400)))
        .doOnNext(entry -> numbersConfig.remove(entry.getKey()))
        .then();
  }

  private Mono<Tuple2<AtomicInteger, Instant>> getLastOrder(UUID merchantId) {
    return repository
        .findLastOrder(merchantId)
        .map(
            order -> {
              AtomicInteger atomicInteger = new AtomicInteger();
              Instant inst = order.getCreatedDate();

              final int number =
                  order.getNumber() != null ? Integer.parseInt(order.getNumber().split("-")[1]) : 0;

              atomicInteger.set(order.getNumber() != null ? number : 0);
              return Tuples.of(atomicInteger, inst);
            })
        .switchIfEmpty(Mono.defer(() -> Mono.just(Tuples.of(new AtomicInteger(0), Instant.EPOCH))));
  }
}
