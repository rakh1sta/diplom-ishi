package uz.mimsoft.menu.service.product.model.response;

import java.util.UUID;
import uz.mimsoft.menu.service.common.util.TextModel;

public record CategoryResponse(
    UUID id,
    TextModel name,
    UUID countryId) {}
