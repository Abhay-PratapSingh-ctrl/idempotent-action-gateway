CREATE TABLE accounts (
                          id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          owner       TEXT NOT NULL,
                          currency    TEXT NOT NULL,
                          created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE TABLE transfers(
                         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         from_account_id BIGINT NOT NULL REFERENCES accounts(id),
                         to_account_id BIGINT NOT NULL REFERENCES accounts(id),
                         amount BIGINT NOT NULL CHECK(amount>0),
                         created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                         CONSTRAINT no_self_Transfer check(from_account_id <> to_account_id)
);
CREATE TABLE ledger_entries (
                                id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                account_id  BIGINT NOT NULL REFERENCES accounts(id),
                                direction   TEXT NOT NULL CHECK (direction IN ('DEBIT', 'CREDIT')),
                                amount      BIGINT NOT NULL CHECK (amount > 0),
                                created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
                                transfer_id BIGINT NOT NULL REFERENCES transfers(id)
);
