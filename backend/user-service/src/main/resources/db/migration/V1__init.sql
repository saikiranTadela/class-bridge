CREATE TABLE users (
                       id            UUID         PRIMARY KEY,
                       email         VARCHAR(255) NOT NULL UNIQUE,
                       password_hash VARCHAR(100) NOT NULL,
                       full_name     VARCHAR(120) NOT NULL,
                       role          VARCHAR(10)  NOT NULL CHECK (role IN ('STUDENT', 'TUTOR')),
                       created_at    TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE tutor_profile (
                               user_id  UUID PRIMARY KEY REFERENCES users (id),
                               bio      TEXT,
                               subjects TEXT[] NOT NULL DEFAULT '{}'
);