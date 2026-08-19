CREATE TABLE award (
    id BIGSERIAL PRIMARY KEY,
    releaseId INT,
    seaoId VARCHAR(32),
    seaoStatus VARCHAR(16),
    startDate DATE,
    amountCents INT,
    totalAmountCents INT,
    currency VARCHAR(3),
    FOREIGN KEY (releaseId) REFERENCES release(id)
)