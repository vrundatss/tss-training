
-- 1.) Create a stored procedure that performs a DVD rental transaction.
-- 	1. Start transaction
-- 	2. Check if a film copy is available
-- 	3. Insert a record into rental
-- 	4. Update the inventory status
-- 	5. Commit transaction
-- 	6. If inventory not available → rollback.


CREATE OR REPLACE PROCEDURE rent_film(
    p_customer_id INT,
    p_film_id INT,
    p_staff_id INT
)
LANGUAGE plpgsql
AS
$$
DECLARE
    available_inventory INT;
BEGIN

    BEGIN
        SELECT i.inventory_id
        INTO available_inventory
        FROM inventory i
        WHERE i.film_id = p_film_id
        AND NOT EXISTS (
            SELECT 1
            FROM rental r
            WHERE r.inventory_id = i.inventory_id
            AND r.return_date IS NULL
        )
        LIMIT 1;

        IF available_inventory IS NULL THEN
            RAISE NOTICE 'Film is not available';
            ROLLBACK;
        ELSE

            INSERT INTO rental(
                rental_date,
                inventory_id,
                customer_id,
                staff_id
            )
            VALUES(
                NOW(),
                available_inventory,
                p_customer_id,
                p_staff_id
            );

            RAISE NOTICE 'Film rented successfully. Inventory ID: %', available_inventory;

            COMMIT;

        END IF;

    END;

END;
$$;


CALL rent_film(1, 1, 1);

select * from rental where inventory_id = 1;


-- 2.) Use SAVEPOINT and ROLLBACK TO SAVEPOINT.
-- 	1. Start transaction
-- 	2. Update return_date in rental
-- 	3. Create SAVEPOINT payment_step
-- 	4. Insert payment into payment
-- 	5. If payment fails → rollback to savepoint
-- 	6. Commit transaction

create or replace procedure payment_tra(f_id int , c_id int ,s_id int , amount numeric(10 , 2))
language plpgsql
AS
$$
	DECLARE 
		r_id int;
	BEGIN
		
		select r.rental_id
		into r_id
		from rental r
		join inventory i using(inventory_id)
		where i.film_id = f_id and r.customer_id = c_id;

		Update rental set return_date = now() where rental_id =  r_id;

		SAVEPOINT payment_step;

		
		IF amount < 0  THEN
	    	RAISE NOTICE 'Invalid amount';
	    	ROLLBACK to SAVEPOINT payment_step;
		ELSE
	    	INSERT INTO payment(
                customer_id,
                staff_id,
				rental_id,
				amount,
				payment_date
				)
				VALUES(
				    c_id,
					s_id,
					r_id,
					amount,
					NOW()
				);
				
	            RAISE NOTICE 'Payment successfully.';

	    	COMMIT;
		END IF;
	END;
$$











create or replace procedure payment_tra(f_id int , c_id int ,s_id int , amount numeric(10 , 2))
language plpgsql
AS
$$
	DECLARE 
		r_id int;
	BEGIN
		
		select r.rental_id
		into r_id
		from rental r
		join inventory i using(inventory_id)
		where i.film_id = f_id and r.customer_id = c_id;

		Update rental set return_date = now() where rental_id =  r_id;

		SAVEPOINT payment_step;

		
		IF amount < 0  THEN
	    	RAISE NOTICE 'Invalid amount';
	    	ROLLBACK to SAVEPOINT payment_step;
		ELSE
	    	INSERT INTO payment(
                customer_id,
                staff_id,
				rental_id,
				amount,
				payment_date
				)
				VALUES(
				    c_id,
					s_id,
					r_id,
					amount,
					NOW()
				);
				
	            RAISE NOTICE 'Payment successfully.';

	    	COMMIT;
		END IF;
	END;
$$


CREATE OR REPLACE PROCEDURE payment_tra(
    f_id INT,
    c_id INT,
    s_id INT,
    amount NUMERIC(10,2)
)
LANGUAGE plpgsql
AS
$$
DECLARE 
    r_id INT;
BEGIN

    -- Find rental id
    SELECT r.rental_id
    INTO r_id
    FROM rental r
    JOIN inventory i USING(inventory_id)
    WHERE i.film_id = f_id
    AND r.customer_id = c_id
    LIMIT 1;

    -- Update return date
    UPDATE rental
    SET return_date = NOW()
    WHERE rental_id = r_id;

    -- Create savepoint
    SAVEPOINT payment_step;

    IF amount < 0 THEN
        RAISE NOTICE 'Invalid amount';

        -- rollback only payment part
        ROLLBACK TO SAVEPOINT payment_step;

    ELSE
        INSERT INTO payment(
            customer_id,
            staff_id,
            rental_id,
            amount,
            payment_date
        )
        VALUES(
            c_id,
            s_id,
            r_id,
            amount,
            NOW()
        );

        RAISE NOTICE 'Payment successful';

    END IF;

END;
$$;




CREATE OR REPLACE PROCEDURE payment_tra(
    f_id INT,
    c_id INT,
    s_id INT,
    amount NUMERIC(10,2)
)
LANGUAGE plpgsql
AS
$$
DECLARE 
    r_id INT;
	rows_inserted INT;
BEGIN

    SELECT r.rental_id
    INTO r_id
    FROM rental r
    JOIN inventory i USING(inventory_id)
    WHERE i.film_id = f_id
    AND r.customer_id = c_id
    LIMIT 1;

    UPDATE rental
    SET return_date = NOW()
    WHERE rental_id = r_id;

    BEGIN

        IF amount < 0 THEN
            RAISE EXCEPTION 'Invalid amount...';
        END IF;

        INSERT INTO payment(
            customer_id,
            staff_id,
            rental_id,
            amount,
            payment_date
        )
        VALUES(
            c_id,
            s_id,
            r_id,
            amount,
            NOW()
        );

		GET DIAGNOSTICS rows_inserted = ROW_COUNT;

		IF rows_inserted > 0 THEN
		    RAISE NOTICE 'Payment successful';
		ELSE
    		RAISE NOTICE 'Payment failed';
		END IF;


    -- EXCEPTION
    --     WHEN OTHERS THEN
    --         RAISE NOTICE 'Payment failed due to exception...';
    END;

END;
$$;

CALL payment_tra(1,1,1,5.99);

CALL payment_tra(1,1,1,-5);


-- 3.) Generate report + transactional logging.
-- 	1. Start transaction
-- 	2. Insert report metadata into report_log
-- 	3. Generate report showing
-- 	4. film title
-- 	5. number of rentals
-- 	6. total revenue
-- 	7. Commit transaction



CREATE TABLE report_log (
    log_id SERIAL PRIMARY KEY,
    report_name VARCHAR(100),
    generated_at TIMESTAMP
);


CREATE TABLE film_report (
    report_id SERIAL PRIMARY KEY,
    film_title VARCHAR(255),
    total_rentals INT,
    total_revenue NUMERIC(10,2),
    generated_at TIMESTAMP
);

create or replace procedure generate_film_report()
language plpgsql
as
$$
	BEGIN

		insert into report_log(report_name ,generated_at )
		values ('Film Report' ,now());

		insert into film_report(
        film_title,
        total_rentals,
        total_revenue,
        generated_at
    	)
		select 
			f.title,
			count(r.rental_id),
			coalesce (sum(amount) , 0),
			now()
			from film f
			join inventory i using(film_id)
			join rental r using(inventory_id)
			left join payment p using(rental_id)
			group by f.title;

			RAISE NOTICE 'Report data stored successfully';

			commit;
	END;
$$

CALL generate_film_report();

select * from report_log;

select * from film_report;




	
