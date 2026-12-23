CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    email VARCHAR(255) NOT NULL, 
    password VARCHAR(72) NOT NULL, 

    first_name VARCHAR(150) NOT NULL,  
    last_name VARCHAR(150) NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),  
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT uk_user_email
        UNIQUE(email)  
);