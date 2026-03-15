create schema if not exists  pmhdb;

use pmhdb;
 
create table guest(
id INT(10) AUTO_INCREMENT PRIMARY KEY,
name VARCHAR(100) NOT NULL,
contact VARCHAR(50) NOT NULL,
check_in_date date not null,
check_in_time time not null,
check_out_date date not null,
check_out_time time not null,
adult_count INT(10),
minor_count INT(10),
meal_plan VARCHAR(50) NOT NULL,
duration_of_stay INT(10),
arrival_details VARCHAR(2000) NOT NULL
);

create table agency(
id  INT(10) AUTO_INCREMENT PRIMARY KEY,
agent_name VARCHAR(100) NOT NULL,
contact VARCHAR(50) NOT NULL,
email VARCHAR(50) NOT NULL,
agency_name VARCHAR(100) NOT NULL,
address VARCHAR(2000) NOT NULL,
gst VARCHAR(50) NOT NULL
);

 
create table booking(
id INT(10) AUTO_INCREMENT PRIMARY KEY,
created_on DATETIME not null ,
updated_on DATETIME not null ,
created_by VARCHAR(50) NOT NULL,
updated_by VARCHAR(50) NOT NULL,
unique_id VARCHAR(50) NOT NULL,
agency_id INT(10) NOT NULL,
guest_id INT(10) NOT NULL,
destination VARCHAR(100) NOT NULL,
hotel_name VARCHAR(100) NOT NULL,
hotel_address VARCHAR(100) NOT NULL,
is_deleted TINYINT(1) default 0, 
paid_amount INT(10) default 0.0,
FOREIGN KEY (agency_id) REFERENCES agency(id),
FOREIGN KEY (guest_id) REFERENCES guest(id)
);



create table rates(
id INT(10) AUTO_INCREMENT PRIMARY KEY,
type VARCHAR(50) NOT NULL,
grantee VARCHAR(50) NOT NULL,
price INT(10) not null,
gst INT(10),
other_tax INT(10),
booking_id INT(10) ,
unit INT(10) ,
FOREIGN KEY (booking_id) REFERENCES booking(id)
);

ALTER TABLE booking AUTO_INCREMENT=10001;