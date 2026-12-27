CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),  

    customer_id UUID REFERENCES customers(id)
        ON DELETE SET NULL,

    username VARCHAR(150) NOT NULL, 
    email VARCHAR(255) NOT NULL, 
    password_hash VARCHAR(62) NOT NULL, 

    status VARCHAR(10) NOT NULL DEFAULT 'ACTIVE', 

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),


    CONSTRAINT uk_user_username 
        UNIQUE (username), 

    CONSTRAINT uk_user_email 
        UNIQUE (email),

    CONSTRAINT chk_user_status
        CHECK (status IN (
            'ACTIVE', 
            'LOCKED',
            'DISABLED'
        ))
);