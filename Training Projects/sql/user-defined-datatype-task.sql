
--DOMAIN

-- Create a domain positive_number
-- Data type: INTEGER
-- Value must be greater than 0

create domain positive_number  AS int check (value > 0);

create domain valid_email AS VARCHAR(100) check (value like '%@%');

create domain email_address AS VARCHAR(100)
check (value ~ '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$');


create table student_data(
	student_id serial primary key,
	student_name varchar(30) NOT NULL,
	age positive_number,
	email valid_email
);


insert into student_data(student_name , age , email) values ('vrunda' , 20 ,'vrunda@gmail.com');

insert into student_data(student_name , age , email) values ('tulsi' , 18 ,'tulsi@gmail.com');

insert into student_data(student_name , age , email) values ('vrunda' , -1 ,'vrunda@gmail.com');

insert into student_data(student_name , age , email) values ('vrunda' , 20 ,'vrundagmail.com');


alter domain positive_number drop constraint positive_number_check;

alter domain positive_number add constraint positive_number_with_zero  check (value >= 0);


insert into student_data(student_name , age , email) values ('abc' , 0 ,'abc@gmail.com');


--ENUM
-- Create an ENUM type payment_status
-- Values:
-- 'Pending'
-- 'Completed'
-- 'Failed'

CREATE TYPE payment_status AS ENUM ('Pending', 'Completed' , 'Failed');

create table payment(
	payment_id SERIAL PRIMARY KEY,
	amount NUMERIC(8,2),
	status payment_status
);


INSERT INTO payment (amount, status)
VALUES 
(1200.50, 'Completed'),
(850.00, 'Pending'),
(430.75, 'Failed');

SELECT * FROM payment;

INSERT INTO payment (amount, status)
VALUES (999.99, 'Processing');


alter type payment_status add value 'Processing';

INSERT INTO payment (amount, status)
VALUES (999.99, 'Processing');

SELECT * FROM payment;

-- COMPOSITE

CREATE TYPE simple_address AS (city varchar(50),  state varchar(50) );
 

create table customers(
customer_id SERIAL PRIMARY KEY,
customer_name VARCHAR(100),
address simple_address
);


INSERT INTO customers (customer_name, address)
VALUES
('Vrunda Chavda', ('Rajkot', 'Gujarat')),
('Tulsi Chavda', ('Rajkot' , 'Gujarat'));

SELECT 
  customer_name,
  (address).city AS city
FROM customers;

--doubt
update customers set address = ((address).city , 'Maharashtra')
where customer_name = 'Vrunda Chavda' ;   


select * from customers;





