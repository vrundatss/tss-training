
-- ANY operator

-- CREATE TABLE employees (
-- 	id SERIAL PRIMARY KEY,
-- 	first_name VARCHAR(255) NOT NULL,
-- 	last_name VARCHAR(255) NOT NULL,
-- 	salary DECIMAL(10, 2) NOT NULL
-- );

-- INSERT INTO employees (first_name, last_name, salary)
-- VALUES
-- ('Bob', 'Williams', 45000.00),
-- ('Charlie', 'Davis', 55000.00),
-- ('David', 'Jones', 50000.00),
-- ('Ema', 'Brown', 48000.00),
-- ('Frank', 'Miller', 52000.00),
-- ('Grace', 'Wilson', 49000.00),
-- ('Harry', 'Taylor', 53000.00),
-- ('Ivy', 'Moore', 47000.00),
-- ('Jack', 'Anderson', 56000.00),
-- ('Kate', 'Hill', 44000.00),
-- ('Liam', 'Clark', 59000.00),
-- ('Mia', 'Parker', 42000.00);


select * from employees;

-- select SUM(salary) from employees;


-- CREATE TABLE managers(
-- 	id serial primary key,
-- 	first_name varchar(255) NOT NULL,
-- 	last_name varchar(255) NOT NULL,
-- 	salary DECIMAL(10, 2) NOT NULL
-- );


-- INSERT INTO managers(first_name , last_name , salary)
-- values
-- ('John' , 'Doe' , 60000),
-- ('Jane' , 'Smith' , 55000),
-- ('Alice' , 'Johnson' , 58000);

select * from managers;


-- to find single value in inner query

-- find employee who have salary same as manager

select *
from employees
where salary = 
ANY(select salary from managers);

-- less than manager
select *
from employees
where salary <
ANY(select salary from managers);

-- greater than manager
select *
from employees
where salary > 
ANY(select salary from managers);



-- *** ALL operator

-- employees have salary > all the managers

select * 
from employees
where 
	salary > ALL (
	select salary from managers
	);

select * 
from employees
where 
	salary < ALL (
	select salary from managers
	);



-- *** EXISTS opreator
-- checks existance of rowa in subquery

-- return true if there exists
-- if retruns NULL is also treated like row (something)


-- find customer who had made payment and 
-- amount of that payment is > 11
select 
	first_name , last_name
from
customer c
where EXISTS(
	select 1 
	from 
		payment p
	where 
		p.customer_id = c.customer_id
		AND amount > 11
);






