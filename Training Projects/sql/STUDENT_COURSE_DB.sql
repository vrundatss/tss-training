
CREATE TABLE address (
    address_id SERIAL PRIMARY KEY,
    city VARCHAR NOT NULL,
    state VARCHAR NOT NULL,
    pincode VARCHAR(10) NOT NULL
);

INSERT INTO address (city, state, pincode) VALUES
('Mumbai', 'Maharashtra', '400001'),
('Delhi', 'Delhi', '110001'),
('Bengaluru', 'Karnataka', '560001'),
('Chennai', 'Tamil Nadu', '600001'),
('Kolkata', 'West Bengal', '700001'),
('Pune', 'Maharashtra', '411001'),
('Ahmedabad', 'Gujarat', '380001');

CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    roll_number INT UNIQUE NOT NULL,
    name VARCHAR NOT NULL,
    age INT CHECK (age > 0),
    address_id INT,
    CONSTRAINT fk_address FOREIGN KEY (address_id) REFERENCES address(address_id) ON DELETE SET NULL
);

INSERT INTO students (roll_number, name, age, address_id) VALUES
(101, 'Aarav Patel', 20, 1),
(102, 'Riya Sharma', 19, 2),
(103, 'Karan Mehta', 21, 3),
(104, 'Sneha Iyer', 22, 4);



CREATE TABLE course (
    course_id SERIAL PRIMARY KEY,
    course_name VARCHAR NOT NULL,
    fees numeric(10, 2) NOT NULL 
);

INSERT INTO course (course_name, fees) VALUES
('Computer Science', 75000.00),
('Mechanical Engineering', 65000.00),
('Business Administration', 80000.00);


CREATE TABLE enrollment (
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    CONSTRAINT fk_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    CONSTRAINT fk_course FOREIGN KEY (course_id) REFERENCES course(course_id) ON DELETE CASCADE
);


ALTER TABLE enrollment ADD COLUMN fees_paid NUMERIC(10, 2) DEFAULT 0.00;

ALTER TABLE course ADD CONSTRAINT constraint_name CHECK (fees > 0);

select * from students;

select * from course;

select * from address;

select * from enrollment;



