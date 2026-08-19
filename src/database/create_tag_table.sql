CREATE TABLE tags (
    id BIGSERIAL PRIMARY KEY,
    releaseId INT,
    tagName VARCHAR(32) NOT NULL,
    FOREIGN KEY (releaseId) REFERENCES release(id)
)