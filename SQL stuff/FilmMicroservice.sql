create database FilmMicroservice;
use FilmMicroservice;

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
    image3 varchar(500)
);

create table ActorFilm (
	idActorFilm int primary key auto_increment,
    idActor int,
    idFilm int, 
    role varchar(50)
);