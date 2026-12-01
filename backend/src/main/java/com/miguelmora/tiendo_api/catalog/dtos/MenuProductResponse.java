package com.miguelmora.tiendo_api.catalog.dtos;

import com.miguelmora.tiendo_api.catalog.Product;
import com.miguelmora.tiendo_api.catalog.ProductVariant;

import java.util.List;
import java.util.UUID;

public record MenuProductResponse(
        UUID id,
        String name,
        String description,
        String imageUrl,
        List<MenuVariantResponse> variants
) {
    public static MenuProductResponse from(Product product) {
        List<MenuVariantResponse> variants = product.getVariants().stream()
                .filter(ProductVariant::isActive)
                .map(MenuVariantResponse::from)
                .toList();

        return new MenuProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getImageUrl(),
                variants
        );
    }
}
