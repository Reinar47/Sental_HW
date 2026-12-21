CREATE TABLE IF NOT EXISTS account
(
    id                       bigint                                     PRIMARY KEY,
    balance                   NUMERIC(8, 2)                              NOT NULL
);