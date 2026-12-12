CREATE TABLE stocks (
    id UNIQUEIDENTIFIER NOT NULL CONSTRAINT pk_stocks PRIMARY KEY,
    product_id UNIQUEIDENTIFIER NOT NULL,
    sku NVARCHAR(255) NOT NULL CONSTRAINT uq_stocks_sku UNIQUE,
    quantity INT NOT NULL,
    reserved_quantity INT NOT NULL,
    created_at DATETIMEOFFSET(7) NOT NULL,
    updated_at DATETIMEOFFSET(7) NOT NULL,
    CONSTRAINT ck_stocks_balance CHECK (reserved_quantity BETWEEN 0 AND quantity)
);

CREATE INDEX ix_stocks_product_id ON stocks (product_id);
