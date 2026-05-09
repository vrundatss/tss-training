--cursor

-- explicit cursor with returns void

create or replace function get_film_data(len int)
returns void
language plpgsql
AS
$$
	DECLARE 
		film_cursor cursor for
			select title ,  release_year from film
				where length > len order by length;
		film_record record;
	BEGIN
		OPEN film_cursor;

		LOOP
			fetch next from film_cursor into film_record;
			exit when not found;

			raise notice '% is recorded in % ' , film_record.title , film_record.release_year;
		END LOOP;
		close film_cursor;
	END;
$$


select get_film_data(60);

select get_film_data(170);



-- explicit cursor with returns a table

create or replace function get_film_data_with_returns(len int)
returns table (title varchar, release_year int)
language plpgsql
AS
$$
	DECLARE 
		film_cursor cursor for
			select f.title ,  f.release_year from film f
				where length > len order by length;
		film_record record;
	BEGIN
		OPEN film_cursor;

		LOOP
			fetch next from film_cursor into film_record;
			exit when not found;

			raise notice '% is recorded in % ' , film_record.title , film_record.release_year;

			title = film_record.title;
			release_year = film_record.release_year;
			return next;
			
		END LOOP;
		-- close film_cursor;
	END;
$$


select * from get_film_data_with_returns(80);

select * from film_cursor;


-- same as above and show year old
create or replace function get_film_return_yearsold(len int)
returns table (title varchar, release_year int , yearsOld int)
language plpgsql
AS
$$
	DECLARE 
		yearsOld int;
		
		film_cursor cursor for
			select 
				f.title , 
				f.release_year , 
				(EXTRACT(YEAR FROM CURRENT_DATE) -  f.release_year) AS years_old
				from film f
				where length > len order by length;
		film_record record;
	BEGIN
		OPEN film_cursor;

		LOOP
			fetch next from film_cursor into film_record;
			exit when not found;

			raise notice '% is recorded in % ' , film_record.title , film_record.release_year ;

			title = film_record.title;
			release_year = film_record.release_year;
			yearsOld =  years_old;
			return next;
			
		END LOOP;
		-- close film_cursor;
	END;
$$

select * from get_film_return_yearsold(80);


--corrected 

CREATE OR REPLACE FUNCTION get_film_data_with_returns_years_old(len INT)
RETURNS TABLE (title VARCHAR, release_year INT, years_old INT)
LANGUAGE plpgsql
AS
$$
DECLARE 
    film_cursor CURSOR FOR
        SELECT 
            f.title,
            f.release_year,
            EXTRACT(YEAR FROM CURRENT_DATE) - f.release_year AS years_old
        FROM film f
        WHERE length > len
        ORDER BY length;

    film_record RECORD;

BEGIN
    OPEN film_cursor;

    FETCH film_cursor INTO film_record;

    WHILE FOUND LOOP

        RAISE NOTICE '% is recorded in %, % years old',
            film_record.title,
            film_record.release_year,
            film_record.years_old;

        title := film_record.title;
        release_year := film_record.release_year;
        years_old := film_record.years_old;

        RETURN NEXT;

        FETCH film_cursor INTO film_record;
    END LOOP;

    CLOSE film_cursor;
END;
$$;


select * from get_film_data_with_returns_years_old(80);




-- implicit cursor

create or replace function demo_implicit_cursor()
returns void
language plpgsql
AS
$$
	DECLARE 
		rec record;
		v_count int := 0;
	BEGIN 
		for rec in select title from film limit 5
		loop
			v_count := v_count + 1;
			raise notice ' Row% -> %' , v_count , rec.title;
		end loop;
	END;
$$


select demo_implicit_cursor();


-- using select into

CREATE OR REPLACE FUNCTION get_film_info(f_id INT)
RETURNS VOID
LANGUAGE plpgsql
AS $$
	DECLARE
	    film_title TEXT;
	    film_year INT;
	BEGIN
	    SELECT title, release_year
	    INTO film_title, film_year
	    FROM film
	    WHERE film_id = f_id;
	
	    RAISE NOTICE 'Film: %, Year: %', film_title, film_year;
	END;
$$;

select * from get_film_info();



