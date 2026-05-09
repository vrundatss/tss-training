


select * from customer;
select * from address;


select * from delivery_agent;

select * from category;

select * from orders;

select * from admin;


select * from food_item;

select * from cart;

select * from cart_items;

select * from orders;

select * from discount;

select * from order_items;

select * from payment;

SELECT * FROM orders WHERE customer_id = 1 ORDER BY created_at DESC


UPDATE delivery_agent SET earnings = earnings + 300 , delivery_count = delivery_count + 1 WHERE delivery_agent_id = 1002;
