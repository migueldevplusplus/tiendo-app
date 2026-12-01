package com.miguelmora.tiendo_api.catalog.dtos;

import java.util.List;

public record MenuResponse(
        String slug,
        String name,
        List<MenuCategoryResponse> categories
) {
}
