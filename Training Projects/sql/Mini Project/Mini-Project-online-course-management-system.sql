


-- *** Home Assignment - 3 ***
-- *** Mini Project ***
-- *** Online Course Management System ***


create table student(
	student_id SERIAL PRIMARY KEY,
	full_name VARCHAR(50) NOT NULL,
	date_of_birth DATE,
	email VARCHAR(50) UNIQUE NOT NULL,
	phone VARCHAR(12),
    registration_date DATE DEFAULT CURRENT_DATE
);


CREATE TABLE category(
	category_id SERIAL PRIMARY KEY,
	category_name VARCHAR(50) UNIQUE NOT NULL
);



CREATE TABLE instructor(
	instructor_id SERIAL PRIMARY KEY,
	full_name VARCHAR(50) NOT NULL,
	email VARCHAR(50) UNIQUE NOT NULL,
	expertise VARCHAR(50),
	experience_years INT CHECK (experience_years >= 0)
);


CREATE TABLE course(
	course_id SERIAL PRIMARY KEY,
	title VARCHAR(50) NOT NULL,
	description TEXT,
	price DECIMAL(10,2) CHECK (price >= 0),
	duration_hours INT CHECK (duration_hours >= 0),
	category_id INT 
		NOT NULL
		REFERENCES category(category_id)
		ON DELETE SET NULL, 
	instructor_id INT
		NOT NULL
		REFERENCES instructor(instructor_id)
		ON DELETE SET NULL
);



CREATE TABLE assignment(
	assignment_id SERIAL PRIMARY KEY,
	title VARCHAR(50) NOT NULL,
	max_marks INT CHECK (max_marks > 0),
	due_date DATE DEFAULT CURRENT_DATE,
	course_id INT 
		NOT NULL
		REFERENCES course(course_id)
		ON DELETE CASCADE
);



CREATE TABLE enrollment(
	enrollment_id SERIAL PRIMARY KEY,
	enrollment_date DATE DEFAULT CURRENT_DATE,
	status VARCHAR(20) CHECK(status IN('active' , 'completed' , 'dropped')),
	course_id INT NOT NULL
		REFERENCES course(course_id)
		ON DELETE CASCADE,
	student_id INT NOT NULL
		REFERENCES student(student_id)
		ON DELETE CASCADE,
	 UNIQUE (student_id, course_id)
);


CREATE TABLE review(
	review_id SERIAL PRIMARY KEY,
	rating INT CHECK (rating BETWEEN 1 AND 5),
	comment TEXT,
	review_date DATE DEFAULT CURRENT_DATE,
	enrollment_id INT 
		NOT NULL
		REFERENCES enrollment(enrollment_id)
		ON DELETE CASCADE
);


CREATE TABLE payment(
	payment_id SERIAL PRIMARY KEY,
	payment_method VARCHAR(50) NOT NULL,
	amount DECIMAL(10,2) CHECK(amount >= 0),
	payment_date DATE DEFAULT CURRENT_DATE,
	transaction_reference VARCHAR(50),
	enrollment_id INT
		NOT NULL
		REFERENCES enrollment(enrollment_id)
		ON DELETE CASCADE
);


INSERT INTO Student (full_name, email, phone, date_of_birth, registration_date) VALUES
('Vrunda Chavda', 'vrunda.chavda@gmail.com', '9876543210', '2005-06-05', '2025-01-10'),
('Tulsi Chavda', 'tulsi.chavda@gmail.com', '9876543210', '2008-06-05', '2025-01-10'),
('Meera Shah', 'meera.shah@gmail.com', '9823456789', '1999-08-22', '2025-01-12'),
('Ami Trivedi', 'ami.trivedi@gmail.com', '9912345678', '2001-03-15', '2025-01-15'),
('Kavya Desai', 'kavya.desai@gmail.com', '9988776655', '2002-05-30', '2025-01-17'),
('Sneha Joshi', 'sneha.joshi@gmail.com', '9786543211', '2000-09-25', '2025-01-21'),
('Vishwa Solanki', 'vishwa.solanki@gmail.com', '9811122233', '2001-01-10', '2025-01-22'),
('Dhruvi Patel', 'dhruvi.patel@gmail.com', '9822003344', '1999-11-18', '2025-01-25'),
('Nisha Bhatt', 'nisha.bhatt@gmail.com', '9844556677', '2002-02-28', '2025-01-27'),
('Krupa Rana', 'krupa.rana@gmail.com', '9888877766', '2003-04-05', '2025-01-29');

