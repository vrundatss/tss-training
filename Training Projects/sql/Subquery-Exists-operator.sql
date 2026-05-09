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



-- EXISTS and NULL
-- NULL is true --> inner query returns all data
-- it prints all the data
select first_name , last_name
from customer
where EXISTS(
	SELECT NULL
)
order by first_name , last_name;



-- NOT EXISTS

-- films that are not rented
select title
from film f
where 
	NOT EXISTS(
	SELECT 
		1
	FROM
		inventory i
	join rental using (inventory_id)
	where i.film_id = f.film_id
	);



-- Show customers who have never made any payment.


select customer_id , first_name , last_name
from customer c
where 
	NOT EXISTS(
	SELECT 
		1
	FROM
		payment p
	join rental using (customer_id)
	where c.customer_id = p.customer_id
	);


-- Show actors who have never acted in a film with rating 'R'.

select actor_id , first_name , last_name
from actor a
where 
	NOT EXISTS(
	SELECT 
		1
	FROM
		film f
	join film_actor fc using (film_id)
	where a.actor_id = fc.actor_id 
	AND f.rating = 'R'
	);


-- Display the top 5 customers who paid the highest total amount.

select first_name, last_name
from
	(select first_name, last_name, customer_id,
	 sum(amount) as total
	from customer inner join payment using(customer_id)
group by customer_id ) as partquery
order by total desc
limit 5


--- *** SELECT FROM clause
-- finding max rentals per cusotmer

-- outer query is dependent on inner query
SELECT MAX(rental_count) AS max_customer_rentals FROM (
    SELECT customer_id, COUNT(*) AS rental_count
    FROM rental
    GROUP BY customer_id
);

-- Calculate Average Film Replacement Cost by Category

select avg(category_avg) as avg_replacement_cost_by_category
from
(select
		c.category_id,
        AVG(f.replacement_cost) AS category_avg
from film f
join film_category fc using(film_id)
join category c using(category_id)
group by category_id);


-- *** subquery in the SELECT clause

-- Display each customer along with their total payment amount (using subquery in SELECT instead of JOIN).

select 
	c.customer_id,
	c.first_name , c.last_name,
	(select sum(amount)
	from payment p
	where p.customer_id = c.customer_id) AS total_payment
from customer c
order by total_payment desc;



-- Display each film along with the number of times it has been rented.

select 
	f.film_id , f.title ,
	(select count(r.rental_id)
	from rental r
	join inventory i using(inventory_id)
	where i.film_id = f.film_id)  AS rental_count
from film f
-- group by film_id
order by rental_count desc;









