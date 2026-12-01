-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: carrental
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Table structure for table `car`
--

DROP TABLE IF EXISTS `car`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `car` (
  `number_of_doors` int NOT NULL,
  `vehicle_id` bigint NOT NULL,
  PRIMARY KEY (`vehicle_id`),
  CONSTRAINT `FKedrcm17wwatvp6cd8f11xl2nj` FOREIGN KEY (`vehicle_id`) REFERENCES `vehicle` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `car`
--

LOCK TABLES `car` WRITE;
/*!40000 ALTER TABLE `car` DISABLE KEYS */;
INSERT INTO `car` VALUES (5,1),(4,2),(5,3),(4,4),(2,5),(4,6),(5,10),(4,12),(4,13),(5,14),(4,16);
/*!40000 ALTER TABLE `car` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customer`
--

DROP TABLE IF EXISTS `customer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customer` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `p_num` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customer`
--

LOCK TABLES `customer` WRITE;
/*!40000 ALTER TABLE `customer` DISABLE KEYS */;
INSERT INTO `customer` VALUES (1,'jane.williams@gmail.com','Jane Williams','0612345678'),(2,'john.wick@gmail.com','John Wick','0623456789');
/*!40000 ALTER TABLE `customer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `motorcycle`
--

DROP TABLE IF EXISTS `motorcycle`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `motorcycle` (
  `engine_capacity` int NOT NULL,
  `vehicle_id` bigint NOT NULL,
  PRIMARY KEY (`vehicle_id`),
  CONSTRAINT `FKbi74t0dirqyki1w0i3yuossww` FOREIGN KEY (`vehicle_id`) REFERENCES `vehicle` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `motorcycle`
--

LOCK TABLES `motorcycle` WRITE;
/*!40000 ALTER TABLE `motorcycle` DISABLE KEYS */;
INSERT INTO `motorcycle` VALUES (471,7),(883,8),(649,9),(750,11),(689,15),(1300,18);
/*!40000 ALTER TABLE `motorcycle` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payment_record`
--

DROP TABLE IF EXISTS `payment_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `amount` double NOT NULL,
  `method` enum('CARD','CASH') DEFAULT NULL,
  `payment_date` datetime(6) DEFAULT NULL,
  `status` enum('FAILED','PAID') DEFAULT NULL,
  `rental_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKhmixa5s09m1ltpubws9cvlekh` (`rental_id`),
  CONSTRAINT `FKhmixa5s09m1ltpubws9cvlekh` FOREIGN KEY (`rental_id`) REFERENCES `rental` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payment_record`
--

LOCK TABLES `payment_record` WRITE;
/*!40000 ALTER TABLE `payment_record` DISABLE KEYS */;
INSERT INTO `payment_record` VALUES (3,660,'CASH','2026-11-18 03:24:58.502463','PAID',1),(4,3200,'CARD','2026-11-18 03:25:30.278485','PAID',3),(5,4080,'CARD','2026-11-18 03:25:43.455250','PAID',2),(6,420,'CASH','2026-11-21 02:02:44.102165','PAID',4),(7,109500,'CASH','2026-11-21 02:03:10.449695','PAID',5),(8,2160,'CARD','2026-11-22 17:35:21.430648','PAID',6),(9,1365,'CARD','2026-11-22 17:35:31.301222','PAID',7);
/*!40000 ALTER TABLE `payment_record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rental`
--

DROP TABLE IF EXISTS `rental`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rental` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `days` int NOT NULL,
  `total_price` double NOT NULL,
  `customer_id` bigint DEFAULT NULL,
  `vehicle_id` bigint DEFAULT NULL,
  `status` enum('ACTIVE','RETURNED') DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK7jf1f7b8w6jotl5qw1kxn8114` (`customer_id`),
  KEY `FK6qohlnx46y05m5bykquuafobx` (`vehicle_id`),
  CONSTRAINT `FK6qohlnx46y05m5bykquuafobx` FOREIGN KEY (`vehicle_id`) REFERENCES `vehicle` (`id`),
  CONSTRAINT `FK7jf1f7b8w6jotl5qw1kxn8114` FOREIGN KEY (`customer_id`) REFERENCES `customer` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rental`
--

LOCK TABLES `rental` WRITE;
/*!40000 ALTER TABLE `rental` DISABLE KEYS */;
INSERT INTO `rental` VALUES (1,6,660,1,4,'RETURNED'),(2,34,4080,1,1,'RETURNED'),(3,32,3200,1,2,'RETURNED'),(4,7,420,2,9,'RETURNED'),(5,365,109500,2,16,'RETURNED'),(6,12,2160,1,3,'RETURNED'),(7,21,1365,1,6,'RETURNED');
/*!40000 ALTER TABLE `rental` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vehicle`
--

DROP TABLE IF EXISTS `vehicle`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vehicle` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `available` bit(1) NOT NULL,
  `brand` varchar(255) DEFAULT NULL,
  `daily_price` double NOT NULL,
  `model` varchar(255) DEFAULT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vehicle`
--

LOCK TABLES `vehicle` WRITE;
/*!40000 ALTER TABLE `vehicle` DISABLE KEYS */;
INSERT INTO `vehicle` VALUES (1,_binary '','BMW',120,'X5','/assets/images/vehicles/bmw-x5.png'),(2,_binary '','Audi',100,'A6','/assets/images/vehicles/audi-a6.png'),(3,_binary '','Porsche',180,'Cayenne','/assets/images/vehicles/porsche-cayenne.png'),(4,_binary '','Mercedes-Benz',110,'C-Class','/assets/images/vehicles/mercedes-c-class.png'),(5,_binary '','Ford',150,'Mustang','/assets/images/vehicles/ford-mustang.png'),(6,_binary '','Honda',65,'Civic','/assets/images/vehicles/honda-civic.png'),(7,_binary '','Honda',45,'CB500F','/assets/images/vehicles/honda-cb500f.png'),(8,_binary '','Harley-Davidson',85,'Iron 883','/assets/images/vehicles/harley-davidson-iron-883.png'),(9,_binary '','Kawasaki',60,'Ninja 650','/assets/images/vehicles/kawasaki-ninja-650.png'),(10,_binary '','Renault',40,'Clio','/assets/images/vehicles/renault-clio.png'),(11,_binary '','Suzuki',75,'GSX-R750','/assets/images/vehicles/suzuki-gsx-r750.png'),(12,_binary '','Tesla',130,'Model 3','/assets/images/vehicles/tesla-model-3.png'),(13,_binary '','Toyota',55,'Corolla','/assets/images/vehicles/toyota-corolla.png'),(14,_binary '','Volkswagen',60,'Golf','/assets/images/vehicles/volkswagen-golf.png'),(15,_binary '','Yamaha',55,'MT-07','/assets/images/vehicles/yamaha-mt-07.png'),(16,_binary '','Jeep',300,'Wrangler','/assets/images/vehicles/89b7098e-6384-4da6-ab51-d15877420310_Jeep_Wrangler.png'),(18,_binary '','BMW',140,'R 1300 GS','/assets/images/vehicles/20894d42-e249-41cd-a786-6a90f788c9ac_BMW_R_1300_GS.png');
/*!40000 ALTER TABLE `vehicle` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-01  2:07:27
