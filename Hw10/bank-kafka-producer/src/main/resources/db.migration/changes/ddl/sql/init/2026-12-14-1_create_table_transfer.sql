CREATE TABLE IF NOT EXISTS transfer
(
    transfer_id                UUID                                       PRIMARY KEY,
    from_account_id            BIGINT                                     NOT NULL,
    to_account_id              BIGINT                                     NOT NULL,
    amount                     NUMERIC(8, 2)                              NOT NULL,
    status                     VARCHAR(40)                                NOT NULL
);