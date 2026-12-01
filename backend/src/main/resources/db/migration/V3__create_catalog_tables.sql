CREATE TABLE categories (
    id              UUID                        PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id       UUID                        NOT NULL REFERENCES tenants (id),
    name            VARCHAR(100)                NOT NULL,
    sort_order      INT                         NOT NULL DEFAULT 0,
    created_at      TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    disabled_at     TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_categories_tenant_id ON categories (tenant_id);

CREATE TABLE products (
    id              UUID                        PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id       UUID                        NOT NULL REFERENCES tenants (id),
    category_id     UUID                        NOT NULL REFERENCES categories (id) ON DELETE RESTRICT,
    name            VARCHAR(150)                NOT NULL,
    description     TEXT,
    image_url       VARCHAR(255),
    created_at      TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    disabled_at     TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_products_tenant_id ON products (tenant_id);
CREATE INDEX idx_products_category_id ON products (category_id);

CREATE TABLE product_variants (
    id              UUID                        PRIMARY KEY DEFAULT gen_random_uuid(),
    product_id      UUID                        NOT NULL REFERENCES products (id) ON DELETE CASCADE,
    name            VARCHAR(100)                NOT NULL,
    price           NUMERIC(10, 2)              NOT NULL CHECK (price >= 0),
    sort_order      INT                         NOT NULL DEFAULT 0,
    created_at      TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    disabled_at     TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_product_variants_product_id ON product_variants (product_id);

CREATE TABLE modifier_groups (
    id              UUID                        PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id       UUID                        NOT NULL REFERENCES tenants (id),
    name            VARCHAR(100)                NOT NULL,
    min_selections  INT                         NOT NULL DEFAULT 0 CHECK (min_selections >= 0),
    max_selections  INT                         DEFAULT 1 CHECK (max_selections IS NULL OR max_selections >= 1),
    created_at      TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    disabled_at     TIMESTAMP WITH TIME ZONE,
    CONSTRAINT chk_modifier_selections CHECK (max_selections IS NULL OR max_selections >= min_selections)
);

CREATE INDEX idx_modifier_groups_tenant_id ON modifier_groups (tenant_id);

CREATE TABLE modifiers (
    id                  UUID                        PRIMARY KEY DEFAULT gen_random_uuid(),
    modifier_group_id   UUID                        NOT NULL REFERENCES modifier_groups (id) ON DELETE CASCADE,
    name                VARCHAR(100)                NOT NULL,
    price_delta         NUMERIC(10, 2)              NOT NULL DEFAULT 0.00,
    created_at          TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP WITH TIME ZONE    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    disabled_at         TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_modifiers_group_id ON modifiers (modifier_group_id);

CREATE TABLE product_modifier_groups (
    product_id          UUID    NOT NULL REFERENCES products (id) ON DELETE CASCADE,
    modifier_group_id   UUID    NOT NULL REFERENCES modifier_groups (id) ON DELETE CASCADE,
    PRIMARY KEY (product_id, modifier_group_id)
);

CREATE INDEX idx_product_modifier_groups_group_id ON product_modifier_groups (modifier_group_id);
