create DATABASE notepad;
USE notepad;

CREATE TABLE contain(
user_id INT PRIMARY KEY AUTO_iNCREMENT,
first_name VARCHAR(20),
last_name VARCHAR(20),
date_of_birth VARCHAR(20),
gender VARCHAR(20),
mobile_number VARCHAR(20),
otp_code VARCHAR(20),
pass_word VARCHAR(20),
date_time DATETIME DEFAULT NOW() );

SET SQL_SAFE_UPDATES=0;

INSERT INTO contain
( first_name,last_name,date_of_birth,gender,mobile_number,otp_code,pass_word)
VALUES
("Dhruv","Rajput","25 July 2005","Male","7599079211","90688","dhruv@123");

ALTER TABLE contain
DROP COLUMN otp_code;

DELETE FROM contain 
WHERE mobile_number ="7599079211";

SELECT *FROM contain;