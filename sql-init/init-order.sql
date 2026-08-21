-- MySQL dump 10.13  Distrib 26.7.0, for Linux (x86_64)
--
-- Host: localhost    Database: order_db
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

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ '999b800b-93b2-11f1-a1f0-d617c5784192:1-20';

--
-- Table structure for table `order_items`
--

DROP TABLE IF EXISTS `order_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_items` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cake_id` bigint DEFAULT NULL,
  `cake_name` varchar(255) DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `subtotal` double DEFAULT NULL,
  `unit_price` double DEFAULT NULL,
  `order_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKbioxgbv59vetrxe0ejfubep1w` (`order_id`),
  CONSTRAINT `FKbioxgbv59vetrxe0ejfubep1w` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=65 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_items`
--

LOCK TABLES `order_items` WRITE;
/*!40000 ALTER TABLE `order_items` DISABLE KEYS */;
INSERT INTO `order_items` VALUES (1,1,'Chocolate Truffle',2,51.98,25.99,1),(2,2,'Red Velvet',1,29.99,29.99,1),(3,1,'Chocolate Truffle',2,51.98,25.99,2),(4,3,'Black Forest',1,22.5,22.5,3),(5,1,'Chocolate Truffle',1,25.99,25.99,3),(6,2,'Red Velvet',1,29.99,29.99,4),(7,3,'Black Forest',1,22.5,22.5,4),(8,1,'Chocolate Truffle',1,25.99,25.99,4),(9,52,'Red Velvet Supreme',1,29.99,29.99,5),(10,53,'Vanilla Bean Dream',1,21.99,21.99,5),(11,2,'Red Velvet',1,29.99,29.99,6),(12,3,'Black Forest',1,22.5,22.5,6),(13,53,'Vanilla Bean Dream',1,21.99,21.99,6),(14,52,'Red Velvet Supreme',1,29.99,29.99,6),(15,3,'Black Forest',1,22.5,22.5,7),(54,1,'Chocolate Truffle',1,25.99,25.99,53),(55,2,'Red Velvet',1,29.99,29.99,53),(56,103,'Strawberry Cake',1,55.99,55.99,54),(57,1,'Chocolate Truffle',1,25.99,25.99,55),(58,2,'Red Velvet',1,29.99,29.99,55),(59,3,'Black Forest',1,22.5,22.5,55),(60,103,'Strawberry Cake',1,55.99,55.99,55),(61,53,'Vanilla Bean Dream',1,21.99,21.99,55),(62,52,'Red Velvet Supreme',1,29.99,29.99,55),(63,1,'Chocolate Truffle',7,181.92999999999998,25.99,56),(64,2,'Red Velvet',4,119.96,29.99,56);
/*!40000 ALTER TABLE `order_items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `customer_email` varchar(255) DEFAULT NULL,
  `customer_name` varchar(255) DEFAULT NULL,
  `order_date` datetime(6) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `total_price` double DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=57 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (1,'ranit@example.com','Ranit Bhowmik','2026-08-09 22:02:34.265768','CREATED',81.97),(2,'ranitbhowmik19@gmail.com','Ranit Bhowmik','2026-08-10 22:28:23.100150','CREATED',51.98),(3,'ranitbhowmik@gmail.com','Ranit Bhowmik','2026-08-11 00:26:08.503216','CREATED',48.489999999999995),(4,'09ranitbhowmik@gmail.com','Ranit Bhowmik','2026-08-11 00:39:54.489023','CREATED',78.47999999999999),(5,'09ranitbhowmik@gmail.com','Ranit Bhowmik','2026-08-11 01:15:07.315978','CREATED',51.98),(6,'ranitbhowmik@gmail.com','Harry','2026-08-11 01:32:40.477997','CREATED',104.46999999999998),(7,'ranit@bhowmik','Ranit Bhowmik','2026-08-11 01:38:46.642059','CREATED',22.5),(53,'harry.spiderman@osborn.com','Harry Osborn','2026-08-11 12:19:54.460244','CREATED',55.98),(54,'spider@tony.stark','Spiderman','2026-08-11 12:24:03.365128','CREATED',55.99),(55,'tony@avengers.com','Tony Stark','2026-08-11 12:28:23.988562','CREATED',186.45000000000002),(56,'hulk@avengers.com','Hulk','2026-08-11 12:43:36.953100','CREATED',301.89);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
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

-- Dump completed on 2026-08-11  8:53:26
