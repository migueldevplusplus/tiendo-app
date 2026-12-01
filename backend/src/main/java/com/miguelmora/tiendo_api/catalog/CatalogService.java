package com.miguelmora.tiendo_api.catalog;

import com.miguelmora.tiendo_api.catalog.dtos.MenuCategoryResponse;
import com.miguelmora.tiendo_api.catalog.dtos.MenuResponse;
import com.miguelmora.tiendo_api.common.error.ResourceNotFoundException;
import com.miguelmora.tiendo_api.tenant.Tenant;
import com.miguelmora.tiendo_api.tenant.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CatalogService {

    private final TenantRepository tenantRepository;
    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public MenuResponse getMenu(String slug) {
        Tenant tenant = tenantRepository.findBySlugAndDisabledAtIsNull(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Store not found"));

        List<MenuCategoryResponse> categories = categoryRepository.findMenuByTenant(tenant.getId())
                .stream()
                .map(MenuCategoryResponse::from)
                .toList();

        return new MenuResponse(tenant.getSlug(), tenant.getName(), categories);
    }
}
