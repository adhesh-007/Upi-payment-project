-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: upi_wallet_db
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `transactions`
--

DROP TABLE IF EXISTS `transactions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `transactions` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `amount` decimal(10,2) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `reference_number` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `transaction_time` datetime(6) DEFAULT NULL,
  `transaction_type` varchar(255) DEFAULT NULL,
  `bill_id` bigint DEFAULT NULL,
  `receiver_wallet_id` bigint DEFAULT NULL,
  `sender_wallet_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKq5xcgnnqi7dyywyihf7uimanw` (`bill_id`),
  KEY `FK5tr9f7tf144wrpoomtqyguilu` (`receiver_wallet_id`),
  KEY `FKe0ppnh35227iut4l5u6bgghyw` (`sender_wallet_id`),
  CONSTRAINT `FK5tr9f7tf144wrpoomtqyguilu` FOREIGN KEY (`receiver_wallet_id`) REFERENCES `wallets` (`id`),
  CONSTRAINT `FKe0ppnh35227iut4l5u6bgghyw` FOREIGN KEY (`sender_wallet_id`) REFERENCES `wallets` (`id`),
  CONSTRAINT `FKq5xcgnnqi7dyywyihf7uimanw` FOREIGN KEY (`bill_id`) REFERENCES `bills` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `transactions`
--

LOCK TABLES `transactions` WRITE;
/*!40000 ALTER TABLE `transactions` DISABLE KEYS */;
INSERT INTO `transactions` VALUES (1,50000.00,'Wallet top-up','TXN3489EBB6-F47','SUCCESS','2025-10-29 15:47:25.320870','TOP_UP',NULL,2,NULL),(2,4000.00,'Fund transfer','TXN85337FAA-753','SUCCESS','2025-10-29 15:49:25.247443','TRANSFER',NULL,1,2),(3,5000000.00,'Wallet top-up','TXN3AFC95EF-CE6','SUCCESS','2025-10-29 17:02:54.772606','TOP_UP',NULL,3,NULL),(4,50000.00,'Fund transfer','TXN3388167E-8E9','SUCCESS','2025-10-29 17:04:17.401015','TRANSFER',NULL,1,3),(5,234321.00,'Wallet top-up','TXN2051AE13-2F7','SUCCESS','2025-10-29 21:19:39.710916','TOP_UP',NULL,1,NULL),(6,5000.00,'Wallet top-up','TXN9B4D3B1D-A15','SUCCESS','2025-10-30 09:58:02.522031','TOP_UP',NULL,2,NULL),(7,4000.00,'Fund transfer','TXNC9DB452F-3A3','SUCCESS','2025-10-30 10:00:07.060103','TRANSFER',NULL,1,2);
/*!40000 ALTER TABLE `transactions` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-10-30 10:47:58
