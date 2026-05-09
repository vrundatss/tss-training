

select * from users;

select * from admin;

select * from borrower;

delete from users where email =  'chavdavrunda665@gmail.com';
delete from borrower where pan_number = 'ASDFG5678E';
-- truncate table audit_logs;

select * from addresses;

select * from loan_officer;

select * from loan_applications;

select * from loans;

EXPLAIN ANALYZE 
SELECT * FROM loans WHERE loan_number = 'LN-20260402-001009';

EXPLAIN ANALYZE 
SELECT * FROM loans WHERE borrower_id = 125 ORDER BY created_at DESC;

EXPLAIN ANALYZE 
SELECT * FROM loans WHERE status = 'ACTIVE';


select * from emi_schedules;

EXPLAIN ANALYZE 
SELECT * FROM loans WHERE id = 167;

select * from payments;

select * from overdue_tracker;

select * from loan_status_history;

select * from audit_logs;

select * from notifications;




DROP SCHEMA public CASCADE;
CREATE SCHEMA public;

GRANT ALL ON SCHEMA public TO postgres;
GRANT ALL ON SCHEMA public TO public;


insert into admin(access_l)


SELECT 
    column_name,
    data_type,
    is_nullable,
    column_default
FROM information_schema.columns
WHERE table_name = 'users';


INSERT INTO borrower (
    id,             -- This MUST match the ID of the user you just inserted into the 'users' table
    pan_number, 
    date_of_birth, 
    occupation, 
    monthly_income, 
    address_id      -- Can be NULL if the address is not created yet
) VALUES (
    'a0c0f895-4e20-466d-9be8-cfbf714dbab0', -- Replace with the actual User ID
    'ABCDE1234F',                          -- Matches your Credit Bureau seed data
    '1990-05-15',                          -- YYYY-MM-DD format for LocalDate
    'Software Engineer', 
    150000.00,                             -- Monthly Income
    NULL                                   -- Assuming no address record exists yet
);


-- 1. Make the EMI past-due by setting its due date to 10 days ago
-- 2. Change the status to OVERDUE
UPDATE emi_schedules 
SET 
    status = 'OVERDUE',
    due_date = CURRENT_DATE - INTERVAL '45 days',
    updated_at = CURRENT_TIMESTAMP
WHERE id = 169;

select * from emi_schedules;

UPDATE emi_schedules 
SET 
    status = 'PENDING',
    -- This sets the due date to exactly 3 days from right now (April 5)
    -- So today (April 2) acts as the "3 days before" reminder day!
    due_date = CURRENT_DATE + INTERVAL '3 days', 
    updated_at = CURRENT_TIMESTAMP
WHERE id = 99;



INSERT INTO overdue_tracker (
    emi_schedule_id, 
    loan_id, 
    borrower_id, 
    due_date, 
    fixed_penalty_amount, 
    penalty_rate, 
    penalty_charge, 
    penalty_status, 
    days_overdue, 
    alert_count, 
    detected_at, 
    last_alert_at, 
    created_at,       
    updated_at,       
    created_by,    
    version
) VALUES (
    98,                  -- EMI ID
    6,                  --  ID of the Loan this EMI belongs to
    8,                 --   ID of the Borrower (User)
    CURRENT_DATE - INTERVAL '10 days', -- Matches the EMI due date
    500.00,             -- Fixed penalty amount
    2.00,               -- 2% penalty rate
    150.00,             -- Calculated penalty charge based on rate
    'APPLIED',          -- PenaltyStatus enum
    10,                 -- Days overdue
    2,                  -- Alert count (system warned them twice)
    CURRENT_TIMESTAMP - INTERVAL '9 days', -- Detected 1 day after they missed it
    CURRENT_TIMESTAMP - INTERVAL '2 days',  -- Last email sent 2 days ago           
    CURRENT_TIMESTAMP,  
    CURRENT_TIMESTAMP,  
    'SYSTEM',      
    0                   
);