CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE IF NOT EXISTS books(
                       book_id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                       title VARCHAR(250) NOT NULL,
                       publication TIMESTAMPTZ,
                       language VARCHAR(50),
                       edition VARCHAR(255),
                       quantity INTEGER,
                       publisher_id UUID NOT NULL,

                       CONSTRAINT fk_book_publisher
                       FOREIGN KEY (publisher_id)
                       REFERENCES publishers(publisher_id)
                       ON DELETE CASCADE
);