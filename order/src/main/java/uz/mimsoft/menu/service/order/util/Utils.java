package uz.mimsoft.menu.service.order.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Map;
import uz.mimsoft.menu.service.common.util.TextModel;
import uz.mimsoft.menu.service.common.util.order.*;

public class Utils {

  public static String toSnakeCase(String input) {
    if (input == null || input.isEmpty()) {
      return input;
    }
    String result =
        input.replaceAll("([a-z])([A-Z])", "$1_$2").replaceAll("([A-Z])([A-Z][a-z])", "$1_$2");

    return result.toLowerCase();
  }

  public static Instant currentTimeWithCompanyTimeZone(String companyTimezone) {
    Instant now = Instant.now();
    ZoneId zoneId = ZoneId.of(companyTimezone);
    ZonedDateTime zonedDateTime = now.atZone(zoneId);
    return zonedDateTime.toInstant();
  }

  public static String generateMessage(OrderResponse order, Language language) {
    Map<Language, String> statusMap =
        Map.of(
            Language.RU, "Статус: ",
            Language.UZ, "Holat: ",
            Language.EN, "Status: ");

    Map<Language, String> prepTypeMap =
        Map.of(
            Language.RU, "Тип приготовления: ",
            Language.UZ, "Tayyorlanish turi: ",
            Language.EN, "Preparation type: ");

    Map<Language, String> orderNumber =
        Map.of(
            Language.RU, "Номер заказа: ",
            Language.UZ, "Buyurtma raqami: ",
            Language.EN, "Order number: ");

    Map<Language, String> dinersCount =
        Map.of(
            Language.RU, "Ovqatlanuvchilar soni: ",
            Language.UZ, "Количество обедающих: ",
            Language.EN, "Number of diners: ");

    StringBuilder text = new StringBuilder();

    text.append(orderNumber.getOrDefault(language, "Order number: "))
        .append(order.number())
        .append('\n')
        .append(statusMap.getOrDefault(language, "Status: "))
        .append("%s")
        .append('\n')
        .append(dinersCount.getOrDefault(language, "Number of diners: "))
        .append(order.dinersCount())
        .append('\n')
        .append(order.user().firstName())
        .append(": ")
        .append(order.userPhone())
        .append("\n\n");

    order
        .products()
        .forEach(
            product ->
                text.append(getByLanguage(language, product.name()))
                    .append(" X ")
                    .append(product.count())
                    .append("\n\n"));

    if (OrderStatus.CANCELLED != order.orderStatus()) {
      text.append(prepTypeMap.getOrDefault(language, "Preparation type: %s"))
          .append(order.orderPreparationType().getByLanguage(language))
          .append('\n');
    }
    return text.toString();
  }

  public static String getByLanguage(Language language, TextModel textModel) {
    return switch (language) {
      case RU -> textModel.ru();
      case UZ -> textModel.uz();
      default -> textModel.en();
    };
  }
}
