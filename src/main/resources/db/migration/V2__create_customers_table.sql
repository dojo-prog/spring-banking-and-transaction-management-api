CREATE TABLE customers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    customer_number VARCHAR(150) NOT NULL, 
    
    first_name VARCHAR(150) NOT NULL, 
    last_name VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL, 
    phone_number VARCHAR(11) NOT NULL,

    date_of_birth DATE NOT NULL, 

    address_id UUID NOT NULL 
        REFERENCES customer_addresses(id)
        ON DELETE RESTRICT, 

    status VARCHAR(25) NOT NULL DEFAULT 'PENDING_VERIFICATION',

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),


    CONSTRAINT uk_customer_number 
        UNIQUE (customer_number),

    CONSTRAINT uk_customer_email 
        UNIQUE (email),

    CONSTRAINT uk_customer_phone_number 
        UNIQUE (phone_number),

    CONSTRAINT chk_customer_status
        CHECK (status IN (
            'PENDING_VERIFICATION',
            'ACTIVE',
            'SUSPENDED',
            'CLOSED'
        ))
);
