CREATE DATABASE hibernate_db;

USE hibernate_db;

create table employee_details
(
	employee_id int auto_increment primary key,
    employee_name varchar(50) not null,
    salary double not null
);

desc employee_details;
INSERT INTO employee_details(employee_name, salary)
VALUES('ISHWAR',150000);

INSERT INTO employee_details(employee_name, salary)
VALUES('PANKAJ',150000);

select * from employee_details;

select * from employee_details
WHERE employee_id = 1;


create table Login_details
(
	login_id varchar(50) primary key,    
    password varchar(50) not null,
    invalid_login_count int,
    max_invalid_login_count int,
    status_cd  varchar(10) not null
    
);

INSERT INTO Login_details VALUES('102','ABC@123',0,3,'active');

SELECT * FROM Login_details;


USE hibernate_db;

CREATE TABLE ADDRESS_DETAILS
(
	ADDRESS_ID INT auto_increment primary KEY,
    CITY VARCHAR(50) NOT NULL,
    PIN_CODE VARCHAR(10) NOT NULL
);

CREATE TABLE USER_DETAILS
(
	USER_ID INT auto_increment primary KEY,
    NAME VARCHAR(50) NOT NULL,
    ADDRESS_ID INT,
    constraint ADDRESS_ID_FK foreign key(ADDRESS_ID) references ADDRESS_DETAILS(ADDRESS_ID)    
);

INSERT INTO ADDRESS_DETAILS(CITY,PIN_CODE) VALUES ('MUMBAI','400001');
INSERT INTO ADDRESS_DETAILS(CITY,PIN_CODE) VALUES ('THANE','421356');

SELECT * FROM ADDRESS_DETAILS;

INSERT INTO USER_DETAILS(NAME,ADDRESS_ID) VALUES ('ISHWAR',1);
INSERT INTO USER_DETAILS(NAME,ADDRESS_ID) VALUES ('SEEMA',2);
INSERT INTO USER_DETAILS(NAME,ADDRESS_ID) VALUES ('MENA',2);

SELECT * FROM USER_DETAILS;

SELECT * FROM ADDRESS_DETAILS;
SELECT * FROM USER_DETAILS;


create table DEPARTMENT_details
(
	DEPARTMENT_id int auto_increment primary key,
    DEPARTMENT_name varchar(50) not null    
);

create table employee_details_NEW
(
	employee_id int auto_increment primary key,
    employee_name varchar(50) not null,
    salary double not null,
    department_id int,
    constraint department_id_fk foreign key(department_id) references DEPARTMENT_details(department_id)   
);


SELECT * FROM DEPARTMENT_details;

INSERT INTO DEPARTMENT_details(DEPARTMENT_name) VALUES('IT');
INSERT INTO DEPARTMENT_details(DEPARTMENT_name) VALUES('SALES');


SELECT * FROM employee_details_NEW;
INSERT INTO employee_details_NEW(employee_name, salary,department_id) VALUES('ISHWAR',150000,1);
INSERT INTO employee_details_NEW(employee_name, salary,department_id) VALUES('PANKAJ',150000,1);

INSERT INTO employee_details_NEW(employee_name, salary,department_id) VALUES('SALES_EMP',150000,2);

SELECT * FROM employee_details_NEW;

SELECT * FROM DEPARTMENT_details;

SELECT * FROM employee_details;

create table PRODUCT_DETAILS
(
	PRODUCT_ID int auto_increment primary key,
    PRODUCT_name varchar(50) not null,
    PRICE double not null    
);

INSERT INTO PRODUCT_DETAILS(PRODUCT_name,PRICE) VALUES ('Laptop',50000);
INSERT INTO PRODUCT_DETAILS(PRODUCT_name,PRICE) VALUES ('Monitor',15000);

SELECT * FROM PRODUCT_DETAILS;
