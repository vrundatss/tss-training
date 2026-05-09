

-- *** Subquery *** 

-- find out the films with rental rate below the avg rate


select
	title,
	rental_rate
from film 
where 
	rental_rate < (
	select AVG(rental_rate)
	from film
	)
order by rental_rate desc;


-- subquery using IN

select 
	film_id,
	title
from film
where film_id IN(
	select film_id
	from film_Category
	join category using(category_id)
	where name = 'Action'
)
order by film_id;


-- cusotmer who live in postalcode - 52137

select customer_id  , postal_code
from customer
where address_id IN
(select address_id from address 
where  postal_code = '52137');

select customer_id , postal_code
from customer
join address using(address_id)
where postal_code = '52137';


--- correalted subquery 
--- we can't run inner query seperatly

--find films with higher lengths than avg for their respective rating

select 
	film_id , length , rating
from film f
where length >(
	select avg(length)
	from film
	where rating = f.rating
);


-- find out all the films having length greater than avg length of all films

-- Non-correlated subquery (Scaler query)

select 
	film_id , length , rating
from film
where length >(
	select avg(length)
	from film
);


-- Show payments that are greater than  customer's average payment.

-- correlated subquery
SELECT 
    p.payment_id,
    p.customer_id,
    p.amount
FROM payment p
WHERE p.amount > (
    SELECT AVG(amount)
    FROM payment
    WHERE customer_id = p.customer_id
)
order by amount;


-- to analyze query and execution time

explain analyze(
SELECT 
    p.payment_id,
    p.customer_id,
    p.amount
FROM payment p
WHERE p.amount > (
    SELECT AVG(amount)
    FROM payment
    WHERE customer_id = p.customer_id
)
order by amount
)


explain analyze(
-- Non-correlated subquery
select 
	film_id , length , rating
from film
where length >(
	select avg(length)
	from film
)
)



