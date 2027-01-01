CREATE TABLE character (
    id BIGINT GENERATE ALWAYS AS IDENTITY PRIMARY KEY,
    user_id BIGINT REFERENCES user_app(id) NOT NULL,
    name VARCHAR(150) NOT NULL,
    race VARCHAR(50) NOT NULL,
    class VARCHAR(150) NOT NULL,
    level INT NOT NULL DEFAULT 1,
    experience INT NOT NULL DEFAULT 0,

    CHECK (level >= 1),
    CHECK (experience >= 0)
);
CREATE TABLE character_attributes (
    id BIGINT GENERATE ALWAYS AS IDENTITY PRIMARY KEY,
    character_id BIGINT REFERENCES character(id) NOT NULL,
    attributes JSONB NOT NULL
);