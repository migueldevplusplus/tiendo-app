package com.miguelmora.tiendo_api.catalog.dtos;

import com.miguelmora.tiendo_api.catalog.ProductVariant;

import java.math.BigDecimal;
import java.util.UUID;

public record MenuVariantResponse(
        UUID id,
        String name,
        BigDecimal price
) {
    public static MenuVariantResponse from(ProductVariant variant) {
        return new MenuVariantResponse(variant.getId(), variant.getName(), variant.getPrice());
    }
}
