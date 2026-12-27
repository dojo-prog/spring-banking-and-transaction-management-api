CREATE TABLE customer_addresses (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(), 

    address_line TEXT NOT NULL, 
    barangay VARCHAR(150) NOT NULL, 
    city VARCHAR(150) NOT NULL, 
    province VARCHAR(150) NOT NULL, 
    region VARCHAR(150) NOT NULL 
);