SELECT * FROM student;


INSERT INTO category (category_name) VALUES
('Programming'),
('Web Development'),
('Data Science'),
('Machine Learning'),
('Cloud Computing'),
('Database Systems'),
('Mobile Development'),
('UI/UX Design'),
('Cyber Security'),
('DevOps');


SELECT * FROM category;


INSERT INTO instructor (full_name, email, expertise, experience_years) VALUES
('Pooja Nair', 'pooja.nair@edu.com', 'Python Development', 5),
('Snehal Deshmukh', 'snehal.deshmukh@edu.com', 'Database Systems', 10),
('Neha Joshi', 'neha.joshi@edu.com', 'Machine Learning', 7),
('Ankita Shah', 'ankita.shah@edu.com', 'Mobile Development', 4),
('Amrita Rao', 'amrita.rao@edu.com', 'UI/UX Design', 5),
('Chetana Patel', 'chetana.patel@edu.com', 'C++ Programming', 6),
('Rina Gupta', 'rina.gupta@edu.com', 'Data Science', 8);


SELECT * FROM instructor;

INSERT INTO course (title, description, price, duration_hours, category_id, instructor_id) VALUES
('Java Fundamentals', 'Basic concepts of Java', 4999, 40, 1, 1),
('Python for Beginners', 'Learn Python from scratch', 3999, 35, 1, 2),
('Full Stack Web Dev', 'Frontend + Backend complete training', 6999, 60, 2, 3),
('SQL Mastery', 'Learn relational databases and queries', 2999, 25, 6, 4),
('AWS Essentials', 'Introduction to cloud computing on AWS', 5999, 45, 5, 5),
('Machine Learning 101', 'Supervised and unsupervised learning', 6999, 55, 4, 6),
('Android Development', 'Build mobile apps using Android Studio', 5499, 50, 7, 7),
('UI/UX Fundamentals', 'Design modern interfaces and prototypes', 3999, 30, 8, 6),
('C++ Programming', 'Learn data structures using C++', 3499, 40, 1, 5),
('Data Science Bootcamp', 'End-to-end data science training', 8999, 70, 3, 1);

SELECT * FROM course;


INSERT INTO assignment (title, max_marks, due_date, course_id) VALUES
('Variables and Loops', 100, '2025-02-10', 1),
('Functions Practice', 80, '2025-02-15', 2),
('Frontend Project', 100, '2025-02-20', 3),
('SQL Joins Quiz', 50, '2025-02-22', 4),
('Cloud Setup Task', 100, '2025-02-25', 5),
('Linear Regression', 100, '2025-02-28', 6),
('Build an App UI', 80, '2025-03-02', 7),
('Wireframe Design', 70, '2025-03-03', 5),
('OOP Concepts', 100, '2025-03-05', 7),
('Data Cleaning Task', 100, '2025-03-10', 8);


SELECT * FROM assignment;

INSERT INTO enrollment (student_id, course_id, enrollment_date, status) VALUES
(1, 1, '2025-01-15', 'active'),
(1, 3, '2025-01-21', 'active'),
(1, 5, '2025-01-25', 'completed'),
(2, 2, '2025-01-16', 'completed'),
(3, 3, '2025-01-17', 'active'),
(4, 4, '2025-01-18', 'active'),
(5, 5, '2025-01-19', 'dropped'),
(5, 4, '2025-01-09', 'active'),
(6, 6, '2025-01-20', 'active'),
(6, 1, '2025-01-12', 'active'),
(6, 8, '2025-01-20', 'dropped'),
(6, 2, '2025-01-22', 'active'),
(7, 7, '2025-01-21', 'completed'),
(8, 8, '2025-01-22', 'active'),
(9, 9, '2025-01-23', 'active'),
(10, 10, '2025-01-24', 'completed'),
(10, 1, '2025-01-20', 'active');


