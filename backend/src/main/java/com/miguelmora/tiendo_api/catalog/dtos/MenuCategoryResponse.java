package com.miguelmora.tiendo_api.catalog.dtos;

import com.miguelmora.tiendo_api.catalog.Category;
import com.miguelmora.tiendo_api.catalog.Product;

import java.util.List;
import java.util.UUID;

public record MenuCategoryResponse(
        UUID id,
        String name,
        List<MenuProductResponse> products
) {
    public static MenuCategoryResponse from(Category category) {
        List<MenuProductResponse> products = category.getProducts().stream()
                .filter(Product::isActive)
                .map(MenuProductResponse::from)
                .toList();

        return new MenuCategoryResponse(category.getId(), category.getName(), products);
    }
}
