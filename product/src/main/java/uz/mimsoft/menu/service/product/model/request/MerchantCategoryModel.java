package uz.mimsoft.menu.service.product.model.request;

import java.util.UUID;
import uz.mimsoft.menu.service.common.util.TextModel;

public record MerchantCategoryModel(
    UUID id,
    UUID merchantId,
    TextModel name) {}
