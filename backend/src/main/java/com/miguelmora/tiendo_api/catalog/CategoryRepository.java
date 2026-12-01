package com.miguelmora.tiendo_api.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    @Query("""
            select c from Category c
            left join fetch c.products
            where c.tenantId = :tenantId
              and c.disabledAt is null
            order by c.sortOrder asc
            """)
    List<Category> findMenuByTenant(UUID tenantId);
}
