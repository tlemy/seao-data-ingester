CREATE TABLE address (
    id BIGSERIAL PRIMARY KEY,
    partyId INT,
    street VARCHAR(128),
    city VARCHAR(64),
    region VARCHAR(2),
    postalCode VARCHAR(16),
    country VARCHAR(3),
    FOREIGN KEY (partyId) REFERENCES party(id)
)