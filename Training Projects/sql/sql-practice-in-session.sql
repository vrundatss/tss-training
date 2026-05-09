SELECT * FROM ACTOR;

SELECT first_name , last_name FROM ACTOR;

SELECT first_name || ' '|| last_name full_name FROM ACTOR;

select now();

SELECT first_name || ' '|| last_name full_name FROM ACTOR order by first_name , last_name;

SELECT first_name || ' '|| last_name full_name FROM ACTOR order by first_name desc, last_name;

select * from rental;

select distinct customer_id from rental;

select * from rental where customer_id = 184;

select * from rental where rental_date BETWEEN '2005 05 01' AND '2005 06 01';

select * from rental where rental_date BETWEEN '2005 05 01' AND '2005 06 01' order by customer_id;

select * from rental where customer_id IN (184 , 185 , 190 , 195) order by customer_id;

select * from rental where customer_id NOT IN (184 , 185 , 190 , 195) order by customer_id;


select * from customer where first_name = 'Jamie';

select * from customer where first_name = 'Jamie' AND last_name = 'Rice';

select * from customer where first_name = 'Adam' OR last_name = 'Rodriguez';

--wild card like
select * from customer where first_name like 'An%';

select * from customer where first_name like '%an';


select * from customer where first_name like 'A__';

select * from customer where first_name like 'A%' and LENGTH(first_name) BETWEEN 3 AND 7;


select * from customer where create_date between '2006 01 01' AND '2006 06 30' AND address_id > 128;

--10:
select * from customer where store_id = 1 or store_id = 2 AND email is NOT NULL;


--11:
select * from customer where first_name LIKE 'M%' AND LENGTH(first_name) between 4 AND 6 AND active =1;



--12:
select * from customer
where email is NULL AND store_id = 1 AND active =1;

select * from customer
where email is NOT NULL AND store_id NOT IN(1 , 2, 3) AND active = 1;


select 1=1 as Result;

select true AND false AS result;

select false AND false AS result;

select false AND null AS result;

select true AND null AS result;

select null AND null AS result;



select true or null AS result;

select true OR false AS result;

select false OR false AS result;

select false OR null AS result;

select null OR null AS result;

select * from customer order by create_date desc LIMIT 1;

select * from customer order by create_date desc LIMIT 1 OFFSET 2;

select * from customer order by create_date desc , first_name desc LIMIT 1 OFFSET 2;


--1
select * from film order by film_id;

--2
select * from film order by film_id LIMIT 4 OFFSET 3;


--3
select * from film
order by rental_rate desc LIMIT 10; 

select * from film
order by rental_rate desc
FETCH FIRST 10 ROWS ONLY; 

select * from film
order by rental_rate desc
OFFSET 10
FETCH NEXT 10 ROWS ONLY; 


--Joins

--select customer name of all customers who have rented some movie

select * from customer;

SELECT c.first_name
FROM customer c
INNER JOIN rental r
ON c.customer_id = r.customer_id;

SELECT c.first_name , c.last_name , r.rental_id
FROM customer c
LEFT JOIN rental r
ON c.customer_id = r.customer_id
where r.rental_id IS NULL;


select f.film_id , f.title , l.name from 
film f JOIN language l 
ON f.language_id = l.language_id
where rental_rate between 0.99 AND 2.99; 



select  * from 
customer c JOIN rental r 
ON c.customer_id = r.customer_id
where rental_date between '2005-05-01' AND '2005-05-31'
order by r.rental_date; 