SELECT * FROM enrollment;

INSERT INTO payment (enrollment_id, amount, payment_date, payment_method, transaction_reference) VALUES
(1, 4999, '2025-01-16', 'UPI', 'TXN1001'),
(2, 3999, '2025-01-17', 'Credit Card', 'TXN1002'),
(3, 6999, '2025-01-18', 'Debit Card', 'TXN1003'),
(4, 2999, '2025-01-19', 'NetBanking', 'TXN1004'),
(5, 5999, '2025-01-20', 'UPI', 'TXN1005'),
(6, 6999, '2025-01-21', 'Credit Card', 'TXN1006'),
(7, 5499, '2025-01-22', 'Debit Card', 'TXN1007'),
(8, 3999, '2025-01-23', 'UPI', 'TXN1008'),
(9, 3499, '2025-01-24', 'NetBanking', 'TXN1009'),
(10, 8999, '2025-01-25', 'Credit Card', 'TXN1010');

SELECT * FROM payment;


INSERT INTO review (enrollment_id, rating, comment, review_date) VALUES
(1, 5, 'Excellent introduction to Java!', '2025-02-01'),
(2, 4, 'Good explanation, needs more exercises.', '2025-02-03'),
(3, 5, 'Loved the project-based learning.', '2025-02-04'),
(4, 3, 'Decent SQL content.', '2025-02-05'),
(5, 4, 'Great for beginners in AWS.', '2025-02-06'),
(6, 5, 'Perfect for ML fundamentals.', '2025-02-07'),
(7, 4, 'Nice Android examples.', '2025-02-08'),
(8, 5, 'Very practical design principles.', '2025-02-09'),
(9, 4, 'C++ topics explained well.', '2025-02-10'),
(10, 5, 'Comprehensive data science course.', '2025-02-11');

SELECT * FROM review;


-- Queries ==>


--1. Total revenue per course

SELECT course_id , title, sum(amount) AS total_revenue
from course
join enrollment using (course_id)
join payment using (enrollment_id)
group by course_id
order by total_revenue desc;


--2. Students per category

SELECT category_id , category_name, count(DISTINCT student_id) AS total_students
from category
join course using (category_id)
join enrollment using (course_id)
join student using (student_id)
group by category_id  ,category_name
order by total_students desc;


--3. Instructor course count

select instructor_id , full_name , count(course_id) AS total_courses
from instructor
join course using(instructor_id)
group by instructor_id
order by total_courses desc;



--4. Courses with highest rating

select 
	course_id , 
	title ,
	MAX(rating) AS total_rating
from course 
join enrollment using (course_id)
join review using (enrollment_id)
group by course_id
order by total_rating desc  ---course_id
FETCH FIRST 1 ROW WITH TIES;


select 
	course_id , 
	title ,
	SUM(rating) AS total_rating
from course 
join enrollment using (course_id)
join review using (enrollment_id)
group by course_id
order by total_rating desc
FETCH FIRST 1 ROW WITH TIES;

-- 4. To find courses with the highest average rating

SELECT 
    course_id, 
    title, 
    ROUND(AVG(rating), 2) AS avg_rating
FROM course 
JOIN enrollment USING (course_id)
JOIN review USING (enrollment_id)
GROUP BY course_id, title
ORDER BY avg_rating DESC
FETCH FIRST 1 ROW WITH TIES;
--LIMIT 1;

-- 5. Students enrolled in more than 2 courses

select student_id , full_name , count(course_id) AS total_courses
from student
join enrollment using(student_id)
join course using(course_id)
group by student_id
having count(course_id) > 2
order by total_courses;





