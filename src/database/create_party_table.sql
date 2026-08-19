CREATE TABLE party (
    id BIGSERIAL PRIMARY KEY,
    releaseId INT,
    seaoName,
    seaoId VARCHAR(32),
    isBuyer boolean,
    detail VARCHAR(32),
    FOREIGN KEY (releaseId) REFERENCES release(id)
)