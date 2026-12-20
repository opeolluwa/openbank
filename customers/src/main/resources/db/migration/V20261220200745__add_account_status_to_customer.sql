CREATE TYPE account_status AS ENUM (
    'ACTIVE',
    'UNVERIFIED',
    'BANNED'
);

ALTER TABLE customers
    ADD COLUMN account_status account_status
        NOT NULL DEFAULT 'UNVERIFIED';

CREATE INDEX idx_customers_account_status
    ON customers (account_status);
