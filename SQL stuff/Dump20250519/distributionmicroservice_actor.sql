-- MySQL dump 10.13  Distrib 8.0.34, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: distributionmicroservice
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
-- Table structure for table `actor`
--

DROP TABLE IF EXISTS `actor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `actor` (
  `idActor` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) DEFAULT NULL,
  `birthDate` date DEFAULT NULL,
  `nationality` varchar(100) DEFAULT NULL,
  `image` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`idActor`)
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `actor`
--

LOCK TABLES `actor` WRITE;
/*!40000 ALTER TABLE `actor` DISABLE KEYS */;
INSERT INTO `actor` VALUES (1,'Leonardo DiCaprio','1974-11-11','American','https://www.usmagazine.com/wp-content/uploads/2024/11/GettyImages-89847766.jpg'),(2,'Kate Winslet','1975-10-05','British','https://image.tmdb.org/t/p/w235_and_h235_face/cPRq7uH3PIFcHilP15BrMKunink.jpg'),(3,'Ryan Gosling','1980-11-12','Canadian','https://enoughproject.org/wp-content/uploads/2017/04/Ryan_Gosling-e1493121669188.jpg'),(4,'Rachel McAdams','1978-11-17','Canadian','https://hips.hearstapps.com/hmg-prod/images/midnight-in-paris-premiere---64th-annual-cannes-film-festival.jpg'),(5,'Joseph Gordon-Levitt','1981-02-17','American','https://bookingagentinfo.com/wp-content/uploads/2022/06/Joseph-Gordon-Levitt.png'),(6,'Cillian Murphy','1975-05-25','Irish','https://upload.wikimedia.org/wikipedia/commons/thumb/7/75/Cillian_Murphy-2014.jpg/250px-Cillian_Murphy-2014.jpg'),(7,'Brad Pitt','1963-12-18','American','https://resizing.flixster.com/pV8qcaGbF2xikshOfdh7d23d70k=/fit-in/352x330/v2/https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/1366_v9_bc.jpg'),(8,'Angelina Jolie','1975-06-04','American','https://m.media-amazon.com/images/M/MV5BODg3MzYwMjE4N15BMl5BanBnXkFtZTcwMjU5NzAzNw@@._V1_FMjpg_UX1000_.jpg'),(9,'Will Smith','1968-09-25','American','https://cdn.britannica.com/66/103066-050-B89D5EAF/Will-Smith-actor-musician-2006.jpg'),(10,'Margot Robbie','1990-07-02','Australian',''),(11,'Forest Whitaker','1961-07-15','American',''),(12,'Chris Pratt','1979-06-21','American',''),(13,'Betsy Palmer','1926-11-01','American',''),(14,'Adrienne King','1960-07-21','American',''),(15,'Jake Gyllenhaal','1980-12-19','American',''),(16,'Ethan Hawke','1970-11-06','American',''),(17,'Blake Lively','1987-08-25','American',''),(18,'Leighton Meester','1986-04-09','American','https://mediaproxy.tvtropes.org/width/1200/https://static.tvtropes.org/pmwiki/pub/images/l_meester.png'),(19,'Ed Westwick','1987-06-27','British','https://image.vip.de/23271454/t/pD/v2/w2048/r0/-/ed-westwick-t2658-jpg--topic-image-2658-.jpg'),(20,'Penn Badgley','1986-11-01','American',''),(21,'Chace Crawford','1985-07-19','American',''),(22,'Ian Somerhalder','1978-12-08','American',''),(23,'Nina Dobrev','1989-01-09','Bulgarian',''),(24,'Paul Wesley','1982-07-23','American',''),(25,'Kat Graham','1989-09-05','American',''),(26,'Candice Accola','1987-05-13','American',''),(27,'Nathan Fillion','1971-03-27','Canadian',''),(28,'Stana Katic','1978-04-26','Canadian',''),(29,'Grant Gustin','1990-01-14','American',''),(30,'Candice Patton','1988-06-24','American',''),(31,'Katherine Langford','1996-04-29','Australian',''),(32,'Dylan Minnette','1996-12-29','American',''),(33,'Jenna Ortega','2002-09-27','American',''),(34,'Catherine Zeta-Jones','1969-09-25','Welsh',''),(35,'Millie Bobby Brown','2004-02-19','Spanish',''),(36,'Finn Wolfhard','2002-12-23','Canadian',''),(37,'Steve Carell','1962-08-16','American',''),(38,'Rainn Wilson','1966-01-20','American','');
/*!40000 ALTER TABLE `actor` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-19 19:42:57
