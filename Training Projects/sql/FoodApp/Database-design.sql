
--------------- Online Food Ordering App----------------------------

--------> Role 
CREATE SEQUENCE role_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE role (
    role_id INT PRIMARY KEY DEFAULT nextval('role_seq'),
    role_name VARCHAR(50) NOT NULL UNIQUE
);

----------------------------------------------
--------> category

CREATE SEQUENCE category_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE category (
    category_id INT PRIMARY KEY DEFAULT nextval('category_seq'),
    category_name VARCHAR(100) NOT NULL UNIQUE
);


-------> User

CREATE SEQUENCE user_seq START WITH 1000 INCREMENT BY 1;

CREATE TABLE users (
    user_id INT PRIMARY KEY DEFAULT nextval('user_seq'),
    name VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    role_id INT NOT NULL,
    
    CONSTRAINT fk_user_role
    FOREIGN KEY (role_id)
    REFERENCES role(role_id)
);



-----------> Admin

CREATE TABLE admin (
    user_id INT PRIMARY KEY,
    admin_level INT NOT NULL CHECK(admin_level >= 1),

    CONSTRAINT fk_admin_user
    FOREIGN KEY (user_id)
    REFERENCES users(user_id)
    ON DELETE CASCADE
);


------> customer

CREATE TABLE customer (
    user_id INT PRIMARY KEY,
    phone_number VARCHAR(15) NOT NULL UNIQUE,

    CONSTRAINT fk_customer_user
    FOREIGN KEY (user_id)
    REFERENCES users(user_id)
    ON DELETE CASCADE
);


----------> Delivery Agent

CREATE TABLE delivery_agent (
    user_id INT PRIMARY KEY,
    phone_number VARCHAR(15) NOT NULL UNIQUE,
    vehicle_number VARCHAR(20) NOT NULL UNIQUE,
    is_available BOOLEAN DEFAULT TRUE,
    earnings DECIMAL(10,2) DEFAULT 0 CHECK(earnings >= 0),

    CONSTRAINT fk_delivery_user
    FOREIGN KEY (user_id)
    REFERENCES users(user_id)
    ON DELETE CASCADE
);



------> Address

CREATE SEQUENCE address_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE address (
    address_id INT PRIMARY KEY DEFAULT nextval('address_seq'),
    user_id INT NOT NULL,
    street VARCHAR(200) NOT NULL,
    area VARCHAR(150) NOT NULL,
    city VARCHAR(100) NOT NULL,
    pincode VARCHAR(10) NOT NULL,

    CONSTRAINT fk_address_user
    FOREIGN KEY (user_id)
    REFERENCES users(user_id)
    ON DELETE CASCADE
);


--------> Food Item 

CREATE SEQUENCE food_item_seq START WITH 100 INCREMENT BY 1;

CREATE TABLE food_item (
    food_item_id INT PRIMARY KEY DEFAULT nextval('food_item_seq'),
    name VARCHAR(150) NOT NULL,
    price DECIMAL(10,2) NOT NULL CHECK(price > 0),
    category_id INT NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,

    CONSTRAINT fk_menu_category
    FOREIGN KEY (category_id)
    REFERENCES category(category_id)
);




-------> Cart

CREATE SEQUENCE cart_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE cart (
    cart_id INT PRIMARY KEY DEFAULT nextval('cart_seq'),
    customer_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_cart_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(user_id)
);


--------> Cart Item

CREATE SEQUENCE cart_item_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE cart_items (
    cart_item_id INT PRIMARY KEY DEFAULT nextval('cart_item_seq'),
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



-------> Discount

CREATE SEQUENCE discount_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE discount (
    discount_id INT PRIMARY KEY DEFAULT nextval('discount_seq'),
    discount_name VARCHAR(100) NOT NULL,
    discount_type VARCHAR(50) NOT NULL,
    discount_value DECIMAL(10,2) NOT NULL CHECK(discount_value > 0),
    min_order_amount DECIMAL(10,2),
    max_discount_amount DECIMAL(10,2),
    valid_from DATE,
    valid_to DATE,
    is_active BOOLEAN DEFAULT TRUE
);


-----> Orders

CREATE SEQUENCE order_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE orders (
    order_id INT PRIMARY KEY DEFAULT nextval('order_seq'),
    customer_id INT NOT NULL,
    discount_id INT,
    total_amount DECIMAL(10,2) NOT NULL,
    discount_amount DECIMAL(10,2) DEFAULT 0,
    final_amount DECIMAL(10,2) NOT NULL,
    order_status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_orders_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(user_id),

    CONSTRAINT fk_orders_discount
    FOREIGN KEY (discount_id)
    REFERENCES discount(discount_id)
);


-------> order items

CREATE SEQUENCE order_item_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY DEFAULT nextval('order_item_seq'),
    order_id INT NOT NULL,
    food_item_id INT NOT NULL,
    quantity INT NOT NULL CHECK(quantity > 0),
    price DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_order_items_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id)
    ON DELETE CASCADE,

    CONSTRAINT fk_order_items_menu
    FOREIGN KEY (food_item_id)
    REFERENCES food_item(food_item_id)
);


-------> Payment

CREATE SEQUENCE payment_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE payment (
    payment_id INT PRIMARY KEY DEFAULT nextval('payment_seq'),
    order_id INT NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    payment_status VARCHAR(50) NOT NULL,
    paid_at TIMESTAMP,

    CONSTRAINT fk_payment_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id)
);



---------> Transaction

CREATE SEQUENCE transaction_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE transaction (
    transaction_id INT PRIMARY KEY DEFAULT nextval('transaction_seq'),
    payment_id INT NOT NULL,
    transaction_reference VARCHAR(150) NOT NULL UNIQUE,

    CONSTRAINT fk_transaction_payment
    FOREIGN KEY (payment_id)
    REFERENCES payment(payment_id)
);


---------> order status history


CREATE SEQUENCE order_status_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE order_status_history (
    history_id INT PRIMARY KEY DEFAULT nextval('order_status_seq'),
    order_id INT NOT NULL,
    status VARCHAR(50) NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_status_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id)
    ON DELETE CASCADE
);


--------> Delivery assignmnet

CREATE SEQUENCE delivery_assignment_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE delivery_assignment (
    assignment_id INT PRIMARY KEY DEFAULT nextval('delivery_assignment_seq'),
    order_id INT NOT NULL,
    delivery_agent_id INT NOT NULL,
    assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_delivery_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id),

    CONSTRAINT fk_delivery_agent
    FOREIGN KEY (delivery_agent_id)
    REFERENCES delivery_agent(user_id)
);


-----  **** Indexes **** 

CREATE INDEX idx_menu_category
ON food_item(category_id);

CREATE INDEX idx_orders_customer
ON orders(customer_id);

CREATE INDEX idx_orders_created
ON orders(created_at);

CREATE INDEX idx_cart_customer
ON cart(customer_id);

CREATE INDEX idx_order_items_order
ON order_items(order_id);

CREATE INDEX idx_cart_items_cart
ON cart_items(cart_id);


