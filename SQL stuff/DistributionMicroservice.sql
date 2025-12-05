create database DistributionMicroservice;
use DistributionMicroservice;

create table Actor (
    idActor int primary key auto_increment,
    name varchar(50),
    birthDate date,
    nationality varchar(100),
    image varchar(500)
);

create table Regizor (
    idRegizor int primary key auto_increment,
    name varchar(50),
    birthDate date,
    nationality varchar(100),
    image varchar(500)
);

create table Scenarist (
    idScenarist int primary key auto_increment,
    name varchar(50),
    birthDate date,
    nationality varchar(100),
    image varchar(500)
);

create table Producer (
	idProducer int primary key auto_increment,
    name varchar(50),
    email varchar(50) unique
);