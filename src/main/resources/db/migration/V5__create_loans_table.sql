CREATE TABLE loans
(
    id BIGSERIAL PRIMARY KEY,

    loan_number VARCHAR(50) NOT NULL UNIQUE,

    user_id BIGINT NOT NULL,

    loan_amount NUMERIC(15,2) NOT NULL,

    interest_rate NUMERIC(5,2) NOT NULL,

    tenure_months INTEGER NOT NULL,

    purpose VARCHAR(500),

    loan_type VARCHAR(30) NOT NULL,

    status VARCHAR(30) NOT NULL,

    application_date TIMESTAMP,

    approval_date TIMESTAMP,

    disbursement_date TIMESTAMP,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_loans_user
        FOREIGN KEY (user_id)
            REFERENCES users(id)
);