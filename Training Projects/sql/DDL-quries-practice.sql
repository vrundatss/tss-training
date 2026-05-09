
--DDL queries


--serial for Auto increment
-- primary key for indexing and relationship and only one per table


-- create table accounts(
--     user_id serial primary key,
--     username varchar(50) unique not null,
--     password varchar(50) check(length(password)>=4) not null,
--     email varchar(255) unique not null,
--     created_at timestamp not null default(CURRENT_TIMESTAMP)
-- );

-- drop table accounts;

select CURRENT_TIMESTAMP;

-- showing Metadata

select *
from information_schema.columns
where table_name = 'accounts'
order by ordinal_position;





