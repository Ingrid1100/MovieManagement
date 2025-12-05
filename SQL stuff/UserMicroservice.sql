create database UserMicroService;
use UserMicroService;

create table Users (
	idUser int primary key auto_increment,
    name varchar(50),
    email varchar(50) unique,
    phoneNumber varchar(50) unique,
    password varchar(50),
    userType enum('EMPLOYEE', 'MANAGER', 'ADMIN')
);