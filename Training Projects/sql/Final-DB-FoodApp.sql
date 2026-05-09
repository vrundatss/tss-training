

--- *** Final Food App DB ***

----------------------------------------
CREATE SEQUENCE admin_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE admin (
    admin_id INT PRIMARY KEY DEFAULT nextval('admin_seq'),
    name VARCHAR(100) NOT NULL,
    username VARCHAR(50) UNIQUE,
    password VARCHAR(255),
	email VARCHAR(150) UNIQUE,
    admin_level VARCHAR(20)
);

insert into admin (name , username , password ,email, admin_level) 
 values('Admin' , 'admin' , 'admin', 'admin@gmail.com' , 'Owner');

select * from admin;


CREATE SEQUENCE customer_seq START WITH 100 INCREMENT BY 1;

CREATE TABLE customer (
    customer_id INT PRIMARY KEY DEFAULT nextval('customer_seq'),
    name VARCHAR(100) CHECK(length(name) > 0),
    username VARCHAR(50) UNIQUE CHECK(length(username) >= 4),
    password VARCHAR(255) CHECK(length(password) >= 8),
    email VARCHAR(150) UNIQUE CHECK(length(email) > 0),
    phone_number VARCHAR(15) UNIQUE CHECK(length(phone_number) >= 10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE SEQUENCE delivery_agent_seq START WITH 1000 INCREMENT BY 1;

CREATE TABLE delivery_agent (
    delivery_agent_id INT PRIMARY KEY DEFAULT nextval('delivery_agent_seq'),

    name VARCHAR(50) CHECK(length(name) > 0),
    username VARCHAR(50) UNIQUE CHECK(length(username) >= 4),
    password VARCHAR(20) CHECK(length(password) >= 8),
    email VARCHAR(100) UNIQUE CHECK(length(email) > 0),
    phone_number VARCHAR(15) UNIQUE CHECK(length(phone_number) >= 10),
    vehicle_number VARCHAR(20) CHECK(length(vehicle_number) > 0),
    is_available BOOLEAN DEFAULT TRUE,
    earnings NUMERIC(10,2) DEFAULT 0 CHECK(earnings >= 0),
    delivery_count INT DEFAULT 0
);

---------------------------------------

----> category

CREATE TABLE category (
    category_id SERIAL PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE
);


---> address
CREATE TABLE address ( 
    address_id SERIAL PRIMARY KEY,
	flat_number VARCHAR(150) NOT NULL,
    area VARCHAR(150) NOT NULL,
    city VARCHAR(100) NOT NULL,
    pincode VARCHAR(10) NOT NULL,
	customer_id INT NOT NULL,   ---- customer to address , one to many
 
    CONSTRAINT fk_address_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(customer_id),

	UNIQUE(customer_id, flat_number, area, city, pincode)
);


-------> Cart
CREATE TABLE cart (
    cart_id SERIAL PRIMARY KEY,
    customer_id INT NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_cart_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(customer_id)
	ON DELETE CASCADE
);

--------> Cart Item

CREATE TABLE cart_items (
    cart_item_id SERIAL PRIMARY KEY ,
    cart_id INT NOT NULL,
    food_item_id INT NOT NULL,
    quantity INT NOT NULL CHECK(quantity > 0),

    CONSTRAINT fk_cart_items_cart
    FOREIGN KEY (cart_id)
    REFERENCES cart(cart_id)
    ON DELETE CASCADE,

    CONSTRAINT fk_cart_items_menu
    FOREIGN KEY (food_item_id)
    REFERENCES food_item(food_item_id),

    CONSTRAINT uq_cart_item UNIQUE(cart_id, food_item_id)
);


--------> Food Item 

CREATE TABLE food_item (
    food_item_id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    price NUMERIC(10,2) NOT NULL CHECK(price > 0),
    category_id INT NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,

    CONSTRAINT fk_menu_category
    FOREIGN KEY (category_id)
    REFERENCES category(category_id)
);

-------> Discount
CREATE TABLE discount (
    discount_id SERIAL PRIMARY KEY,
    discount_name VARCHAR(100) NOT NULL,
    discount_type VARCHAR(50) NOT NULL CHECK (discount_type IN ('FLAT','PERCENTAGE')),  --- for type like flat or per%
    discount_value NUMERIC(10,2) NOT NULL CHECK(discount_value > 0),
    min_order_amount NUMERIC(10,2),    --- for amount like >300
    -- max_discount_amount NUMERIC(10,2),  --- to provide this much  max amount like max 100 rs. when discount is large
    valid_from DATE,
    valid_to DATE,
    is_active BOOLEAN DEFAULT TRUE
);


-----> Orders

CREATE TABLE orders (
    order_id SERIAL PRIMARY KEY,
    customer_id INT NOT NULL,
	delivery_agent_id INT,
	delivery_address_id INT NOT NULL,
    total_amount NUMERIC(10,2) NOT NULL,
    final_amount NUMERIC(10,2) NOT NULL,
    order_status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_orders_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(customer_id),

	CONSTRAINT fk_orders_delivery_agent
    FOREIGN KEY (delivery_agent_id)
    REFERENCES delivery_agent(delivery_agent_id),

	CONSTRAINT fk_delivery_address
	FOREIGN KEY (delivery_address_id)
	REFERENCES address(address_id),

	CHECK (order_status IN
	('PLACED','ASSIGNED','OUT_FOR_DELIVERY','DELIVERED','CANCELLED'))
);


-------> order items

CREATE TABLE order_items (
    order_item_id SERIAL PRIMARY KEY,
    order_id INT NOT NULL,
    food_item_id INT NOT NULL,
	quantity INT NOT NULL CHECK(quantity > 0),
    price numeric(10,2) NOT NULL,   

    CONSTRAINT fk_order_items_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id)
    ON DELETE CASCADE,

    CONSTRAINT fk_order_items_menu
    FOREIGN KEY (food_item_id)
    REFERENCES food_item(food_item_id)
);


-------> Payment

CREATE TABLE payment (
    payment_id SERIAL PRIMARY KEY,
    order_id INT NOT NULL unique,
	amount NUMERIC(10,2) NOT NULL CHECK (amount > 0),
    payment_method VARCHAR(50) NOT NULL,
    payment_status VARCHAR(50) NOT NULL,
    paid_at TIMESTAMP,
	transaction_reference VARCHAR(150) NOT NULL UNIQUE,

    CONSTRAINT fk_payment_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id)
	ON DELETE CASCADE,

	CHECK (payment_status IN ('PENDING','SUCCESS','FAILED'))
);

