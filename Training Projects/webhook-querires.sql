select * from temp_table;


INSERT INTO temp_table 
VALUES (1, 'A', ARRAY[10, 20, 30]);

INSERT INTO temp_table (agency_id, web_hook, case_type_ids)
VALUES (2, 'B', ARRAY[10, 20, 30]);

SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END
FROM temp_table t
WHERE t.agency_id = 1
AND t.web_hook = 'A'
AND 10 = ANY( t.case_type_ids)
