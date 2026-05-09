
-- indexing
-- for optimized searching
-- it uses B-Tree (Binary search)


-- clustered index 
	-- it uses primary key in sorted in asce order



create table IDXDemo1
(
	-- id serial primary key,
	name varchar
);

-- Non-clustered index are 

insert into IDXDemo1(name)
	values ('Postgres') , ('SQL');

select * from IDXDemo1;


CREATE INDEX idx1
ON IDXDemo1(name);

drop table IDXDemo1;




CREATE TABLE Friends (
    id SERIAL PRIMARY KEY,
    name VARCHAR(20),
    city VARCHAR(30)
);

INSERT INTO Friends (name, city) VALUES
('Matt', 'San Francisco'),
('Dave', 'Oakland'),
('Andrew', 'Blacksburg'),
('Todd', 'Chicago'),
('Blake', 'Atlanta'),
('Evan', 'Detroit'),
('Nick', 'New York City'),
('Zack', 'Seattle');



CREATE INDEX idx_friends_name
ON Friends(name);

SELECT *
FROM Friends
WHERE name = 'Matt';



-- Partial index 
	-- covers only part of talbe, not entire table
	-- subset of rows
	-- smaller index -> less time


alter table friends add column graduated boolean;

update friends set graduated = 'true' where id =1; 
update friends set graduated = 'true' where id =2; 
update friends set graduated = 'false' where id =3; 
update friends set graduated = 'true' where id =4; 
update friends set graduated = 'false' where id =5; 
update friends set graduated = 'true' where id =6; 
update friends set graduated = 'false' where id =7; 
update friends set graduated = 'false' where id =8; 


create index partial_idx_graduated
on friends(name) where graduated = 'false';


-- drop index partial_idx_graduated;


explain analyze
select * from friends where id = 8;



-- Expression Index	
	-- e.g. lower case for email...

-- unique indexes
	-- e.g. username , email for unique values


-- By default uses -> B-tree
	--> used for high range

-- Hash index (uses hash function)
	--> used when equality e.g. where


-- GIN (Generalized Inverted Index)

CREATE TABLE articles(
id SERIAL,
title TEXT,
tags TEXT[]
);

INSERT INTO articles(title, tags) VALUES
('PostgreSQL Guide', ARRAY['postgres','database']),
('Java Basics', ARRAY['java','programming']),
('SQL Optimization', ARRAY['sql','postgres']);


CREATE INDEX idx_tags
ON articles
USING GIN(tags);

-- drop index idx_tags;

explain analyze
SELECT *
FROM articles
WHERE tags @> ARRAY['postgres'];


create table Employees_ser (id serial primary key,
name varchar (20), city varchar(20))


insert into Employees_ser (name, city)
Select 'Name' || generate_series(1, 1000000),
'City' || generate_series(1,1000000);








