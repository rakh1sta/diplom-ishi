package uz.mimsoft.menu.service.product.model.request;

import java.util.UUID;

public record BranchProductRequest(UUID branchId, UUID productId) {}
