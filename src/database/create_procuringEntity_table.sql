CREATE TABLE procuringEntity (
    id BIGSERIAL PRIMARY KEY,
    tenderId INT,
    seaoName VARCHAR,
    seaoPartyId VARCHAR(16),
    FOREIGN KEY (tenderId) REFERENCES tender(id)
)