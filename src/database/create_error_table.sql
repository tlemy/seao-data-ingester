CREATE TABLE error (
	id BIGSERIAL PRIMARY KEY,
	resourceId int,
	errorMessage VARCHAR,
	FOREIGN KEY (resourceId) REFERENCES resource(id)
)