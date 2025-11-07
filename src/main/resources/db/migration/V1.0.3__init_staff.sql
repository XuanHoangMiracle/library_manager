CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE IF NOT EXISTS staffs(
                      staff_id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                      full_name VARCHAR(150) NOT NULL,
                      email VARCHAR(255),
                      role VARCHAR(20)
);