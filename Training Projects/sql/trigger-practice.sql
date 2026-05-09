



--- 


--Create a Function that returns a Trigger
CREATE OR REPLACE FUNCTION notify_account_create()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    RAISE NOTICE 'Account created for %', NEW.name;
    RETURN NEW;
END;
$$;

--Create a Trigger
CREATE TRIGGER account_insert_trigger
AFTER INSERT
ON accountsTra --Table name
FOR EACH ROW
EXECUTE FUNCTION notify_account_create();

--Insert one value in the Accounts table

INSERT into accountsTra (name, balance) values ('Vrunda', 60000);















CREATE OR REPLACE FUNCTION prevent_negative_bal()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
IF NEW.balance < 0 THEN
RAISE EXCEPTION 'Balance cannot be negative';
END IF;
RETURN NEW;
END;
$$


CREATE TRIGGER check_balance_update
BEFORE UPDATE
ON AccountsTra
FOR EACH ROW
EXECUTE FUNCTION prevent_negative_bal();


CREATE TRIGGER check_balance_insert
BEFORE insert
ON AccountsTra
FOR EACH ROW
EXECUTE FUNCTION prevent_negative_bal();


INSERT into accountsTra (name, balance) values ('Tulsi', -60000);

update accountsTra  set balance = -1000 where name = 'Vrunda';

select * from accountsTra;


-- delete
Create or replace function Before_Delete_Accounts()
Returns Trigger
language plpgsql
as $$
Begin
	raise info 'Deleted Row with ID %', old.id;
	return new;
End;
$$;

Create or replace Trigger Before_Delete_Accounts_Trigger
Before Delete
On AccountsTra
For each row
Execute function Before_Delete_Accounts();



delete from accountsTra where name = 'Rim';


