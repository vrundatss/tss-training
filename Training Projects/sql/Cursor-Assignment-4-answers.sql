
-- *** Assignment - 4 ***

-- Create a function that uses a cursor to generate a rental summary for each customer.
-- Task
-- Create a function:
-- get_customer_rental_summary(p_customer_id INT)
-- The function should:
-- Accept customer_id as input.
-- Use a cursor to fetch all rentals for that customer.
-- For each rental:
-- Display
-- Rental ID
-- Film Title
-- Rental Date
-- Return Date
-- Calculate and return:
-- Total Rentals
-- Total Amount Paid

create or replace function get_customer_rental_summary(cust_id int)
returns table (total_rentals int, total_amount_paid numeric(10,2))
language plpgsql
AS
$$
	DECLARE 
		rental_cursor cursor for
	 		SELECT 
	            r.customer_id,
	            r.rental_id,
	            f.title,
	            r.rental_date,
	            r.return_date,
	            p.amount					
			from payment p
			right join rental r using(rental_id)
			join inventory using (inventory_id)
			join film f using(film_id)
			-- group by r.customer_id , r.rental_id
			where r.customer_id = cust_id;
				
		rental_record record;

		total_count INT := 0;
    	total_amount NUMERIC(10,2) := 0;
	BEGIN
		OPEN rental_cursor;

		LOOP
			-- fetch next from rental_cursor into rental_record;
			FETCH rental_cursor INTO rental_record;
			exit when not found;

			total_count := total_count + 1;
            total_amount := COALESCE(total_amount,0) + COALESCE(rental_record.amount,0);
		
			-- raise notice '% is rented at % ' , rental_record.rental_id , rental_record.rental_date;
			 RAISE NOTICE 
	        'Rental ID: %, Film Title: %, Rental Date: %, Return Date: %',
	        rental_record.rental_id,
	        rental_record.title,
	        rental_record.rental_date,
	        rental_record.return_date;

		END LOOP;

			total_rentals = total_count;
			total_amount_paid = total_amount;
			
		return next;

		close rental_cursor;
	END;
$$


select * from get_customer_rental_summary(1);


-- Create a function that loops through rentals and finds overdue movies.
-- Task
-- Create a function:
-- get_overdue_rentals(p_days INT)
-- The function should:
-- Accept number of days as input.
-- Use a cursor to retrieve rentals where:
-- return_date IS NULL
-- For each record:
-- Calculate how many days the movie has been rented

create or replace function overdue_rentals(days int)
returns table(
		rental_id int,
		customer_id int,
		title varchar,
		rental_date date,
		days_rented int
)
language plpgsql
AS
$$
	DECLARE
		overdue_cursor CURSOR FOR
			select 
			    r.rental_id,
	            r.customer_id,
	            f.title,
	            r.rental_date
				from rental r
				join inventory using(inventory_id)
				join film f using(film_id)
				where r.return_date IS NULL;

			rental_record record;
			days_diff int;
	BEGIN
		open overdue_cursor;

		LOOP 
			fetch overdue_cursor into rental_record;
			exit when not found;
	
			days_diff := current_date - DATE(rental_record.rental_date);
	
			if days_diff > days then
	
				raise notice 
					'Rental ID: %, Film Title: %, Rented on: %, Days rented: %',
		            rental_record.rental_id,
		            rental_record.title,
		            rental_record.rental_date,
		            days_diff;
	
	
				rental_id := rental_record.rental_id;
				customer_id := rental_record.customer_id;
	            title := rental_record.title;
	            rental_date := rental_record.rental_date;
	            days_rented := days_diff;
				
				return next;
			end if;
	
		end loop;	
		close overdue_cursor;
	END;
$$

select * from overdue_rentals(10);

SELECT * FROM overdue_rentals(200);

SELECT * FROM overdue_rentals(7324);

SELECT * FROM overdue_rentals(7325);


-- SELECT * FROM rental WHERE return_date IS NULL;












