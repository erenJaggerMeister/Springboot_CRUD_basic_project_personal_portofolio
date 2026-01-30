CREATE SCHEMA IF NOT EXISTS shop_personal_portofolio;

CREATE TABLE IF NOT EXISTS shop_personal_portofolio.shop (
    shop_id SERIAL PRIMARY KEY,
    shop_name VARCHAR(255),
    category VARCHAR(255),
    established_since DATE,
    founder VARCHAR(255),
    created_date TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_date TIMESTAMP WITHOUT TIME ZONE,
    updated_by VARCHAR(255),
    is_deleted BOOLEAN
);