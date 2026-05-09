-- *** Home Assignment - 2 ***

-- 1. Show film ratings with average film length greater than 115 minutes.

select rating, avg(length) as Avg_Length
from film
group by rating
having avg(length) > 115;


--2. Display months (from payment_date) with total revenue greater than 5000.

select TO_CHAR(payment_date, 'Month') AS month_name , sum(amount) AS revenue
from payment
group by month_name
having sum(amount) > 5000
order by sum(amount) desc;


--3. Show top 5 customers by total payment.

select first_name , sum(amount) AS payment
from customer
join payment using (customer_id)
group by customer_id
order by payment desc
limit 5;

--4. Show customers who rented films in more than 15 different categories.

select customer_id , first_name, count(distinct category_id)
from customer
join rental using (customer_id)
join inventory using (inventory_id)
join film using (film_id)
join film_category using (film_id)
group by customer_id
having count(distinct category_id) > 15;



--5. Show customers who never made any payment.

select *
from customer
left join payment using(customer_id)
where payment is NULL;


--6. Display films that were never rented.

select *
from film
left join inventory using(film_id)
left join rental using(inventory_id)
where rental_id is NULL;



--7. Display films with total rental count greater than 10 ordered by rental count.

select film_id ,title ,count(rental_id) AS rental_count
from film
left join inventory using(film_id)
left join rental using(inventory_id)
group by film_id 
having count(rental_id) > 10
order by rental_count;


--8. Display category with highest total revenue.

select category_id , name, sum(amount) AS revenue
from payment
join rental using (rental_id)
join inventory using (inventory_id)
join film using (film_id)
join film_category using(film_id)
join category using(category_id)
group by category_id
order by sum(amount) desc
limit 1;


--9. Show top 3 most rented films.

select film_id , title , count(rental_id) AS rental_count
from rental
join inventory using (inventory_id)
join film using (film_id)
group by film_id
order by rental_count desc
limit 3;


--10. Display customers who rented films only from category 'Action'

SELECT  c.customer_id,
    	c.first_name,
    	c.last_name
FROM customer c
JOIN rental USING (customer_id)
JOIN inventory USING (inventory_id)
JOIN film USING (film_id)
JOIN film_category USING (film_id)
JOIN category USING (category_id)
group by customer_id
having MAX(name) = 'Action'
	AND COUNT(DISTINCT category_id) = 1;


-- SELECT 
-- 	DISTINCT c.customer_id,
--     c.first_name,
--    	c.last_name
-- FROM customer c
-- JOIN rental USING (customer_id)
-- JOIN inventory USING (inventory_id)
-- JOIN film USING (film_id)
-- JOIN film_category  USING (film_id)
-- JOIN category USING (category_id)
-- WHERE name = 'Action'

-- EXCEPT

-- SELECT
-- 	DISTINCT c.customer_id,
--     c.first_name,
--    	c.last_name
-- FROM customer c
-- JOIN rental USING (customer_id)
-- JOIN inventory USING (inventory_id)
-- JOIN film USING (film_id)
-- JOIN film_category USING (film_id)
-- JOIN category USING (category_id)
-- WHERE name <> 'Action';


--11. Display cities where total payment revenue is greater than 10,000.

select city_id ,city, sum(amount) AS revenue
from payment
join customer
	using (customer_id)
join address
	using(address_id)
join city
	using(city_id)
group by city_id
having sum(amount) > 10000;  --100



--12. Show film titles, category, total rentals and total revenue per film.

select 
	film_id ,
	title ,
	name ,
	count(rental_id) AS total_rental,
	sum(amount) AS total_revenue
from payment
JOIN rental using(rental_id)
JOIN inventory using(inventory_id)
JOIN film using(film_id)
JOIN film_category using(film_id)
JOIN category using(category_id)
group by film_id, name
order by total_revenue desc;



--13. Display customers, city, total rentals, total payment ordered by highest revenue.

select 
	customer.customer_id ,
	first_name || ' ' || last_name  AS Full_Name, 
	city_id,
	city,
	count(rental_id) AS rental_count,
	sum(amount) AS total_revenue
from city
JOIN address using (city_id)
JOIN customer using (address_id)
JOIN payment using (customer_id)
JOIN rental using (rental_id)
group by customer.customer_id , city_id
order by total_revenue desc;