---------> order status history

-- CREATE TABLE order_status_history (
--     history_id SERIAL PRIMARY KEY ,
--     order_id INT NOT NULL,
--     status VARCHAR(50) NOT NULL,
--     updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

--     CONSTRAINT fk_status_order
--     FOREIGN KEY (order_id)
--     REFERENCES orders(order_id)
--     ON DELETE CASCADE
-- );


-- --- notification

-- CREATE TABLE notification (
--     notification_id SERIAL PRIMARY KEY,
--     customer_id INT,
--     delivery_agent_id INT,
--     order_id INT, 
--     title VARCHAR(150) NOT NULL,
--     message TEXT NOT NULL,
--     is_read BOOLEAN DEFAULT FALSE,
--     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

--     CONSTRAINT fk_notification_customer
--     FOREIGN KEY (customer_id)
--     REFERENCES customer(customer_id)
--     ON DELETE CASCADE,

--     CONSTRAINT fk_notification_delivery_agent
--     FOREIGN KEY (delivery_agent_id)
--     REFERENCES delivery_agent(delivery_agent_id)
--     ON DELETE CASCADE,

--     CONSTRAINT fk_notification_order
--     FOREIGN KEY (order_id)
--     REFERENCES orders(order_id)
--     ON DELETE CASCADE,

--     -- This ensures a notification belongs to EITHER a customer OR an agent, but not both or neither.
--     CHECK (
--         (customer_id IS NOT NULL AND delivery_agent_id IS NULL) OR 
--         (customer_id IS NULL AND delivery_agent_id IS NOT NULL)
--     )
-- );


-- Customer 1 —— N Address
-- Customer 1 —— 1 Cart
-- Cart 1 —— N CartItems
-- FoodItem 1 —— N CartItems
-- Category 1 —— N FoodItems

-- Customer 1 —— N Orders
-- Address 1 —— N Orders
-- DeliveryAgent 1 —— N Orders
-- Discount 1 —— N Orders

-- Orders 1 —— N OrderItems
-- FoodItem 1 —— N OrderItems

-- Orders 1 —— 1 Payment

-- Orders 1 —— N OrderStatusHistory


-- DROP SCHEMA public CASCADE;
-- CREATE SCHEMA public;


INSERT INTO orders (
    customer_id,
    delivery_agent_id,
    delivery_address_id,
    total_amount,
    final_amount,
    order_status
) VALUES 
(106, 1002, 8, 1300.00, 1200.00, 'PLACED');

(101, 1000, 6, 500.00, 450.00, 'PLACED'),

(104, 1002, 7, 800.00, 800.00, 'DELIVERED');


-- 1. Flat ₹100 OFF on orders above ₹300
INSERT INTO discount 
(discount_name, discount_type, discount_value, min_order_amount, valid_from, valid_to, is_active)
VALUES
('Flat 50 OFF', 'FLAT', 100, 300, CURRENT_DATE, CURRENT_DATE + INTERVAL '30 days', TRUE);


-- 2. 10% OFF on orders above ₹500
INSERT INTO discount 
(discount_name, discount_type, discount_value, min_order_amount, valid_from, valid_to, is_active)
VALUES
('10% OFF', 'PERCENTAGE', 10, 500, CURRENT_DATE, CURRENT_DATE + INTERVAL '30 days', TRUE);


-- 3. 20% OFF on orders above ₹1000
INSERT INTO discount 
(discount_name, discount_type, discount_value, min_order_amount, valid_from, valid_to, is_active)
VALUES
('20% OFF', 'PERCENTAGE', 20, 1000, CURRENT_DATE, CURRENT_DATE + INTERVAL '15 days', TRUE);
