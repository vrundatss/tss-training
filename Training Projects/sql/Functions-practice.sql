
-- functions 
--they are always going to return some value
--syntax
CREATE OR REPLACE FUNCTION function_name(param1 datatype, param2 datatype, ...)
RETURNS return_datatype AS
$$
    -- SQL statements
    RETURN expression;
$$ LANGUAGE sql;


CREATE OR REPLACE FUNCTION function_name(param1 datatype, param2 datatype, ...)
RETURNS return_datatype AS
$$
DECLARE
    -- declare variables here
    variable_name datatype := initial_value;
BEGIN
    -- procedural logic here
    -- can include IF, LOOP, etc.
    RETURN some_value;
END;
$$ LANGUAGE plpgsql;


-- functions to find total payment by customer
CREATE OR REPLACE FUNCTION PaymentByCustomer(cust_id int)
RETURNS numeric
LANGUAGE plpgsql
AS 
$$ 
	DECLARE 
		totalPayment numeric;
	BEGIN
		select sum(amount) INTO totalPayment from Payment
		where customer_id = cust_id;

		RETURN totalPayment;
	END;
$$


select * from PaymentByCustomer(101);


-- Backwork Compatibility
select PaymentByCustomer(cust_id := 2);

-- New Syntax
select PaymentByCustomer(cust_id => 2);



-- Find out total nubmber of times film having a film_id was rented;


CREATE OR REPLACE FUNCTION film_rental_count(f_id int)
RETURNS numeric
LANGUAGE plpgsql
AS 
$$ 
	DECLARE 
		totalRentalCount numeric;
	BEGIN
		select count(rental_id) INTO totalRentalCount
		from rental
		join inventory using(inventory_id)
		-- group by film_id
		-- having film_id = f_id;
		where film_id = f_id;
		RETURN totalRentalCount;
	END;
$$


select film_rental_count(f_id := 1);

select film_rental_count(f_id => 18);


-- instead of returning variable ,  directly return query...

Create or replace function film_by_category(cat_id int)
returns int
language plpgsql
as 
$$
	BEGIN 
		RETURN (select count(film_id) 
				from film_category
				where category_id = cat_id);
	END;
$$

select film_by_category(2);




-- if the film is watched > 18 times, return "highly rented"

CREATE OR REPLACE FUNCTION film_rental_count_analysis(f_id int , num int)
RETURNS text
LANGUAGE plpgsql
AS 
$$ 
	DECLARE 
		result text;
		totalRentalCount numeric;
	BEGIN
		select count(rental_id) INTO totalRentalCount
		from rental
		join inventory using(inventory_id)
		where film_id = f_id;

		IF  totalRentalCount > num THEN
			result := 'Highly rented film';
		ELSE
			result := 'less rented film';
		END IF;
			
		RETURN result;
	END;
$$



select film_rental_count_analysis(f_id := 1, num := 10);

select film_rental_count_analysis(num := 10 , f_id := 2);



-- find out total rentals of films by a customer and categorized as give status to cusotmer > 30 as 'vip' 
-- if up to 10 then status as 'regular' else starus 'new'


CREATE OR REPLACE FUNCTION film_rental_count_cateogrized_analysis(c_id int)
RETURNS text
LANGUAGE plpgsql
AS 
$$ 
	DECLARE 
		result text;
		totalRentalCount numeric;
	BEGIN
		select count(rental_id) INTO totalRentalCount
		from rental
		group by customer_id
		having customer_id = c_id;

		IF  totalRentalCount >= 30 THEN
			result := 'VIP';
		ELSIF  totalRentalCount > 10 THEN
			result := 'Regular';	
		ELSE
			result := 'New';
		END IF;
			
		RETURN result;
	END;
$$

select film_rental_count_cateogrized_analysis(1);

select film_rental_count_cateogrized_analysis(c_id:= 2);

select film_rental_count_cateogrized_analysis(c_id:= 99);

select count(*) from customer;


-- LOOPS
create or replace function loopDemo(num int)
returns int
language plpgsql
as
$$
	DECLARE 
		counter int := 0;
	BEGIN 
		loop 
		if num = 0 then
			exit;
		end if;
		counter = counter + 1;
		num = num -1; 
		raise notice '%' , counter;
		end loop;
		return counter;
	end;
$$


select loopDemo(5);


CREATE OR REPLACE FUNCTION loop_example_for()
RETURNS VOID AS
$$
BEGIN
    FOR i IN 1..5 LOOP
        RAISE NOTICE 'Value: %', i;
    END LOOP;
END;
$$ LANGUAGE plpgsql;


SELECT loop_example_for();


--function to print film name and length using loop

create or replace function list_film_by_category(cat_id int)
returns void
language plpgsql
as
$$
	DECLARE 
		f record;
	BEGIN 
		for f in select * from film 
				join film_category using(film_id) 
				where category_id = cat_id
		loop 
			raise notice '% (%min)' , f.title , f.length;
		end loop;
	end;
$$

select * from list_film_by_category(2);



-- ROW type variable ,what is it ,
-- how to use it 
-- what is the diff between record and rowtype

create or replace function list_film_by_category(cat_id int)
returns void
language plpgsql
as
$$
	DECLARE 
		f film%ROWTYPE;
	BEGIN 
		for f in select * from film 
				join film_category using(film_id) 
				where category_id = cat_id
		loop 
			raise notice '% (%min)' , f.title , f.length , category_id ;
		end loop;
	end;
$$

select * from list_film_by_category(2);



-- return table 
CREATE OR REPLACE FUNCTION function_name(parameter_list)
RETURNS TABLE(column_name1 data_type1, column_name2 data_type2, ...)
AS
$$
BEGIN
    -- logic / query here
    RETURN QUERY
    SELECT column1, column2, ...
    FROM some_table
    WHERE condition;
END;
$$ LANGUAGE plpgsql;



CREATE OR REPLACE FUNCTION film_data(f_id int)
RETURNS TABLE(film_id int , title varchar(255) , length smallint)
AS
$$
BEGIN
    RETURN QUERY
    SELECT f.film_id , f.title, f.length
    FROM film f
    WHERE f.film_id  = f_id;
END;
$$ LANGUAGE plpgsql;

-- drop function film_data;

select * from film_data(101);



-- returns setof
CREATE OR REPLACE FUNCTION function_name(parameters)
RETURNS SETOF table_name AS
$$
BEGIN
    RETURN QUERY
    SELECT * FROM table_name WHERE condition;
END;
$$ LANGUAGE plpgsql;


CREATE OR REPLACE FUNCTION film_details(f_id int)
RETURNS SETOF film AS
$$
BEGIN
    RETURN QUERY
    SELECT * FROM film f WHERE f.film_id = f_id;
END;
$$ LANGUAGE plpgsql;

select film_details(101);



