create database MovieProduction;
use MovieProduction;

create table Users (
	idUser int primary key auto_increment,
    name varchar(50),
    email varchar(50) unique,
    phoneNumber varchar(50) unique,
    password varchar(50),
    userType enum('EMPLOYEE', 'MANAGER', 'ADMIN')
);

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

create table Film (
	idFilm int primary key auto_increment,
    title varchar(100),
    releaseDate date,
    movieType enum('artistic', 'serial'),
    category enum('romance', 'drama', 'action', 'thriller', 'comedy', 'mystery'),
    idRegizor int,
    idScenarist int,
    idProducer int,
    image1 varchar(500),
    image2 varchar(500),
    image3 varchar(500),
    foreign key (idRegizor) references Regizor(idRegizor),
    foreign key (idScenarist) references Scenarist(idScenarist),
    foreign key (idProducer) references Producer(idProducer)
);

create table ActorFilm (
	idActorFilm int primary key auto_increment,
    idActor int,
    idFilm int, 
    role varchar(50),
    foreign key (idActor) references Actor(idActor),
    foreign key (idFilm) references Film(idFilm)
);