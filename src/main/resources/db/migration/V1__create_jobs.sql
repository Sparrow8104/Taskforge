create table jobs (
    id bigint generated always as identity primary key,
    type varchar(255) not null,
    payload text not null,
    status varchar(20) not null default 'pending',
    attempts int not null default 0,
    run_at timestamp not null default now(),
    created_at timestamp not null default now()

);