package uz.mimsoft.menu.service.order.model.response;

import java.util.List;
import java.util.UUID;
import uz.mimsoft.menu.service.common.util.TextModel;

public record ProductItemResponse(
    UUID id,
    UUID orderId,
    UUID productId,
    TextModel name,
    TextModel description,
    Double price,
    Integer calories,
    Integer proteins,
    Integer fats,
    Integer cars,
    List<String> images,
    Long count) {}
