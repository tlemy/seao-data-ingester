CREATE TABLE contract (
    id BIGSERIAL PRIMARY KEY,
    releaseId INT,
    awardId VARCHAR(16),
    seaoId VARCHAR(32),
    endDate DATE,
    amountCents int,
    currency VARCHAR(3),
    FOREIGN KEY (releaseId) REFERENCES release(id)
)