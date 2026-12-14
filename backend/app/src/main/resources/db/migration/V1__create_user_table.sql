CREATE TYPE "Role" AS ENUM ('player', 'master', 'admin');

CREATE TABLE "User" (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(150) UNIQUE NOT NULL,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(300) NOT NULL,
    description TEXT,
    role "Role" NOT NULL DEFAULT 'player',
    avatar TEXT
);