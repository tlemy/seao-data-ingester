CREATE TABLE role (
    id BIGSERIAL PRIMARY KEY,
    partyId INT,
    tagName VARCHAR(32) NOT NULL,
    FOREIGN KEY (partyId) REFERENCES party(id)
)