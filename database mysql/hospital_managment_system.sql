create database hospital_managment_system;
use hospital_managment_system;
create table login(ID varchar(20),PW varchar(20));  
select * from login;
insert into login value("iqra","1234");



create table patient_info(ID varchar(20), Number varchar(13),Name varchar(20), Gender varchar(20),Patient_disease varchar(20), Room_Number varchar(20), Time varchar(100),Deposite varchar(20));

select * from patient_info;
create table Room(room_no varchar(20), Availability varchar(20), Price varchar(20), Room_Type varchar(100));

insert into Room values("100","Available","500","G Bed 1");
insert into Room values("101","Available","500","G Bed 2");
insert into Room values("102","Available","500","G Bed 3");
insert into Room values("103","Available","500","G Bed 4");
insert into Room values("200","Available","1500","Private Room");
insert into Room values("201","Available","1500","Private Room");
insert into Room values("202","Available","1500","Private Room");
insert into Room values("203","Available","1500","Private Room");
insert into Room values("300","Available","3500","ICU Bed 1");
insert into Room values("301","Available","3500","ICU Bed 2");
insert into Room values("302","Available","3500","ICU Bed 3");
insert into Room values("303","Available","3500","ICU Bed 4");
insert into Room values("304","Available","3500","ICU Bed 5");
insert into Room values("305","Available","3500","ICU Bed 6");
select * from Room;

create table department(Department varchar(20), Phone_no varchar(20));
select * from department;

insert into department values("Operation Theater", 9231123349111);
INSERT INTO department VALUES ("Emergency", 9231123349112);
INSERT INTO department VALUES ("OPD Department", 9231123349113);
INSERT INTO department VALUES ("Radiology", 9231123349114);
INSERT INTO department VALUES ("ICU Department", 9231123349115);
INSERT INTO department VALUES ("Pharmacy", 9231123349116);
INSERT INTO department VALUES ("Pediatrics", 9231123349117);
INSERT INTO department VALUES ("Cardiology", 9231123349118);
INSERT INTO department VALUES ("Laboratory", 9231123349119);
INSERT INTO department VALUES ("Orthopedics", 9231123349120);

create table EMP_INFO(Name varchar(20), Age varchar(20), Phone_no varchar(20), salary varchar(100), Gmail varchar(20), ID_number varchar(100));
select * from EMP_INFO;
SET SQL_SAFE_UPDATES = 0;
DELETE FROM Room;
DELETE FROM login;
DELETE FROM patient_info;
delete from department;
ALTER TABLE patient_info RENAME COLUMN ID TO ID_Type;
SET SQL_SAFE_UPDATES = 1;

