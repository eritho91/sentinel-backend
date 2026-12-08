INSERT INTO organization (name, type, created_at)
VALUES ('Norrvik Fastigheter AB', 'CUSTOMER', CURRENT_TIMESTAMP);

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
VALUES (
           'Anna',
           'Andersson',
           'anna@norrvik.example',
        '$2a$10$iNy1v0yTZBdEC6bYSTOCLeN2NQNuTZk35EyR0n.YpBrneA/DZ9qZW',
           (SELECT id FROM organization WHERE name = 'Norrvik Fastigheter AB'),
           'CUSTOMER',
           TRUE,
           CURRENT_TIMESTAMP
       );