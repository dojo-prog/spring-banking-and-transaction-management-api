CREATE TABLE user_role (
    user_id UUID NOT NULL 
        REFERENCES users(id)
        ON DELETE RESTRICT, 

    role_id UUID NOT NULL 
        REFERENCES roles(id)
        ON DELETE RESTRICT,

    PRIMARY KEY (user_id, role_id)
);