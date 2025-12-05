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
-- Table structure for table `scenarist`
--

DROP TABLE IF EXISTS `scenarist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `scenarist` (
  `idScenarist` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) DEFAULT NULL,
  `birthDate` date DEFAULT NULL,
  `nationality` varchar(100) DEFAULT NULL,
  `image` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`idScenarist`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `scenarist`
--

LOCK TABLES `scenarist` WRITE;
/*!40000 ALTER TABLE `scenarist` DISABLE KEYS */;
INSERT INTO `scenarist` VALUES (1,'James Cameron','1954-08-16','Canadian','https://ntvb.tmsimg.com/assets/assets/263_v9_bd.jpg'),(2,'Christopher Nolan','1970-06-30','British','https://resizing.flixster.com/WV9j5EZBP-RY_y_phbu4Rp-DVIM=/fit-in/352x330/v2/https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/233377_v9_bb.jpg'),(3,'Nick Cassavetes','1959-05-21','American','https://m.media-amazon.com/images/M/MV5BMTcxNjA2MjI3Nl5BMl5BanBnXkFtZTYwMjkyNjMz._V1_.jpg'),(4,'Doug Liman','1956-07-24','American','https://static.wikia.nocookie.net/ocwikia/images/6/6d/DougLiman.jpg'),(5,'David Ayer','1968-01-18','American','https://resizing.flixster.com/3VRoz9Mdc6uLfeHS0Vcq3dySncs=/fit-in/705x460/v2/https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/264349_v9_bb.jpg'),(6,'George Tillman Jr.','1969-01-26','American','https://image.tmdb.org/t/p/original/l2O5FILKdFQoBW7uDzmm3wyr6cA.jpg'),(7,'Sean S. Cunningham','1941-12-31','American','https://resizing.flixster.com/04PKfIosMhVmXOYXraKamvcPcXc=/218x280/v2/https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/58368_v9_bb.jpg'),(8,'Martin Scorsese','1942-11-17','American','https://www.pbs.org/wnet/americanmasters/files/2022/04/640px-Martin_Scorsese_Berlinale_2010_cropped.jpg'),(9,'Antoine Fuqua','1965-05-30','American','https://m.media-amazon.com/images/M/MV5BMTM2NDQ4OTkxNV5BMl5BanBnXkFtZTcwMzQ4NzIyMw@@._V1_.jpg'),(10,'Josh Schwartz','1976-08-06','American','https://static.wikia.nocookie.net/marvelcinematicuniverse/images/1/10/Josh_Schwartz.jpg'),(11,'Julie Plec','1972-05-26','American','https://pbs.twimg.com/profile_images/950317357875961857/Pzq2aEye_400x400.jpg'),(12,'Andrew W. Marlowe','1966-12-23','American','https://resizing.flixster.com/5k5fbWfwDYLGiUaabSYrzQDnyi4=/218x280/v2/https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/525380_v9_ba.jpg'),(13,'Greg Berlanti','1972-05-24','American','https://m.media-amazon.com/images/M/MV5BMTMwOTc4MDAyMF5BMl5BanBnXkFtZTcwNTY5MTY4NA@@._V1_QL75_UY207_CR85,0,140,207_.jpg'),(14,'Brian Yorkey','1970-10-23','American','https://m.media-amazon.com/images/M/MV5BMjUzNTQyOTMwMV5BMl5BanBnXkFtZTgwMzYxMzM0NjM@._V1_.jpg'),(15,'Tim Burton','1958-08-25','American','https://m.media-amazon.com/images/M/MV5BZmFhZTljMTgtMTVmMS00NWFhLWE2ZDEtYjM5YWYwZmI0NWI1XkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg'),(16,'Shawn Levy','1968-07-23','Canadian','https://static.wikia.nocookie.net/strangerthings8338/images/e/e5/Shawn_Levy.png'),(17,'Greg Daniels','1963-06-13','American','https://ntvb.tmsimg.com/assets/assets/79037_v9_bb.jpg');
/*!40000 ALTER TABLE `scenarist` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-19 19:42:56
