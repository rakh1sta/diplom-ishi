package uz.mimsoft.menu.service.product.model.request;

import java.util.List;
import java.util.UUID;
import uz.mimsoft.menu.service.common.util.TextModel;

public record ProductRequest(
    UUID id,
    UUID merchantId,
    UUID merchantCategoryId,
    UUID categoryId,
    TextModel name,
    TextModel description,
    List<String> images,
    Double price,
    Integer calories,
    Integer proteins,
    Integer fats,
    Integer cars) {}
