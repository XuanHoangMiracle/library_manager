CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE IF NOT EXISTS users(
                      id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                      name VARCHAR(150) NOT NULL,
                      address VARCHAR(255),
                      phone VARCHAR(20) UNIQUE
);