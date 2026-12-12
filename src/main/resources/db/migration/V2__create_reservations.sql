CREATE TABLE reservations (
    id UNIQUEIDENTIFIER NOT NULL CONSTRAINT pk_reservations PRIMARY KEY,
    order_id UNIQUEIDENTIFIER NOT NULL,
    product_id UNIQUEIDENTIFIER NOT NULL,
    client_id NVARCHAR(255) NOT NULL,
    reserved_quantity INT NOT NULL,
    status VARCHAR(32) NOT NULL,
    reservation_date DATETIMEOFFSET(7) NOT NULL,
    expiration_date DATETIMEOFFSET(7) NOT NULL,
    CONSTRAINT ck_reservations_quantity CHECK (reserved_quantity > 0));

CREATE INDEX ix_reservations_order ON reservations (order_id);
