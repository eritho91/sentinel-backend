INSERT INTO organization (name, type, created_at)
VALUES ('Norrvik Fastigheter AB', 'CUSTOMER', CURRENT_TIMESTAMP);

INSERT INTO users (
    first_name,
    last_name,
    email,
    organization_id,
    role,
    active,
    created_at
)
VALUES (
           'Anna',
           'Andersson',
           'anna@norrvik.example',
           (SELECT id FROM organization WHERE name = 'Norrvik Fastigheter AB'),
           'CUSTOMER',
           TRUE,
           CURRENT_TIMESTAMP
       );