-- *** subquery ***

-- find out all films that have been rented more than average times of all films
-- 1. Display films whose rental rate is higher than the average rental rate of all films.

select film_id , title , count(rental_id) rental_count
from rental 
join inventory using(inventory_id)
join film using(film_id)
group by film_id
having count(rental_id) > ( select AVG(rental_count)
    FROM (
        select COUNT(rental_id) AS rental_count
        FROM film
        JOIN inventory USING (film_id)
        JOIN rental USING (inventory_id)
        GROUP BY film_id
    )
)
order by rental_count desc;




--2. Show customers whose total payment is greater than the average total payment of all customers.

select customer.customer_id , sum(amount) as total_payment
from customer
join rental using (customer_id)
join payment using (rental_id)
group by customer.customer_id 
having  sum(amount) >
	(select avg(total_payment_per_customer) 
	from (select sum(amount) as total_payment_per_customer from payment group by customer_id))
	order by total_payment;



-- 3. Display customers who live in the same city as customer with ID = 1.

select customer_id , first_name , last_name, city
from customer
join address using(address_id)
join city using(city_id)
where city IN(select city from city where customer_id = 1);


-- 4. Show films that belong to the same category as the film titled 'Alien Center'.

select film_id ,name 
from film
join film_category using(film_id)
join category using(category_id)
where category_id = 
	(select category_id from film 
	join film_category  using(film_id) 
	where title = 'Alien Center');



-- 5. Display actors who acted in films that are longer than 120 minutes.

--using join
SELECT 
    distinct a.*
FROM actor a
JOIN film_actor USING (actor_id)
JOIN film USING (film_id)
WHERE length > 120;



--using subquery

select *
from actor
where actor_id IN (
    select actor_id
    from film_actor
   	where film_id IN (
        select film_id
        from film
        where length > 120
    )
);


