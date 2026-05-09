

-- Insert a test citizen (Requires the pgcrypto extension for UUIDs, or just let Hibernate generate it)
-- To keep it simple, we use a standard UUID format.
INSERT INTO citizens (id, pan_number, first_name, last_name)
VALUES ('a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6f', 'ABCDE1234F', 'Vrunda', 'Chavda')
ON CONFLICT (pan_number) DO NOTHING;

-- Insert two active loans (Trade Lines) for this citizen
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
VALUES ( 'a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6f', 'HDFC Bank', 500000.00, 15000.00, 'ACTIVE')
ON CONFLICT DO NOTHING;

INSERT INTO trade_lines ( citizen_id, bank_name, loan_amount, monthly_emi, status)
VALUES ( 'a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6f', 'SBI', 200000.00, 5000.00, 'ACTIVE')
ON CONFLICT DO NOTHING;

-- Insert one closed loan (This should NOT be included in the total EMI calculation)
INSERT INTO trade_lines ( citizen_id, bank_name, loan_amount, monthly_emi, status)
VALUES ( 'a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6f', 'ICICI Bank', 100000.00, 8000.00, 'CLOSED')
ON CONFLICT DO NOTHING;




-- Insert a test citizen (Requires the pgcrypto extension for UUIDs, or just let Hibernate generate it)
-- To keep it simple, we use a standard UUID format.
INSERT INTO citizens (id, pan_number, first_name, last_name)
VALUES ('a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6d', 'ABCDE1234D', 'John', 'Doe')
ON CONFLICT (pan_number) DO NOTHING;

-- Insert two active loans (Trade Lines) for this citizen
INSERT INTO trade_lines (id, citizen_id, bank_name, loan_amount, monthly_emi, status)
VALUES ('11111111-2222-3333-4444-555555555555', 'a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6d', 'HDFC Bank', 500000.00, 15000.00, 'ACTIVE')
ON CONFLICT DO NOTHING;

INSERT INTO trade_lines (id, citizen_id, bank_name, loan_amount, monthly_emi, status)
VALUES ('66666666-7777-8888-9999-000000000000', 'a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6d', 'SBI', 200000.00, 5000.00, 'ACTIVE')
ON CONFLICT DO NOTHING;

-- Insert one closed loan (This should NOT be included in the total EMI calculation)
INSERT INTO trade_lines (id, citizen_id, bank_name, loan_amount, monthly_emi, status)
VALUES ('aaaaa111-bbbb-cccc-dddd-eeeeeeeeeeee', 'a1b2c3d4-e5f6-7a8b-9c0d-1e2f3a4b5c6d', 'ICICI Bank', 100000.00, 8000.00, 'CLOSED')
ON CONFLICT DO NOTHING;

ALTER TABLE citizens
ALTER COLUMN id SET DEFAULT gen_random_uuid();

INSERT INTO citizens (pan_number, first_name, last_name) VALUES
('PQRSX1234A', 'Chavda', 'Vrunda'),
('LMNOP5678B', 'Neha', 'Patel'),
('ZXCVB9876C', 'Vrunda', 'TSS'),
('QWERT1234D', 'Pooja', 'Singh'),
('ASDFG5678E', 'Chavda', 'Vrunda'),
('HJKLO1234F', 'Sneha', 'Joshi'),
('BNMZX9876G', 'Vikas', 'Yadav'),
('TYUIO5432H', 'Anjali', 'Verma'),
('GHJKL6789I', '', 'Gupta')
ON CONFLICT (pan_number) DO NOTHING;


ALTER TABLE trade_lines
ALTER COLUMN id SET DEFAULT gen_random_uuid();


-- CITIZEN: PQRSX1234A
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'HDFC Bank', 300000, 10000, 'ACTIVE' FROM citizens WHERE pan_number = 'PQRSX1234A';

INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'SBI', 150000, 4000, 'CLOSED' FROM citizens WHERE pan_number = 'PQRSX1234A';


-- CITIZEN: LMNOP5678B
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'ICICI Bank', 700000, 20000, 'ACTIVE' FROM citizens WHERE pan_number = 'LMNOP5678B';


-- CITIZEN: ZXCVB9876C
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'Axis Bank', 400000, 12000, 'ACTIVE' FROM citizens WHERE pan_number = 'ZXCVB9876C';

INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'HDFC Bank', 100000, 3000, 'ACTIVE' FROM citizens WHERE pan_number = 'ZXCVB9876C';


-- CITIZEN: QWERT1234D
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'SBI', 250000, 7000, 'CLOSED' FROM citizens WHERE pan_number = 'QWERT1234D';


-- CITIZEN: ASDFG5678E
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'ICICI Bank', 800000, 25000, 'ACTIVE' FROM citizens WHERE pan_number = 'ASDFG5678E';


-- CITIZEN: HJKLO1234F
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'Axis Bank', 100000, 3000, 'ACTIVE' FROM citizens WHERE pan_number = 'HJKLO1234F';

INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'SBI', 50000, 2000, 'CLOSED' FROM citizens WHERE pan_number = 'HJKLO1234F';


-- CITIZEN: BNMZX9876G
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'HDFC Bank', 600000, 18000, 'ACTIVE' FROM citizens WHERE pan_number = 'BNMZX9876G';


-- CITIZEN: TYUIO5432H
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'ICICI Bank', 350000, 11000, 'ACTIVE' FROM citizens WHERE pan_number = 'TYUIO5432H';

INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'Axis Bank', 150000, 5000, 'CLOSED' FROM citizens WHERE pan_number = 'TYUIO5432H';


-- CITIZEN: GHJKL6789I
INSERT INTO trade_lines (citizen_id, bank_name, loan_amount, monthly_emi, status)
SELECT id, 'SBI', 450000, 13000, 'ACTIVE' FROM citizens WHERE pan_number = 'GHJKL6789I';


DROP SCHEMA public CASCADE;
CREATE SCHEMA public;

select * from citizens;

select * from trade_lines;

