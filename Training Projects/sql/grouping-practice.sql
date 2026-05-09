-- CREATE TABLE sales (
-- brand VARCHAR NOT NULL,
-- segment VARCHAR NOT NULL,
-- quantity INT NOT NULL,
-- PRIMARY KEY (brand, segment)
-- );

-- INSERT INTO sales (brand, segment, quantity)
-- VALUES
-- ('ABC', 'Premium', 100),
-- ('ABC', 'Basic', 200),
-- ('XYZ', 'Premium', 100),
-- ('XYZ', 'Basic', 300)
-- RETURNING *;


SELECT
brand,
segment,
SUM (quantity)
FROM
sales
GROUP BY
brand,
segment

UNION ALL

SELECT
brand,
NULL,
SUM (quantity)
FROM
sales
GROUP BY
brand

UNION ALL

SELECT
NULL,
segment,
SUM (quantity)
FROM
sales
GROUP BY
segment

UNION ALL

SELECT
NULL,
NULL,
SUM (quantity)
FROM
sales;


--grouping sets

select brand , segment , sum(quantity)
from sales
group by
	grouping sets(
	(brand , segment),
	(brand),
	(segment)
	);

	
--cube 

select brand , segment , sum(quantity)
from sales
group by
	CUBE (brand , segment);


select brand , segment , sum(quantity)
from sales
group by
	CUBE (brand , segment)
	having brand is null
	AND segment is null;


--rollup

select brand , segment , sum(quantity)
from sales
group by
	rollup(brand , segment)
	order by brand , segment;	