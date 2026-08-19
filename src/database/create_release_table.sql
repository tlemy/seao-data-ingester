CREATE TABLE release (
    id BIGSERIAL PRIMARY KEY,
    ocid VARCHAR(64) NOT NULL, -- Open contracting id: identifiant unique au monde
    seaoId VARCHAR(32),
    datePublication DATE
)