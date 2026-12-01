package com.miguelmora.tiendo_api.catalog;

import com.miguelmora.tiendo_api.catalog.dtos.MenuResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/public/tenants")
@RestController
@RequiredArgsConstructor
public class PublicCatalogController {

    private final CatalogService catalogService;

    @GetMapping("/{slug}/menu")
    public ResponseEntity<MenuResponse> getMenu(@PathVariable String slug) {
        return ResponseEntity.ok(catalogService.getMenu(slug));
    }
}
