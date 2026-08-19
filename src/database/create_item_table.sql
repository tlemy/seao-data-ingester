CREATE TABLE item (
    id BIGSERIAL PRIMARY KEY,
    tenderId INT,
    seaoId VARCHAR(32),
    seaoDescription VARCHAR(128),
    classId VARCHAR(16),
    classDesc VARCHAR,
    FOREIGN KEY (tenderId) REFERENCES tender(id)
)