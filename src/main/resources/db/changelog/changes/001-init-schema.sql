-- liquibase formatted sql

-- changeset vladislav:001-init-schema

CREATE TABLE hotel (
    id BIGSERIAL NOT NULL,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(5000),
    brand VARCHAR(255) NOT NULL,
    house_number INT NOT NULL,
    street VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    country VARCHAR(255) NOT NULL,
    post_code VARCHAR(255) NOT NULL,
    phone VARCHAR(255),
    email VARCHAR(255),
    check_in VARCHAR(20),
    check_out VARCHAR(20),
    CONSTRAINT pk_hotel PRIMARY KEY (id)
);

CREATE TABLE hotel_amenity (
    hotel_id BIGINT NOT NULL,
    amenity VARCHAR(255) NOT NULL,
    CONSTRAINT pk_hotel_amenity PRIMARY KEY (hotel_id, amenity),
    CONSTRAINT fk_hotel_amenity_hotel FOREIGN KEY (hotel_id) 
        REFERENCES hotel(id) ON DELETE CASCADE
);
