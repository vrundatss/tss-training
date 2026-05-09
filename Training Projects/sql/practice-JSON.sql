
--DDL queries

-- create table accounts(
--     user_id serial primary key,
--     username varchar(50) unique not null,
--     password varchar(50) check(length(password)>=4) not null,
--     email varchar(255) unique not null,
--     created_at timestamp not null default(CURRENT_TIMESTAMP),
-- 	
-- );

-- drop table accounts;


-- create temporary table Temp(
-- 	id serial primary key,
-- 	name varchar(30) not null,
-- 	empId varchar(20) unique,
-- 	age int check(age > 18),
-- 	salary numeric(10 ,2) default(10000)
-- );


-- INSERT INTO temp (name, empid, age, salary) VALUES
-- ('John Smith', 'E001', 25, 12000),
-- ('Alice Brown', 'E002', 30, 15000),
-- ('Robert King', 'E003', 28, 11000),
-- ('Maria Garcia', 'E004', 35, 18000),
-- ('David Lee', 'E005', 40, 20000),
-- ('Sophia Clark', 'E006', 22, 10000),
-- ('James Hall', 'E007', 27, 13000),
-- ('Olivia Allen', 'E008', 29, 14000),
-- ('Michael Young', 'E009', 33, 17000),
-- ('Emma Hernandez', 'E010', 26, 12500),
-- ('William Wright', 'E011', 31, 16000),
-- ('Ava Lopez', 'E012', 24, 10000),
-- ('Benjamin Hill', 'E013', 45, 22000),
-- ('Charlotte Scott', 'E014', 38, 19000),
-- ('Daniel Green', 'E015', 23, 10500),
-- ('Amelia Adams', 'E016', 34, 17500),
-- ('Matthew Baker', 'E017', 29, 14500),
-- ('Harper Nelson', 'E018', 21, 10000),
-- ('Joseph Carter', 'E019', 36, 18500),
-- ('Evelyn Mitchell', 'E020', 32, 15500);

select * from Temp;

CREATE SEQUENCE emp_id_seq
    START WITH 100
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 999
    CACHE 1
    NO CYCLE;


-- Create table EmpDetail(
--  EmpId serial primary key,
--  EmpNo int DEFAULT nextval('emp_id_seq'), 
--  EmpName varchar(30) 
--  );

ALTER SEQUENCE emp_id_seq ;


CREATE TABLE EmpDetailSeq (
    EmpId TEXT PRIMARY KEY DEFAULT 'TSS' || nextval('emp_id_seq'),
    EmpNo INT,
    EmpName VARCHAR(30)
);

ALTER SEQUENCE emp_id_seq RESTART;

select  nextval('emp_id_seq');

INSERT INTO EmpDetailSeq 
values (1 , 'vrunda');

CREATE TABLE Employee2 (
    EmpId SERIAL PRIMARY KEY,
    FirstName VARCHAR(50),
    LastName VARCHAR(50),
    FullName VARCHAR(100)
        GENERATED ALWAYS AS (FirstName || ' ' || LastName) STORED
);


alter table EmpDetailSeq add column salary int,
add column tax numeric(10,2) generated always AS (salary * 0.1) stored;


INSERT INTO EmpDetailSeq (EmpName, Salary) VALUES
('Raj Gupta', 10000);
INSERT INTO EmpDetailSeq (EmpNo , EmpName, Salary) VALUES
(1 ,'Vrunda Chavda', 20000);

select * from EmpDetailSeq;


CREATE temp TABLE products (
    product_id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    name TEXT,
    price NUMERIC(10,2)
);


INSERT INTO products (name, price) VALUES
('item1', 200.50),
('item2', 100.50);

select * from products;


create table shirts(
	id serial primary key,
	name varchar not null,
	properties JSONB
);

INSERT INTO shirts (name, properties)
VALUES
('Ink Fusion', '{"color": "white", "size": ["S", "M", "L"]}'),
('ThreadVerse', '{"color": "black", "size": ["S", "M", "XL"]}');

select 
	name ,
	properties ->>'color' color,
	properties ->> 'size' size
from shirts;

select 
	name ,
	properties ->>'color' color,
	properties ->> 'size' size
from shirts
where properties ->>'color' = 'white';

select 
	name ,
	properties ->>'color' color,
	properties ->> 'size' size
from shirts
where properties -> 'size' ? 'L';


select 
	name ,
	properties ->>'color' color,
	properties ->> 'size' size
from shirts
where properties ->'size' ? 'XL';


