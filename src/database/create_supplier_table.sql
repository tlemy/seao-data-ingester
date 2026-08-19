CREATE TABLE supplier (
    id BIGSERIAL PRIMARY KEY,
    awardId INT,
    seaoName VARCHAR,
    seaoId VARCHAR(32),
    FOREIGN KEY (awardId) REFERENCES award(id)
)