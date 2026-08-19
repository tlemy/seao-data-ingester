CREATE TABLE tender (
    id BIGSERIAL PRIMARY KEY,
    releaseId INT,
    seaoId VARCHAR(32),
    title VARCHAR(256),
    seaoStatus VARCHAR(16),
    procurementMethod VARCHAR(16),
    procurementCategory VARCHAR(16),
    startDate DATE,
    numberTenderers INT,
    FOREIGN KEY (releaseId) REFERENCES release(id)
)