-- *** Home Assignment - 1 ***

--1. Display customer first name, last name and city. (Tables: customer, address, city)

select c.first_name , c.last_name , city.city
from customer c JOIN address a
ON c.address_id = a.address_id 
JOIN city
ON a.city_id = city.city_id;


--2. Show film title and category name ordered by category. (Tables: film, film_category, category)

select  
	f.title, c.name
from film f
JOIN film_category fc
	ON f.film_id = fc.film_id 
JOIN category c
	ON c.category_id = fc.category_id;


--3. Display customer name and payment amount where amount between 5 and 10 ordered by amount descending.

select 
	c.first_name , c.last_name, 
	p.amount
from customer c
JOIN payment p
	using (customer_id)
where p.amount 
	BETWEEN 5 AND 10
	ORDER BY p.amount desc;

-- another condition in ON
-- select * from A LEFT JOIN B ON (A.id = B.id AND B. id IS NULL)


--4. Show films where rating IN ('PG','R') with category name ordered by rating.
select  
	f.film_id , f.title, c.name
from film f
JOIN film_category fc
	ON f.film_id = fc.film_id 
JOIN category c
	ON c.category_id = fc.category_id
where rating IN('PG' , 'R')
order by f.rating;

--another way to do join

select  
	f.film_id , f.title, c.name
from film f
JOIN film_category fc
	USING (film_id)
JOIN category c
	USING(category_id)
where rating IN('PG' , 'R')
order by f.rating;

--5. Display customer name and total number of rentals (use GROUP BY).

select
	c.first_name , c.last_name , COUNT(c.customer_id)
from customer c
JOIN rental r
	USING (customer_id)
	group by c.customer_id;


--6. Show category name and total number of films in each category ordered by total descending.

select  
	 c.name , COUNT(c.category_id)
from film f
JOIN film_category fc
	USING (film_id)
JOIN category c
	USING c.category_id = fc.category_id
	group by c.category_id;

--7. Show distinct customer_ids from payment where amount IN (5,7,9).

SELECT 
	DISTINCT customer_id
FROM payment
	WHERE amount IN (5, 7, 9);  --4.99


--8. Display distinct film lengths where rating IN ('PG','G').

select 
	DISTINCT length
from film
where
	rating IN('PG' , 'G');


--9. Show distinct districts where city_id IN (1,2,3,4)

select 
	DISTINCT district , city_id 
from address
where 
	city_id IN(1, 2, 3, 4);


--10. ('PG','R') ordered by rating.

-- select  
-- 	f.film_id , f.title, c.name , rating
-- from film f
-- JOIN film_category fc
-- 	ON f.film_id = fc.film_id 
-- JOIN category c
-- 	ON c.category_id = fc.category_id
-- where rating IN('PG' , 'R')
-- order by f.rating;


--10. Show distinct payment amounts where amount between 2 and 8 AND staff_id IN (1,2) ordered descending.

select 
	DISTINCT amount 
from payment
where 
	amount BETWEEN 2 AND 8
	AND staff_id IN (1, 2)
order by amount desc;


--11. Display distinct film lengths where length between 80 and 120 AND rating IN ('PG-13','R') ordered by length.

select
	DISTINCT length 
from film 
where 
	length BETWEEN 80 AND 120
	AND rating IN ('PG-13','R')
order by length;


--12. Show distinct customer_ids where customer_id between 50 and 150 AND store_id IN (1,2).

select 
	DISTINCT customer_id , store_id
from customer
where 
	customer_id BETWEEN 50 AND 150
	AND store_id IN (1,2);

--13. Display distinct districts where city_id between 1 and 100 ordered alphabetically.

select 
	DISTINCT district , city_id 
from address
where
	city_id BETWEEN 1 AND 100
order by district;


--14. Display films where length between 60 and 80 OR rating = 'PG' ordered by length.

select *
from film
where
	length BETWEEN 60 AND 80
	OR rating = 'PG'
order by length;


--15. Show payments where amount between 2 and 4 OR customer_id = 10 ordered by amount descending.

select *
from payment
where
	amount BETWEEN 2 AND 4 
	OR customer_id = 10
order by amount desc;


--16. Display rentals between two dates OR staff_id = 1 ordered by rental_date.

select * 
from rental
where rental_date BETWEEN '2005-05-20' AND '2005-05-25'
	OR staff_id = 1
order by rental_date;


--17. Show films where replacement_cost between 15 and 20 OR rental_rate = 0.99.

select *
from film
where replacement_cost BETWEEN 15 AND 20
	OR rental_rate = 0.99;


--18. Display actors whose last_name between 'A' and 'F' OR first_name IN ('JOHN','MIKE').

-- select *
-- from actor 
-- where last_name LIKE 'A%f'
-- 	OR first_name IN ('JOHN','MIKE');

select *
from actor 
where last_name BETWEEN 'A' AND 'F'
	OR first_name IN ('JOHN','MIKE');