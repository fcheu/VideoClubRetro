-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 14, 2026 at 10:38 PM
-- Server version: 10.11.19-MariaDB
-- PHP Version: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `videoclub_retro`
--

-- --------------------------------------------------------

--
-- Table structure for table `ejemplar`
--

CREATE TABLE `ejemplar` (
  `id_ejemplar` int(11) NOT NULL,
  `id_obra` int(11) NOT NULL,
  `id_formato` int(11) NOT NULL,
  `estado` varchar(20) NOT NULL DEFAULT 'Disponible'
) ;

--
-- Dumping data for table `ejemplar`
--

INSERT INTO `ejemplar` (`id_ejemplar`, `id_obra`, `id_formato`, `estado`) VALUES
(1, 1, 1, 'Disponible'),
(2, 1, 2, 'Arrendado'),
(3, 2, 1, 'Arrendado'),
(4, 3, 2, 'Disponible'),
(5, 4, 1, 'Disponible'),
(6, 5, 2, 'Disponible'),
(7, 6, 1, 'Disponible'),
(8, 1, 1, 'Disponible'),
(9, 9, 1, 'Disponible'),
(10, 11, 1, 'Disponible'),
(11, 11, 2, 'Arrendado');

-- --------------------------------------------------------

--
-- Table structure for table `formato`
--

CREATE TABLE `formato` (
  `id_formato` int(11) NOT NULL,
  `nombre_formato` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `formato`
--

INSERT INTO `formato` (`id_formato`, `nombre_formato`) VALUES
(1, 'DVD'),
(2, 'VHS');

-- --------------------------------------------------------

--
-- Table structure for table `obra`
--

CREATE TABLE `obra` (
  `id_obra` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `anio` int(11) NOT NULL,
  `genero` varchar(50) NOT NULL,
  `tipo_obra` varchar(20) NOT NULL
) ;

--
-- Dumping data for table `obra`
--

INSERT INTO `obra` (`id_obra`, `nombre`, `anio`, `genero`, `tipo_obra`) VALUES
(1, 'Aftersun', 2022, 'Drama', 'Pelicula'),
(2, 'Jurassic Park', 1993, 'Aventura', 'Pelicula'),
(3, 'Obsession', 2026, 'Terror', 'Pelicula'),
(4, 'Evangelion', 1995, 'Anime', 'Serie'),
(5, 'Game of thrones', 2011, 'Fantasia', 'Serie'),
(6, 'South Park', 1997, 'Comedia', 'Serie'),
(9, 'Interstellar', 2014, 'Ciencia ficcion', 'Pelicula'),
(10, 'Breaking Bad', 2008, 'Drama', 'Serie'),
(11, 'The Silence of the Lambs', 1991, 'Suspenso', 'Pelicula'),
(12, 'Friends', 1994, 'Comedia', 'Serie');

-- --------------------------------------------------------

--
-- Table structure for table `pelicula`
--

CREATE TABLE `pelicula` (
  `id_obra` int(11) NOT NULL,
  `duracion` int(11) NOT NULL
) ;

--
-- Dumping data for table `pelicula`
--

INSERT INTO `pelicula` (`id_obra`, `duracion`) VALUES
(1, 102),
(2, 127),
(3, 108),
(9, 169),
(11, 118);

-- --------------------------------------------------------

--
-- Table structure for table `serie`
--

CREATE TABLE `serie` (
  `id_obra` int(11) NOT NULL,
  `temporadas` int(11) NOT NULL,
  `episodios` int(11) NOT NULL
) ;

--
-- Dumping data for table `serie`
--

INSERT INTO `serie` (`id_obra`, `temporadas`, `episodios`) VALUES
(4, 1, 26),
(5, 8, 73),
(6, 26, 321),
(10, 5, 62),
(12, 10, 236);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `ejemplar`
--
ALTER TABLE `ejemplar`
  ADD PRIMARY KEY (`id_ejemplar`),
  ADD KEY `id_obra` (`id_obra`),
  ADD KEY `id_formato` (`id_formato`);

--
-- Indexes for table `formato`
--
ALTER TABLE `formato`
  ADD PRIMARY KEY (`id_formato`),
  ADD UNIQUE KEY `nombre_formato` (`nombre_formato`);

--
-- Indexes for table `obra`
--
ALTER TABLE `obra`
  ADD PRIMARY KEY (`id_obra`);

--
-- Indexes for table `pelicula`
--
ALTER TABLE `pelicula`
  ADD PRIMARY KEY (`id_obra`);

--
-- Indexes for table `serie`
--
ALTER TABLE `serie`
  ADD PRIMARY KEY (`id_obra`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `ejemplar`
--
ALTER TABLE `ejemplar`
  MODIFY `id_ejemplar` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `formato`
--
ALTER TABLE `formato`
  MODIFY `id_formato` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `obra`
--
ALTER TABLE `obra`
  MODIFY `id_obra` int(11) NOT NULL AUTO_INCREMENT;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `ejemplar`
--
ALTER TABLE `ejemplar`
  ADD CONSTRAINT `ejemplar_ibfk_1` FOREIGN KEY (`id_obra`) REFERENCES `obra` (`id_obra`),
  ADD CONSTRAINT `ejemplar_ibfk_2` FOREIGN KEY (`id_formato`) REFERENCES `formato` (`id_formato`);

--
-- Constraints for table `pelicula`
--
ALTER TABLE `pelicula`
  ADD CONSTRAINT `pelicula_ibfk_1` FOREIGN KEY (`id_obra`) REFERENCES `obra` (`id_obra`);

--
-- Constraints for table `serie`
--
ALTER TABLE `serie`
  ADD CONSTRAINT `serie_ibfk_1` FOREIGN KEY (`id_obra`) REFERENCES `obra` (`id_obra`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
