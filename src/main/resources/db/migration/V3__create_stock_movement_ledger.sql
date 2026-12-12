CREATE TABLE stock_movement_ledger (
    id UNIQUEIDENTIFIER NOT NULL CONSTRAINT pk_stock_movement_ledger PRIMARY KEY,
    product_id UNIQUEIDENTIFIER NOT NULL,
    reservation_id UNIQUEIDENTIFIER NULL,
    quantity INT NOT NULL,
    movement_type VARCHAR(32) NOT NULL,
    movement_date DATETIMEOFFSET(7) NOT NULL,
    CONSTRAINT fk_ledger_reservation FOREIGN KEY (reservation_id) REFERENCES reservations (id),
    CONSTRAINT ck_ledger_quantity CHECK (quantity > 0));

CREATE INDEX ix_reservations_order ON stock_movement_ledger (reservation_id);