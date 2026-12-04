-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 04, 2026 at 06:31 AM
-- Server version: 8.4.3
-- PHP Version: 8.3.33

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `resqfood_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `foods`
--

CREATE TABLE `foods` (
  `id` int NOT NULL,
  `merchant_id` int NOT NULL,
  `name` varchar(100) NOT NULL,
  `description` text,
  `category` varchar(50) NOT NULL DEFAULT 'Makanan Berat',
  `original_price` int NOT NULL,
  `discount_price` int NOT NULL,
  `stock` int NOT NULL DEFAULT '0',
  `pickup_start` varchar(10) NOT NULL DEFAULT '19:00',
  `pickup_end` varchar(10) NOT NULL DEFAULT '21:00',
  `image_url` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `foods`
--

INSERT INTO `foods` (`id`, `merchant_id`, `name`, `description`, `category`, `original_price`, `discount_price`, `stock`, `pickup_start`, `pickup_end`, `image_url`) VALUES
(1, 1, 'Roti Sobek Cokelat', 'Roti sobek lembut dengan isian cokelat lumer, dipanggang hari ini dan masih sangat segar.', 'Makanan', 20000, 10000, 4, '20:00', '21:30', 'https://images.unsplash.com/photo-1509440159596-0249088772ff?w=600'),
(2, 2, 'Nasi Ayam Bakar Madu', 'Nasi hangat dengan ayam bakar bumbu madu, lalapan segar, dan sambal terasi.', 'Makanan', 25000, 15000, 5, '19:00', '21:00', 'https://images.unsplash.com/photo-1598515214211-89d3c73ae83b?w=600'),
(3, 3, 'Croissant Butter Box (Isi 3)', 'Paket 3 croissant butter renyah sisa display sore hari.', 'Makanan', 36000, 18000, 2, '20:30', '22:00', 'https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=600'),
(4, 2, 'Paket Sayur Asem & Lauk', 'Paket hemat makan malam lengkap dengan tempe bacem dan ikan asin.', 'Makanan', 18000, 9000, 3, '19:30', '21:00', 'https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=600'),
(5, 3, 'matcha latte', 'matcha', 'Minuman', 60000, 45000, 10, '21:00', '21:30', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `merchants`
--

CREATE TABLE `merchants` (
  `id` int NOT NULL,
  `name` varchar(100) NOT NULL,
  `address` varchar(255) NOT NULL,
  `distance_km` decimal(4,1) DEFAULT '1.0',
  `rating` decimal(2,1) DEFAULT '4.8'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `merchants`
--

INSERT INTO `merchants` (`id`, `name`, `address`, `distance_km`, `rating`) VALUES
(1, 'Bakery A', 'Jl. Raya Tenggilis Mejoyo No. 45, Surabaya', 0.8, 4.9),
(2, 'Warung Nasi Bu Rini', 'Jl. Kaliwaron No. 12, Surabaya', 1.4, 4.7),
(3, 'Kopi & Pastry Kita', 'Jl. Dharmahusada Indah No. 88, Surabaya', 2.1, 4.8);

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

CREATE TABLE `orders` (
  `id` int NOT NULL,
  `user_id` int DEFAULT NULL,
  `food_id` int NOT NULL,
  `customer_name` varchar(100) NOT NULL,
  `quantity` int NOT NULL,
  `total_price` int NOT NULL,
  `pickup_time` varchar(50) DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'pending',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`id`, `user_id`, `food_id`, `customer_name`, `quantity`, `total_price`, `pickup_time`, `status`, `created_at`) VALUES
(1, 1, 1, 'Budi Santoso', 2, 20000, '20:30 - 21:00', 'ready', '2026-11-28 10:15:41'),
(2, 1, 2, 'Budi Santoso', 1, 15000, '19:30 - 20:00', 'done', '2026-11-28 10:15:41'),
(3, 1, 4, 'Budi Santoso', 1, 9000, '19:30 - 20:00', 'pending', '2026-12-01 06:22:36'),
(4, 1, 4, 'Budi Santoso', 1, 9000, '19:30 - 20:00', 'pending', '2026-12-01 06:37:02'),
(5, 1, 4, 'Budi Santoso', 1, 9000, '19:30 - 20:00', 'pending', '2026-12-01 06:42:51'),
(6, 1, 3, 'Budi Santoso', 2, 36000, '20:30 - 21:00', 'pending', '2026-12-01 06:47:04'),
(7, 1, 2, 'Budi Santoso', 3, 45000, '19:00 - 19:30', 'pending', '2026-12-01 07:14:33'),
(8, 3, 1, 'Test ResQFood', 1, 10000, '20:00 - 20:30', 'pending', '2026-12-01 08:14:00');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int NOT NULL,
  `name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `name`, `email`, `password`, `phone`, `created_at`) VALUES
(1, 'Budi Santoso', 'budi@example.com', '123456', '081234567890', '2026-11-28 10:15:41'),
(2, 'Siti Aminah', 'siti@student.ubaya.ac.id', '123456', '089876543210', '2026-11-28 10:15:41'),
(3, 'Test ResQFood', 'testresqfood@example.com', '123456', '081234567890', '2026-12-01 08:02:24');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `foods`
--
ALTER TABLE `foods`
  ADD PRIMARY KEY (`id`),
  ADD KEY `merchant_id` (`merchant_id`);

--
-- Indexes for table `merchants`
--
ALTER TABLE `merchants`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `food_id` (`food_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `foods`
--
ALTER TABLE `foods`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `merchants`
--
ALTER TABLE `merchants`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `foods`
--
ALTER TABLE `foods`
  ADD CONSTRAINT `foods_ibfk_1` FOREIGN KEY (`merchant_id`) REFERENCES `merchants` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `orders`
--
ALTER TABLE `orders`
  ADD CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE SET NULL,
  ADD CONSTRAINT `orders_ibfk_2` FOREIGN KEY (`food_id`) REFERENCES `foods` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
