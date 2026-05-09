-- Transaction

-- set of commands

-- By default implicitly wraps each command as a transaction

-- for explicity:
	-- BEGIN TRASACTION , BEGIN WORK

Create table AccountsTra(
	id serial Primary Key,
	name varchar(100) not null,
	balance numeric not null
);


INSERT INTO accountsTra(name, balance)
VALUES('Bob',10000);


BEGIN;

INSERT INTO accountsTra(name, balance)
VALUES('Alice',10000);


select * from accountsTra;

commit;

BEGIN;
 INSERT INTO accountsTra(name, balance)
 VALUES('Xyz',20000);

commit;

BEGIN;
	update accountsTra set
		balance  = 100;
commit;

BEGIN;
	update accountsTra set
		balance  = 10000;
commit;

rollback;

----------------------------------------
-- Start a Transaction
BEGIN;
-- First Opration Committed
INSERT into accountsTra (name, balance) values ('Jack', 5000);
-- Establish a Savepoint
SAVEPOINT initial_balance_set;
-- Second Operation Rolled Back
Update accountsTra Set Balance = 4000 Where name=' Jack';
Insert into accountsTra (name, balance) values ('Tim', 6000);
-- Rollback to Savepoint
ROLLBACK TO SAVEPOINT initial_balance_set;
-- Third Operation Committed
Update accountsTra Set balance=4500 where name='Jack';
-- Commit the TRansaction

COMMIT;




----------------------------------------
-- Start a Transaction
BEGIN;
-- First Opration Committed
INSERT into accountsTra (name, balance) values ('Smith', 5000);
-- Establish a Savepoint
SAVEPOINT initial_balance_set;
-- Second Operation Rolled Back
Update accountsTra Set Balance = 4000 Where name='Smith';

Insert into accountsTra (name, balance) values ('Tim', 6000);
-- Rollback to Savepoint
ROLLBACK TO SAVEPOINT initial_balance_set;
-- Third Operation Committed
Update accountsTra Set balance=4500 where name='Smith';
-- Commit the TRansaction

savepoint sp2;

Update accountsTra Set balance=3500 where name='Smith';

rollback to savepoint sp2;

COMMIT;

-----------------------------------------
BEGIN;

INSERT into accountsTra (name, balance) values (' Jack', 5000);

SAVEPOINT sp2;

INSERT into accountsTra (name, balance) values ('Rim', 6000);

Update accountsTra Set Balance = 2000 Where name=' Jack';

release savepoint sp2;

COMMIT;



-- Properties:

-- A – Atomicity (All or Nothing)
	-- A transaction must complete fully or not at all. If any part fails, the entire transaction is rolled back.

-- C – Consistency
	-- A transaction must move the database from one valid state to another valid state while respecting constraints, triggers, rules, etc.
	
-- I – Isolation
	--Multiple transactions running at the same time should not interfere with each other.
	
-- D – Durability
	-- Once a transaction is committed, the changes are permanent, even if the system crashes.






















	