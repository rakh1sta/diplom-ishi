package uz.mimsoft.menu.service.order.model.request;

import java.util.List;
import java.util.UUID;
import uz.mimsoft.menu.service.common.util.TextModel;

public record ProductItemRequest(
    UUID id,
    TextModel name,
    TextModel description,
    List<String> images,
    Double price,
    Integer calories,
    Integer proteins,
    Integer fats,
    Integer cars,
    Integer count) {}
