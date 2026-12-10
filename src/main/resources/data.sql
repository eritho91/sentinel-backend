INSERT INTO organization (name, type, created_at)
SELECT
    'Norrvik Fastigheter AB',
    'CUSTOMER',
    CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1
    FROM organization
    WHERE name = 'Norrvik Fastigheter AB'
);

INSERT INTO users (
    first_name,
    last_name,
    email,
    password_hash,
    organization_id,
    role,
    active,
    created_at
)
SELECT
    'Anna',
    'Andersson',
    'anna@norrvik.example',
    '$2a$10$0rjROvjSH5JmRr7CGJAA3O3mrSul1xPyFJ34AqNoSQ/e0Z6zHxQ4i',
    (
        SELECT id
        FROM organization
        WHERE name = 'Norrvik Fastigheter AB'
        ORDER BY id
        LIMIT 1
    ),
    'CUSTOMER',
    TRUE,
    CURRENT_TIMESTAMP
WHERE NOT EXISTS (
    SELECT 1
    FROM users
    WHERE email = 'anna@norrvik.example'
);
