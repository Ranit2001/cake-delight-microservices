-- MySQL dump 10.13  Distrib 26.7.0, for Linux (x86_64)
--
-- Host: localhost    Database: rating_db
-- ------------------------------------------------------
-- Server version	26.7.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'c8e15914-9410-11f1-a48f-d2b2af18b598:1-42';

--
-- Table structure for table `ratings`
--

DROP TABLE IF EXISTS `ratings`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ratings` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cake_id` bigint NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `customer_name` varchar(255) DEFAULT NULL,
  `review` varchar(1000) DEFAULT NULL,
  `score` int NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=63 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ratings`
--

LOCK TABLES `ratings` WRITE;
/*!40000 ALTER TABLE `ratings` DISABLE KEYS */;
INSERT INTO `ratings` VALUES (1,1,'2026-08-10 00:19:45.775548','Ranit Bhowmik','Absolutely delicious chocolate truffle!',5),(2,1,'2026-08-11 00:46:03.924094',NULL,NULL,5),(3,2,'2026-08-11 00:46:05.291456',NULL,NULL,3),(4,1,'2026-08-11 00:46:19.819033',NULL,NULL,4),(5,3,'2026-08-11 00:46:44.908341',NULL,NULL,4),(6,1,'2026-08-11 00:46:51.938015',NULL,NULL,5),(7,1,'2026-08-11 01:15:26.735198','Ranit Bhowmik','Good Taste',4),(8,2,'2026-08-11 01:15:27.588764','Ranit Bhowmik','Good taste',4),(9,52,'2026-08-11 01:16:32.493380','Ranit Bhowmik','Good taste',4),(10,53,'2026-08-11 01:16:33.508609','Ranit Bhowmik','Good taste',4),(11,52,'2026-08-11 01:22:36.271139','Ranit Bhowmik','Fab',4),(12,53,'2026-08-11 01:22:37.279224','Ranit Bhowmik','Good',5),(13,2,'2026-08-11 01:22:44.670568','Ranit Bhowmik','Delicious cake!',5),(14,3,'2026-08-11 01:22:45.502425','Ranit Bhowmik','Delicious cake!',5),(15,1,'2026-08-11 01:22:46.357782','Ranit Bhowmik','Delicious cake!',5),(16,3,'2026-08-11 01:22:47.654031','Ranit Bhowmik','Delicious cake!',5),(17,1,'2026-08-11 01:22:48.253896','Ranit Bhowmik','Delicious cake!',5),(18,1,'2026-08-11 01:22:50.070121','Ranit Bhowmik','Delicious cake!',5),(19,1,'2026-08-11 01:22:51.191278','Ranit Bhowmik','Delicious cake!',5),(20,2,'2026-08-11 01:22:51.749180','Ranit Bhowmik','Delicious cake!',5),(21,2,'2026-08-11 01:32:54.439212','Harry','Delicious cake!',5),(22,3,'2026-08-11 01:32:55.019953','Harry','Delicious cake!',4),(23,53,'2026-08-11 01:32:55.765162','Harry','Delicious cake!',5),(24,52,'2026-08-11 01:32:56.364423','Harry','Delicious cake!',4),(25,3,'2026-08-11 01:38:50.255455','Ranit Bhowmik','Delicious cake!',5),(53,1,'2026-08-11 12:20:15.073417','Harry Osborn','Harry likes it',5),(54,2,'2026-08-11 12:20:16.400238','Harry Osborn','Delicious cake!',5),(55,103,'2026-08-11 12:24:14.222600','Spiderman','Spiderman likes it',5),(56,52,'2026-08-11 12:29:40.842945','Tony Stark','Black panther will order some more',5),(57,1,'2026-08-11 12:33:56.274637','Tony Stark','Good one hulk liked it',5),(58,2,'2026-08-11 12:33:56.376330','Tony Stark','Captain liked it',5),(59,3,'2026-08-11 12:33:56.430029','Tony Stark','Black widow liked it',4),(60,103,'2026-08-11 12:33:56.488464','Tony Stark','My favourite',5),(61,53,'2026-08-11 12:33:56.542674','Tony Stark','Thor didnt liked it',3),(62,3,'2026-08-11 12:47:51.848743','Black Widow','Absolutely delicious!',5);
/*!40000 ALTER TABLE `ratings` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-08-11  8:53:33
