-- MySQL dump 10.13  Distrib 8.0.34, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: filmmicroservice
-- ------------------------------------------------------
-- Server version	8.0.34

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `film`
--

DROP TABLE IF EXISTS `film`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `film` (
  `idFilm` int NOT NULL AUTO_INCREMENT,
  `title` varchar(100) DEFAULT NULL,
  `releaseDate` date DEFAULT NULL,
  `movieType` enum('artistic','serial') DEFAULT NULL,
  `category` enum('romance','drama','action','thriller','comedy','mystery') DEFAULT NULL,
  `idRegizor` int DEFAULT NULL,
  `idScenarist` int DEFAULT NULL,
  `idProducer` int DEFAULT NULL,
  `image1` varchar(500) DEFAULT NULL,
  `image2` varchar(500) DEFAULT NULL,
  `image3` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`idFilm`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `film`
--

LOCK TABLES `film` WRITE;
/*!40000 ALTER TABLE `film` DISABLE KEYS */;
INSERT INTO `film` VALUES (1,'Titanic','1997-12-19','artistic','romance',1,1,2,'https://m.media-amazon.com/images/M/MV5BYzYyN2FiZmUtYWYzMy00MzViLWJkZTMtOGY1ZjgzNWMwN2YxXkEyXkFqcGc@._V1_.jpg','https://static.wikia.nocookie.net/greatestmovies/images/4/4c/Titanic.jpeg','https://media.npr.org/assets/img/2012/03/29/titanic_custom-a7161a7b82be4249365df5349d977dc0a652102a.jpg'),(2,'The Notebook','2004-06-25','artistic','romance',3,3,4,'https://m.media-amazon.com/images/M/MV5BZjE0ZjgzMzYtMTAxYi00NGMzLThmZDktNzFlMzA2MWRmYWQ0XkEyXkFqcGc@._V1_.jpg','https://pics.filmaffinity.com/The_Notebook-115430221-large.jpg','https://m.media-amazon.com/images/M/MV5BNjY3MzY0NzIxNl5BMl5BanBnXkFtZTcwOTUxMTg0NA@@._V1_.jpg'),(3,'Inception','2010-07-16','artistic','action',2,2,1,'https://m.media-amazon.com/images/M/MV5BMjAxMzY3NjcxNF5BMl5BanBnXkFtZTcwNTI5OTM0Mw@@._V1_.jpg','https://flhsnavigator.com/wp-content/uploads/2021/10/url-4.jpeg','https://www.tallengestore.com/cdn/shop/products/Inception-LeonardoDiCaprio-ChristopherNolan-HollywoodSciFiMovieGraphicArtPoster5.jpg'),(4,'Mr. & Mrs. Smith','2005-06-07','artistic','action',4,4,4,'https://static.cinemagia.ro/img/db/movie/00/84/73/mr-mrs-smith-239194l.jpg','https://i0.1616.ro/media/601/3161/38657/20097332/1/hepta_2578676.jpg','https://thumbor.unica.ro/unsafe/210x152/smart/filters:format(webp):contrast(8):quality(75)/https://www.tvmania.ro/wp-content/uploads/2014/05/Angelina-Jolie-%C5%9Fi-Brad-Pitt.jpg'),(5,'Suicide Squad','2016-08-05','artistic','action',5,5,6,'https://cdn.hmv.com/r/w-640/hmv/files/af/afd298fb-9bd8-422d-b545-22d0cce6eeb8.jpg','https://goldendiscs.ie/cdn/shop/products/MM00227554.jpg','https://www.superherohype.com/wp-content/uploads/sites/4/2023/06/the-suicide-squad-poster.jpg'),(6,'Big George Foreman','2023-04-28','artistic','drama',6,6,15,'https://m.media-amazon.com/images/M/MV5BZWM3N2JiYzMtOTY0NS00OWY2LWJmMjktZTU1YWEyYWY2OTg3XkEyXkFqcGc@._V1_.jpg','https://static01.nyt.com/images/2023/04/27/multimedia/27big-george-foreman-review-lkhz/27big-george-foreman-review-lkhz-videoSixteenByNine3000.jpg','https://media.newyorker.com/photos/644c04eaba6e0dbdfb7a1c06/master/pass/Foreman-brody-movie-2.jpg'),(7,'Friday the 13th','1980-05-09','artistic','thriller',7,7,13,'https://m.media-amazon.com/images/M/MV5BNTg1YzcwZDgtZmUzYi00NGI0LTlhN2YtNGMxZTI5MDc3ZmMyXkEyXkFqcGc@._V1_.jpg','https://m.media-amazon.com/images/M/MV5BZjE1N2NlMjctMmM5OS00NGUyLWFiNjYtNzM2MDJlOTUxODVkXkEyXkFqcGc@._V1_.jpg','https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/p1820_p_v10_aa.jpg'),(8,'The Notebook','2004-06-25','artistic','comedy',3,3,2,'https://m.media-amazon.com/images/M/MV5BZjE0ZjgzMzYtMTAxYi00NGMzLThmZDktNzFlMzA2MWRmYWQ0XkEyXkFqcGc@._V1_.jpg','https://pics.filmaffinity.com/The_Notebook-115430221-large.jpg','https://m.media-amazon.com/images/M/MV5BNjY3MzY0NzIxNl5BMl5BanBnXkFtZTcwOTUxMTg0NA@@._V1_.jpg'),(9,'Mr. & Mrs. Smith','2005-06-07','artistic','comedy',4,4,7,'https://static.cinemagia.ro/img/db/movie/00/84/73/mr-mrs-smith-239194l.jpg','https://i0.1616.ro/media/601/3161/38657/20097332/1/hepta_2578676.jpg','https://thumbor.unica.ro/unsafe/210x152/smart/filters:format(webp):contrast(8):quality(75)/https://www.tvmania.ro/wp-content/uploads/2014/05/Angelina-Jolie-%C5%9Fi-Brad-Pitt.jpg'),(10,'The Wolf of Wall Street','2014-01-10','artistic','comedy',8,8,11,'https://upload.wikimedia.org/wikipedia/ro/1/1f/WallStreet2013poster.jpg','https://i0.1616.ro/media/2/2701/33647/15530865/1/the-wolf-of-wall-street.png','https://storage0.dms.mpinteractiv.ro/media/1/1481/10368/15534546/3/actor-matt-damon-in-hollywood-movie-wolf-of-wall-street-wallpape.jpg'),(11,'The Guilty','2021-09-24','artistic','mystery',9,9,13,'https://tiff.ro/sites/default/files/styles/container_width_xs/public/2024-03/bilete-tiff-2018-vinovatul-the-guilty.jpg','https://s13emagst.akamaized.net/products/55745/55744752/images/res_7abadf315d8a2dc5e3950f5786ca8d39.jpg','https://badunicorn.ro/wp-content/uploads/2021/03/VINOVATUL_POSTER.jpg'),(12,'Gossip Girl','2007-09-19','serial','romance',10,10,14,'https://m.media-amazon.com/images/I/91I8ElmqRZL._AC_UF894,1000_QL80_.jpg','https://m.media-amazon.com/images/S/pv-target-images/5c1c84fca751f4a4290ab0d6966f89105a1f7db31c52a9598f73c7bdb6671e6c.jpg','https://static1.cbrimages.com/wordpress/wp-content/uploads/2021/01/0-YlpLIprIwr-iJezA-1.jpg'),(13,'The Vampie Diaries','2009-09-10','serial','romance',11,11,6,'https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/p8182631_b_v8_aa.jpg','https://upload.wikimedia.org/wikipedia/en/2/22/The-vampire-diaries-season-2-dvd_558x754.jpg','https://upload.wikimedia.org/wikipedia/en/b/b9/The_Vampire_Diaries_S8_DVD_Cover.jpg'),(14,'Castle','2009-03-09','serial','action',12,12,3,'https://m.media-amazon.com/images/M/MV5BMjM2NjU0ODU0NF5BMl5BanBnXkFtZTgwMDAwMzg5NjE@._V1_.jpg','https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/p7892466_b_v8_aa.jpg','https://static.cinemagia.ro/img/resize/db/article/02/26/73/875008l-320x200-n-46cfca13.jpg'),(15,'The Flash','2014-10-07','serial','action',13,13,14,'https://upload.wikimedia.org/wikipedia/en/thumb/4/4a/The_Flash_season_7.jpg/220px-The_Flash_season_7.jpg','https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/p11904956_b_v8_aa.jpg','https://hips.hearstapps.com/digitalspyuk.cdnds.net/17/29/1500789741-the-flash-season-3.jpg'),(16,'13 Reasons Why','2017-03-31','serial','drama',14,14,2,'https://m.media-amazon.com/images/M/MV5BNThjYzQ3ZjYtM2I0ZC00OGNjLTlmNGItYjE3ZWI5MWIyMWYyXkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg','https://m.media-amazon.com/images/M/MV5BNjU2ODA5MWQtNGE1My00MWRiLThkMWQtMmU3ZWFhOGYzYzE2XkEyXkFqcGc@._V1_.jpg','https://static.wikia.nocookie.net/13reasonswhy/images/3/39/Netflix_13RW_Season_3_Official_Poster.jpg'),(17,'Gossip Girl','2007-09-19','serial','drama',10,10,9,'https://m.media-amazon.com/images/I/91I8ElmqRZL._AC_UF894,1000_QL80_.jpg','https://m.media-amazon.com/images/S/pv-target-images/5c1c84fca751f4a4290ab0d6966f89105a1f7db31c52a9598f73c7bdb6671e6c.jpg','https://static1.cbrimages.com/wordpress/wp-content/uploads/2021/01/0-YlpLIprIwr-iJezA-1.jpg'),(18,'The Vampie Diaries','2009-09-10','serial','drama',11,11,7,'https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/p8182631_b_v8_aa.jpg','https://upload.wikimedia.org/wikipedia/en/2/22/The-vampire-diaries-season-2-dvd_558x754.jpg','https://upload.wikimedia.org/wikipedia/en/b/b9/The_Vampire_Diaries_S8_DVD_Cover.jpg'),(19,'Wednesday','2022-11-23','serial','thriller',15,15,8,'https://m.media-amazon.com/images/M/MV5BY2E1NDI5OWEtODJmYi00Nzg2LWI4MjUtODFiMTU2YWViOTU3XkEyXkFqcGc@._V1_.jpg','https://m.media-amazon.com/images/I/81Y1OJVIoJL._AC_UF1000,1000_QL80_.jpg','https://static.posters.cz/image/1300/postere/wednesday-room-i173486.jpg'),(20,'Stranger Things','2016-07-15','serial','thriller',16,16,11,'https://m.media-amazon.com/images/M/MV5BMjE2N2MyMzEtNmU5NS00OTI0LTlkNTMtMWM1YWYyNmU4NmY0XkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg','https://upload.wikimedia.org/wikipedia/commons/3/38/Stranger_Things_logo.png','https://m.media-amazon.com/images/I/81FX6up7PhL._AC_UF894,1000_QL80_.jpg'),(21,'The Office','2005-03-24','serial','comedy',17,17,13,'https://static.cinemagia.ro/img/db/movie/02/28/18/the-office-705254l.jpg','https://cdn.adh.reperio.news/image-6/62b2cc4a-1733-451c-bbbe-6aa075e151ba/index.png','https://image.tmdb.org/t/p/w185/qiXAx87r7kyF3yvvlTOL9fL0sUg.jpg'),(22,'The Vampie Diaries','2009-09-10','serial','mystery',11,11,12,'https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/p8182631_b_v8_aa.jpg','https://upload.wikimedia.org/wikipedia/en/2/22/The-vampire-diaries-season-2-dvd_558x754.jpg','https://upload.wikimedia.org/wikipedia/en/b/b9/The_Vampire_Diaries_S8_DVD_Cover.jpg');
/*!40000 ALTER TABLE `film` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-19 19:42:58
