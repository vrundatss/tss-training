SELECT * FROM ACTOR;

SELECT first_name , last_name FROM ACTOR;


SELECT c.customer_id
FROM customer c
JOIN payment p
	ON c.customer_id = p.customer_id
LEFT JOIN rental r
	ON r.rental_id = p.rental_id
WHERE r.rental_id IS NULL;


--find out film which has not been rented

SELECT f.film_id, f.title
FROM rental r
RIGHT JOIN inventory i
    ON r.inventory_id = i.inventory_id
RIGHT JOIN film f
    ON i.film_id = f.film_id
WHERE r.rental_id IS NULL;



SELECT f.film_id, f.title
FROM rental r
RIGHT JOIN inventory i
    USING (inventory_id)
RIGHT JOIN film f
    USING (film_id)
WHERE r.rental_id IS NULL;



--find out total number of customers

select count(customer_id) 
from customer;


select avg(amount)
from payment;


select sum(amount)
from payment;

select min(amount)
from payment;

select max(amount)
from payment;


select customer_id ,sum(amount)
from payment 
group by customer_id;


select customer_id ,avg(amount)
from payment 
group by customer_id;


select customer_id , first_name ,avg(amount)
from payment
JOIN customer
using(customer_id)
group by customer_id;

--Show category name and total number of films in each category ordered by total descending.

 select category.name , COUNT(film_id) AS Total
 from category
 JOIN film_category
 USING(category_id)
 JOIN film
 using(film_id)
 JOIN inventory
 using(film_id)
 JOIN rental
 using(inventory_id)
 group by category_id , film_id
 order by Total desc;

--total films rented by title

select title ,count(film_id) AS total
from film
JOIN inventory
	using(film_id)
JOIN rental
 	using(inventory_id)
 group by title;


--total films rented

SELECT COUNT(DISTINCT f.film_id) AS total_rented_films
FROM film f
JOIN inventory i
USING (film_id)
JOIN rental r
USING (inventory_id);

--rented more than 10 times

select title ,count(film_id) AS Total
from film
JOIN inventory
	using(film_id)
JOIN rental
 	using(inventory_id)
 group by title
 	having count(film_id) < 10;


--Display city name and number of customers in each city.

select city.city , COUNT(city) AS Total
from customer
JOIN address
using (address_id)
JOIN city
using (city_id)
group by city_id;


--Show staff name and total payment amount handled by each staff member.

select first_name ,SUM(amount)
from staff
JOIN payment
using(staff_id)
group by staff_id;


--Display customer names who made more than 30 rentals.

select first_name , count(rental_id)
from customer
JOIN rental
using(customer_id)
group by first_name , last_name
having count(rental_id) > 30;

--Show categories having more than 60 films.

select c.name , count(film_id)
from category c
JOIN film_category
using  (category_id)
group by c.name
having count(film_id) > 60;

--Display films with average rental rate per rating  greater than 2.

select rating , avg(rental_rate)
from film
join inventory
using (film_id)
join rental
using(inventory_id)
group by rating 
having avg(rental_rate) > 2;


--Show customers whose total payment is between 100 and 200.

select c.customer_id , first_name || ' ' || last_name AS name  ,SUM(amount)
from customer c
JOIN payment
using(customer_id)
group by customer_id
having SUM(amount) BETWEEN 100 AND 200;


--one cateogry how many times it been rented

select category.name ,count(category_id) AS Total
from category
JOIN film_category
	using(category_id)
join film
	using(film_id)
JOIN inventory
	using(film_id)
JOIN rental
 	using(inventory_id)
 group by category_id
 order by total desc;


 --one cateogry how many times it been not rented

SELECT c.name AS category_name,
       COUNT(DISTINCT f.film_id) AS not_rented_count
FROM category c
JOIN film_category fc USING (category_id)
JOIN film f USING (film_id)
LEFT JOIN inventory i USING (film_id)
LEFT JOIN rental r USING (inventory_id)
WHERE r.rental_id IS NULL
GROUP BY c.name
ORDER BY not_rented_count DESC;






