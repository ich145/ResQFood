/*M!999999\- enable the sandbox mode */ 
-- MariaDB dump 10.19-12.1.2-MariaDB, for osx10.21 (arm64)
--
-- Host: localhost    Database: resqfood_db
-- ------------------------------------------------------
-- Server version	12.1.2-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*M!100616 SET @OLD_NOTE_VERBOSITY=@@NOTE_VERBOSITY, NOTE_VERBOSITY=0 */;

--
-- Table structure for table `foods`
--

DROP TABLE IF EXISTS `foods`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `foods` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `merchant_id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `description` text DEFAULT NULL,
  `category` varchar(50) NOT NULL DEFAULT 'Makanan Berat',
  `original_price` int(11) NOT NULL,
  `discount_price` int(11) NOT NULL,
  `stock` int(11) NOT NULL DEFAULT 0,
  `pickup_start` varchar(10) NOT NULL DEFAULT '19:00',
  `pickup_end` varchar(10) NOT NULL DEFAULT '21:00',
  `image_url` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `merchant_id` (`merchant_id`),
  CONSTRAINT `foods_ibfk_1` FOREIGN KEY (`merchant_id`) REFERENCES `merchants` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `foods`
--

LOCK TABLES `foods` WRITE;
/*!40000 ALTER TABLE `foods` DISABLE KEYS */;
set autocommit=0;
INSERT INTO `foods` VALUES
(1,1,'Roti Sobek Cokelat','Roti sobek lembut dengan isian cokelat lumer, dipanggang hari ini dan masih sangat segar.','Makanan',20000,10000,4,'20:00','21:30','https://images.unsplash.com/photo-1509440159596-0249088772ff?w=600'),
(2,2,'Nasi Ayam Bakar Madu','Nasi hangat dengan ayam bakar bumbu madu, lalapan segar, dan sambal terasi.','Makanan',25000,15000,5,'19:00','21:00','https://images.unsplash.com/photo-1598515214211-89d3c73ae83b?w=600'),
(3,3,'Croissant Butter Box (Isi 3)','Paket 3 croissant butter renyah sisa display sore hari.','Makanan',36000,18000,2,'20:30','22:00','https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=600'),
(4,2,'Paket Sayur Asem & Lauk','Paket hemat makan malam lengkap dengan tempe bacem dan ikan asin.','Makanan',18000,9000,3,'19:30','21:00','https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=600'),
(5,3,'matcha latte','matcha','Minuman',60000,45000,10,'21:00','21:30',NULL);
/*!40000 ALTER TABLE `foods` ENABLE KEYS */;
UNLOCK TABLES;
commit;

--
-- Table structure for table `merchants`
--

DROP TABLE IF EXISTS `merchants`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `merchants` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `address` varchar(255) NOT NULL,
  `distance_km` decimal(4,1) DEFAULT 1.0,
  `rating` decimal(2,1) DEFAULT 4.8,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `merchants`
--

LOCK TABLES `merchants` WRITE;
/*!40000 ALTER TABLE `merchants` DISABLE KEYS */;
set autocommit=0;
INSERT INTO `merchants` VALUES
(1,'Bakery A','Jl. Raya Tenggilis Mejoyo No. 45, Surabaya',0.8,4.9),
(2,'Warung Nasi Bu Rini','Jl. Kaliwaron No. 12, Surabaya',1.4,4.7),
(3,'Kopi & Pastry Kita','Jl. Dharmahusada Indah No. 88, Surabaya',2.1,4.8);
/*!40000 ALTER TABLE `merchants` ENABLE KEYS */;
UNLOCK TABLES;
commit;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) DEFAULT NULL,
  `food_id` int(11) NOT NULL,
  `customer_name` varchar(100) NOT NULL,
  `quantity` int(11) NOT NULL,
  `total_price` int(11) NOT NULL,
  `pickup_time` varchar(50) DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'pending',
  `created_at` timestamp NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  KEY `food_id` (`food_id`),
  CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE SET NULL,
  CONSTRAINT `orders_ibfk_2` FOREIGN KEY (`food_id`) REFERENCES `foods` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
set autocommit=0;
INSERT INTO `orders` VALUES
(1,1,1,'Budi Santoso',2,20000,'20:30 - 21:00','ready','2026-11-28 10:15:41'),
(2,1,2,'Budi Santoso',1,15000,'19:30 - 20:00','done','2026-11-28 10:15:41'),
(3,1,4,'Budi Santoso',1,9000,'19:30 - 20:00','pending','2026-12-01 06:22:36'),
(4,1,4,'Budi Santoso',1,9000,'19:30 - 20:00','pending','2026-12-01 06:37:02'),
(5,1,4,'Budi Santoso',1,9000,'19:30 - 20:00','pending','2026-12-01 06:42:51'),
(6,1,3,'Budi Santoso',2,36000,'20:30 - 21:00','pending','2026-12-01 06:47:04'),
(7,1,2,'Budi Santoso',3,45000,'19:00 - 19:30','pending','2026-12-01 07:14:33'),
(8,3,1,'Test ResQFood',1,10000,'20:00 - 20:30','pending','2026-12-01 08:14:00');
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;
commit;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
set autocommit=0;
INSERT INTO `users` VALUES
(1,'Budi Santoso','budi@example.com','123456','081234567890','2026-11-28 10:15:41'),
(2,'Siti Aminah','siti@student.ubaya.ac.id','123456','089876543210','2026-11-28 10:15:41'),
(3,'Test ResQFood','testresqfood@example.com','123456','081234567890','2026-12-01 08:02:24');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
commit;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*M!100616 SET NOTE_VERBOSITY=@OLD_NOTE_VERBOSITY */;

-- Dump completed on 2026-12-01 21:50:44
