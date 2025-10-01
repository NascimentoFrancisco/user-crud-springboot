
create table user_db(
    id uuid not null primary key,
	name varchar(150) not null,
	email varchar(180) not null unique,
	password varchar(300) not null,
	roles varchar[],
	created_at timestamp,
    updated_at timestamp
);

