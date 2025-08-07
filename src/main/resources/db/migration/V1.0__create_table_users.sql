create table if not exists users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name varchar(100) not null,
    email varchar(100) not null,
    phone varchar(16) not null,
    password varchar(128) not null,
    created_at timestamp not null default now(),
    last_updated_at timestamp not null default now(),
    constraint user_email_unique unique (name, email)
)