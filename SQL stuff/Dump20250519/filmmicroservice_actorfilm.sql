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
-- Table structure for table `actorfilm`
--

DROP TABLE IF EXISTS `actorfilm`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `actorfilm` (
  `idActorFilm` int NOT NULL AUTO_INCREMENT,
  `idActor` int DEFAULT NULL,
  `idFilm` int DEFAULT NULL,
  `role` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`idActorFilm`)
) ENGINE=InnoDB AUTO_INCREMENT=61 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `actorfilm`
--

LOCK TABLES `actorfilm` WRITE;
/*!40000 ALTER TABLE `actorfilm` DISABLE KEYS */;
INSERT INTO `actorfilm` VALUES (1,1,1,'Jack Dawson'),(2,2,1,'Rose DeWitt Bukater'),(3,3,2,'Noah Calhoun'),(4,4,2,'Allie Hamilton'),(5,5,3,'Arthur'),(6,6,3,'Robert Fischer'),(7,1,3,'Dom Cobb'),(8,7,4,'John Smith'),(9,8,4,'Jane Smith'),(10,9,5,'Deadshot'),(11,10,5,'Harley Quinn'),(12,11,6,'Doc Broadus'),(13,12,6,'George Foreman'),(14,13,7,'Pamela Voorhees'),(15,14,7,'Alice Hardy'),(16,3,8,'Noah Calhoun'),(17,4,8,'Allie Hamilton'),(18,7,9,'John Smith'),(19,8,9,'Jane Smith'),(20,1,10,'Jordan Belfort'),(21,10,10,'Naomi Lapaglia'),(22,15,11,'Joe Baylor'),(23,16,11,'Voice of Sergeant Bill Miller'),(24,17,12,'Serena van der Woodsen'),(25,18,12,'Blair Waldorf'),(26,19,12,'Chuck Bass'),(27,20,12,'Dan Humphrey'),(28,21,12,'Nate Archibald'),(29,22,13,'Damon Salvatore'),(30,23,13,'Elena Gilbert'),(31,24,13,'Stefan Salvatore'),(32,25,13,'Bonnie Bennett'),(33,26,13,'Caroline Forbes'),(34,27,14,'Richard Castle'),(35,28,14,'Kate Beckett'),(36,29,15,'Barry Allen / The Flash'),(37,30,15,'Iris West'),(38,31,16,'Hannah Baker'),(39,32,16,'Clay Jensen'),(40,17,17,'Serena van der Woodsen'),(41,18,17,'Blair Waldorf'),(42,19,17,'Chuck Bass'),(43,20,17,'Dan Humphrey'),(44,21,17,'Nate Archibald'),(45,22,18,'Damon Salvatore'),(46,23,18,'Elena Gilbert'),(47,24,18,'Stefan Salvatore'),(48,25,18,'Bonnie Bennett'),(49,26,18,'Caroline Forbes'),(50,33,19,'Wednesday Addams'),(51,34,19,'Morticia Addams'),(52,35,20,'Eleven'),(53,36,20,'Mike Wheeler'),(54,37,21,'Michael Scott'),(55,38,21,'Dwight Schrute'),(56,22,22,'Damon Salvatore'),(57,23,22,'Elena Gilbert'),(58,24,22,'Stefan Salvatore'),(59,25,22,'Bonnie Bennett'),(60,26,22,'Caroline Forbes');
/*!40000 ALTER TABLE `actorfilm` ENABLE KEYS */;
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
