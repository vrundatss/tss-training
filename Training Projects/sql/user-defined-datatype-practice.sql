


CREATE DOMAIN contact_name AS VARCHAR NOT NULL CHECK (length(value)>5);
 

CREATE TABLE mailing_list (
id SERIAL PRIMARY KEY, 
first_name contact_name, 
last_name contact_name,   
email VARCHAR NOT NULL,
CHECK (   length(first_name)  >5   AND length(last_name)>5  ));



 