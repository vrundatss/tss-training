
-- A Stored Procedure is a precompiled SQL program stored inside the database which can be executed when needed.

-- ** Advantages:
-- Reusable logic
-- Faster execution (precompiled)
-- Better security
-- Reduces network traffic
-- Centralized business logic



CREATE OR REPLACE PROCEDURE show_number(IN num INT)
LANGUAGE plpgsql
AS $$
BEGIN
	-- num := 10;
    RAISE NOTICE 'Number is %', num;
END;
$$;

-- drop procedure show_number();

call show_number(20);


CREATE OR REPLACE PROCEDURE get_total2(OUT total INT)
LANGUAGE plpgsql
AS $$
BEGIN
    total := 100;
	select sum(amount) into total from payment;
END;
$$;

CALL get_total2(null);
-- drop procedure get_total();	
DROP PROCEDURE IF EXISTS get_total();



CREATE OR REPLACE PROCEDURE get_total_INOUT(INOUT total INT)
LANGUAGE plpgsql
AS $$
BEGIN
    -- total := 100;
	-- select sum(amount) into total from payment;
	total := total + 1;
END;
$$;

CALL get_total_INOUT(10);



CREATE PROCEDURE increment(INOUT num INT)
LANGUAGE plpgsql
AS $$
BEGIN
    num := num + 1;
END;
$$;

CALL increment(15);



CREATE PROCEDURE grade_system(score INT)
LANGUAGE plpgsql
AS $$
BEGIN
    CASE
        WHEN score >= 90 THEN
            RAISE NOTICE 'Grade A';
        WHEN score >= 70 THEN
            RAISE NOTICE 'Grade B';
        ELSE
            RAISE NOTICE 'Grade C';
    END CASE;
END;
$$;


call grade_system(78);



CREATE PROCEDURE grade_system_out(IN score INT , OUT grade text)
LANGUAGE plpgsql
AS $$
BEGIN
    CASE
        WHEN score >= 90 THEN
            grade := 'Grade A';
        WHEN score >= 70 THEN
            grade := 'Grade B';
        ELSE
            grade := 'Grade C';
    END CASE;
END;
$$;

call grade_system_out(78 , 'grade');


CREATE PROCEDURE for_demo()
LANGUAGE plpgsql
AS $$
DECLARE
    i INT;
BEGIN
    FOR i IN 1..5 LOOP
        RAISE NOTICE 'Value: %', i;
    END LOOP;
END;
$$;


call for_demo();



CREATE OR REPLACE PROCEDURE while_demo()
LANGUAGE plpgsql
AS $$
DECLARE
    i INT := 10;
BEGIN
    WHILE i <= 20 LOOP
        RAISE NOTICE 'Number %', i;
        i := i + 2;
    END LOOP;
END;
$$;

call while_demo();



-- Exception handling

CREATE OR REPLACE PROCEDURE exception_demo()
LANGUAGE plpgsql
AS
$$
	DECLARE
		a int := 100;
		b int := 0;
		c int;
	BEGIN
		c := a / b;

	EXCEPTION
		when division_by_zero then
			RAISE NOTICE 'Divide by zero exception ouccured...';
	END;
$$


call exception_demo();



CREATE PROCEDURE dynamic_sql()
LANGUAGE plpgsql
AS $$
DECLARE
    table_name TEXT := 'film';
BEGIN
    EXECUTE 'SELECT * FROM ' || table_name;
END;
$$;



-- cursor

--exlicit
DO $$
DECLARE
    film_cursor CURSOR FOR SELECT film_id, title FROM film order by film_id;
    film_id INT;
    film_title TEXT;
BEGIN
    OPEN film_cursor;

    LOOP
        FETCH film_cursor INTO film_id, film_title;

        EXIT WHEN NOT FOUND;

         -- %ROWCOUNT;
        RAISE NOTICE 'Film : %, %', film_id, film_title;
		
    END LOOP;

    CLOSE film_cursor;
END;
$$;


-- auto -> implicit
DO $$
DECLARE
    film RECORD;
BEGIN
    FOR film IN SELECT * FROM film LOOP
        RAISE NOTICE 'film name : %', film.title;
    END LOOP;
END;
$$;




























