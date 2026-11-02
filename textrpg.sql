-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: textrpg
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
-- Table structure for table `book`
--

DROP TABLE IF EXISTS `book`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `book` (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(100) DEFAULT NULL,
  `series` varchar(100) DEFAULT NULL,
  `seriesNo` int DEFAULT NULL,
  `status` tinyint DEFAULT '1',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `series_no` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `book`
--

LOCK TABLES `book` WRITE;
/*!40000 ALTER TABLE `book` DISABLE KEYS */;
INSERT INTO `book` VALUES (1,'Living With Temptation','Lesson Of Passion',1,1,'2026-09-11 04:31:23','2026-10-06 10:45:53',NULL);
/*!40000 ALTER TABLE `book` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lore`
--

DROP TABLE IF EXISTS `lore`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lore` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) DEFAULT NULL,
  `keyword` varchar(100) DEFAULT NULL,
  `category` varchar(45) DEFAULT NULL,
  `role` varchar(45) DEFAULT NULL,
  `description` text,
  `status` tinyint DEFAULT '1',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lore`
--

LOCK TABLES `lore` WRITE;
/*!40000 ALTER TABLE `lore` DISABLE KEYS */;
INSERT INTO `lore` VALUES (1,'Justin','Justin','OBJECT_ITEM','Main Character','Name: Justin\nGender: Male\nAge: 32\nRole: Protagonist\nOccupation: Writer\nNationality: American\nEthnicity: Caucasian\nEyes: Hazel-Green\nSkin: White\nHair: Brown\nPenis: Medium\nStatus: Married\nRelationships: Tracy (wife), Lisa (sex partner), Richard (cousin), Charlie (son)\nTattoos: Tribal (Right Chest), Dragon (Right Shoulder)\nBackground: Justin met Tracy when he went to a bar and the couple immediately hooked each other. They fucked right in the bar\'s restroom and Justin accidentally impregnated Tracy, resulting in their rush marriage and son. After Tracy bore Charlie, she returned to her lawyer work while Justin had to work as an online writer after being fired. They hired Lisa as their son\'s nanny and, after a certain time of good interactions, Tracy silently accepted Justin to fuck Lisa occasionally. Justin quite admires his cousin Richard as they used to share adventurous teen hood.',1,'2026-05-18 05:38:21','2026-06-01 14:55:24'),(2,'Tracy','Tracy','CHARACTER','Main Character','Name: Tracy\nGender: Female\nAge: 26\nRole: Main character\nOccupation: Lawyer\nNationality: American\nEthnicity: Caucasian\nMeasurements: B86-W69-H94\nHeight: 175cm\nWeight: 55 kg\nEyes: Dark-Grey\nHair: Black, long, bun\nBreast: B-cup; natural; teardrop; full.\nButt: Round, plump\nPussy: Trimmed\nPiercings: Left nostril; Tongue; Navel\nTattoos: Star with interlocking rings (lower right abdomen); Heart-shaped key above \"X.XLV VII. XXIII\" words (left wrist); Star of David (neck)\nOutfit: White short-sleeved shirt, black pleated mini-skirt, no bra, black lace thong, white block heels, Justin\'s wedding ring\nPersonality: Tracy has a quite calm and cold vibe, but hiding beneath her even-tempered appearance is a lewd wife, depending on Tracy_stats.\nBackground: Tracy met Justin when she went to a bar, and the couple immediately hooked up. They immediately had sex in the bar\'s restroom. As Justin accidentally creampied her, they then quickly married. Tracy returned to her lawyer work after boring Charlie. The couple hired Lisa as their son\'s nanny and, after a certain time of good interactions, Tracy silently accepted Justin to have sexual intercourse with Lisa, occasionally.\nStatus: Married\nRelationships: Justin (husband), Charlie (son)\nLikes: Gangbang, cheating, big cocks\nDislikes: Unknown',1,'2026-05-23 13:17:45','2026-07-24 13:58:07');
/*!40000 ALTER TABLE `lore` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `scene`
--

DROP TABLE IF EXISTS `scene`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `scene` (
  `id` int NOT NULL AUTO_INCREMENT,
  `bookId` int DEFAULT NULL,
  `act` varchar(100) DEFAULT NULL,
  `chapter` varchar(100) DEFAULT NULL,
  `name` varchar(100) DEFAULT NULL,
  `plot` mediumtext,
  `summary` varchar(1000) DEFAULT NULL,
  `status` tinyint DEFAULT '1',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `story_id` int DEFAULT NULL,
  `book_id` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `scene`
--

LOCK TABLES `scene` WRITE;
/*!40000 ALTER TABLE `scene` DISABLE KEYS */;
INSERT INTO `scene` VALUES (1,1,NULL,NULL,NULL,'Your son Charlie had his first <b>birthday a couple of months ago</b>, and is happy and healthy and growing fast. His former babysitter Lisa stayed in touch while she attended University over the winter and has come back to work for you and your wife Tracy again this summer.','The story follows the trio as they take a trip to Justin\'s cousin\'s lavish estate in France. Throughout the trip, players are tasked with managing relationship dynamics, testing the protagonist\'s loyalty, navigating new character encounters.',1,'2026-05-18 05:36:54','2026-10-31 11:24:14',NULL,NULL);
/*!40000 ALTER TABLE `scene` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `story`
--

DROP TABLE IF EXISTS `story`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `story` (
  `id` int NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) NOT NULL,
  `series` varchar(100) DEFAULT NULL,
  `series_no` int DEFAULT NULL,
  `status` tinyint DEFAULT NULL,
  `title` varchar(100) DEFAULT NULL,
  `updated_at` datetime(6) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `story`
--

LOCK TABLES `story` WRITE;
/*!40000 ALTER TABLE `story` DISABLE KEYS */;
/*!40000 ALTER TABLE `story` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-01 17:54:51
