-- MySQL dump 10.13  Distrib 8.0.19, for Win64 (x86_64)
--
-- Host: localhost    Database: easy-cv-dev
-- ------------------------------------------------------
-- Server version	8.0.43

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

--
-- Table structure for table `employee_manager`
--

DROP TABLE IF EXISTS `employee_manager`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employee_manager` (
  `employee_id` bigint NOT NULL,
  `manager_id` bigint NOT NULL,
  PRIMARY KEY (`employee_id`,`manager_id`),
  KEY `manager_id` (`manager_id`),
  CONSTRAINT `fk_em_employee` FOREIGN KEY (`employee_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_em_manager` FOREIGN KEY (`manager_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employee_manager`
--

LOCK TABLES `employee_manager` WRITE;
/*!40000 ALTER TABLE `employee_manager` DISABLE KEYS */;
INSERT INTO `employee_manager` VALUES (5,3),(6,3),(7,3),(8,3),(9,3),(10,3),(11,3),(12,3),(13,4),(14,4),(15,4),(16,4),(17,4),(18,4),(19,4),(20,4);
/*!40000 ALTER TABLE `employee_manager` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password_hash` varchar(128) COLLATE utf8mb4_unicode_ci NOT NULL,
  `first_name` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `last_name` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `refresh_token` varchar(1024) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `role` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(254) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`),
  KEY `username_2` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'superadmin','$argon2id$v=19$m=65536,t=3,p=2$pR38lc0XRNdFe6VMtzGJAw$K3YrGC77VlUWCdiTD5qvouPVqJibpdZSJA7hc8wrtlY','Super','Admin',NULL,'SUPERADMIN','superadmin@company.com'),(2,'admin','$argon2id$v=19$m=65536,t=3,p=2$73Zt1bxTRouRvy6F2Oa/aQ$hF+wUNDgwb24EP/Y7TG3YzzMi7NzqivvtQ9giL+VNb8','Main','Admin',NULL,'ADMIN','admin@company.com'),(3,'manager1','$argon2id$v=19$m=65536,t=3,p=2$XI7zCazBYMLFODrI7QRVXw$xT00YxUDWULra14clWOB/fnxRlmD2FAKBta0Mi3sKTs','Manager','One',NULL,'MANAGER','manager1@company.com'),(4,'manager2','$argon2id$v=19$m=65536,t=3,p=2$qdegIVmn8dDt2iQjPAJavA$ZUYXZINplS3Rp9+x2IDouUdSipm8y3GOVXsBpI5tVkA','Manager','Two',NULL,'MANAGER','manager2@company.com'),(5,'emp_m1_1','$argon2id$v=19$m=65536,t=3,p=2$cPWO2w9SoGuaytfpExdctw$Hd/Wrk+BPYEljcnUH3uDhM0lmemzx9lCzAZAu7XhFB0','Employee','M1_1',NULL,'EMPLOYEE','emp_m1_1@company.com'),(6,'emp_m1_2','$argon2id$v=19$m=65536,t=3,p=2$WJqKvxqc5D7la6XIzpRqkA$ZYmCBaXeBeMve1Spevpcq0nmZ2WoPbPtkUt/gdlJOlg','Employee','M1_2',NULL,'EMPLOYEE','emp_m1_2@company.com'),(7,'emp_m1_3','$argon2id$v=19$m=65536,t=3,p=2$Nvgmn8yFvj+ZPGqV1bzhGg$2aqBAhVTaxiJasICuHL/m92fWvn+Kqqzsl/br63Xt4g','Employee','M1_3',NULL,'EMPLOYEE','emp_m1_3@company.com'),(8,'emp_m1_4','$argon2id$v=19$m=65536,t=3,p=2$qQdkbGtgqzyIOJ/0G/aC0w$iGCU0sFwDbZV7/jI7lYzdMhYsU+HNx7Ci1A0uAgtjAY','Employee','M1_4',NULL,'EMPLOYEE','emp_m1_4@company.com'),(9,'emp_m1_5','$argon2id$v=19$m=65536,t=3,p=2$4aFxWuEmvcxkGCJyhy69gA$sJnVzjQ7Qfintlc4J3Z4EbBpda+4cybFHrHvw/2EIvw','Employee','M1_5',NULL,'EMPLOYEE','emp_m1_5@company.com'),(10,'emp_m1_6','$argon2id$v=19$m=65536,t=3,p=2$lqXPCo8cvo15f3y5x2EuTg$JUklPPlfBbEglZns6ZPZl6oPCppPit2zeLcGMfy3Uqs','Employee','M1_6',NULL,'EMPLOYEE','emp_m1_6@company.com'),(11,'emp_m1_7','$argon2id$v=19$m=65536,t=3,p=2$9C7k/5HLxmCzW0g1lsJXtg$8GWWSYoljzJpAX36pXbXn+0HaG/+N6ceMAdeexnke8M','Employee','M1_7',NULL,'EMPLOYEE','emp_m1_7@company.com'),(12,'emp_m1_8','$argon2id$v=19$m=65536,t=3,p=2$5XlIB6TixwgT6tmCVTlwrA$T2ZyG90e5eZ0zMKbGMn84LG81JV1kM2KzYw5K1YaUAI','Employee','M1_8',NULL,'EMPLOYEE','emp_m1_8@company.com'),(13,'emp_m2_1','$argon2id$v=19$m=65536,t=3,p=2$Nfy5oThy53j/259h80ZqVg$z0jXd+OBA5tDBZQ9A59x5sdSWzCeuCq2QIL4IJBDSEI','Employee','M2_1',NULL,'EMPLOYEE','emp_m2_1@company.com'),(14,'emp_m2_2','$argon2id$v=19$m=65536,t=3,p=2$fW5/cWcSnqEGNy0wwlPQQA$opoSUyF6fmz9ZUjLC79i6ScbWQ63rjWN5/tXGuk+nWs','Employee','M2_2',NULL,'EMPLOYEE','emp_m2_2@company.com'),(15,'emp_m2_3','$argon2id$v=19$m=65536,t=3,p=2$i5eKgn2KVBF2oMk8Z/ADAQ$4YSVZ00A2u9BS/vetNz/HhDzu1Xb8jmYASVePj24vQo','Employee','M2_3',NULL,'EMPLOYEE','emp_m2_3@company.com'),(16,'emp_m2_4','$argon2id$v=19$m=65536,t=3,p=2$Ow+cRKzywCyXhlkMMyAHyw$CBQbmILa7Jb/otlh1V/UItiM/zg4zwSmSStycoJ8bxA','Employee','M2_4',NULL,'EMPLOYEE','emp_m2_4@company.com'),(17,'emp_m2_5','$argon2id$v=19$m=65536,t=3,p=2$qSJJHvbR3lHOn0TcWfv7Qg$MJXlgrgEd+CaifNMoAFJIQDfh0IT65NEdbp2GbEweLo','Employee','M2_5',NULL,'EMPLOYEE','emp_m2_5@company.com'),(18,'emp_m2_6','$argon2id$v=19$m=65536,t=3,p=2$yEeWXp8bmeVWrv5kaQtJJg$VmfhKypUpQGHLUrgI3uNhMiNG6sL7vfWlVNzwv9mJM0','Employee','M2_6',NULL,'EMPLOYEE','emp_m2_6@company.com'),(19,'emp_m2_7','$argon2id$v=19$m=65536,t=3,p=2$Taz9wKi+Fk6JxPE5Hg1a9g$TUKMTVA0CY91zwufkZeLKvEnF/v2vvLWVkQIlRoQmSc','Employee','M2_7',NULL,'EMPLOYEE','emp_m2_7@company.com'),(20,'emp_m2_8','$argon2id$v=19$m=65536,t=3,p=2$INKzqEsQgEjJWLszvHEqjw$qoZLHaQmEyyAgXWdF+dLUv7cYIDJ97JJ549POfYee+c','Employee','M2_8',NULL,'EMPLOYEE','emp_m2_8@company.com');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_domain_option`
--

DROP TABLE IF EXISTS `user_domain_option`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_domain_option` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL,
  `domain_id` bigint NOT NULL,
  `domain_option_id` bigint NOT NULL,
  `grade` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_udo_user` (`user_id`),
  CONSTRAINT `fk_udo_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `chk_grade_range` CHECK (((`grade` >= 0) and (`grade` <= 5)))
) ENGINE=InnoDB AUTO_INCREMENT=109 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_domain_option`
--

LOCK TABLES `user_domain_option` WRITE;
/*!40000 ALTER TABLE `user_domain_option` DISABLE KEYS */;
INSERT INTO `user_domain_option` VALUES (73,1,2,6,5),(74,1,2,8,5),(75,2,2,7,4),(76,2,1,1,5),(77,3,2,7,5),(78,3,2,8,4),(79,3,4,18,3),(80,3,3,16,3),(81,4,2,7,5),(82,4,4,19,3),(83,4,3,13,3),(84,5,4,18,4),(85,5,3,16,4),(86,6,4,18,5),(87,6,3,16,5),(88,6,3,13,3),(89,7,4,18,3),(90,7,2,7,4),(91,8,4,18,2),(92,9,4,18,3),(93,10,3,13,2),(94,11,4,18,1),(95,12,3,16,3),(96,13,4,19,4),(97,13,3,13,4),(98,14,4,19,5),(99,14,4,20,3),(100,15,4,20,5),(101,15,3,15,5),(102,16,4,20,4),(103,16,3,15,3),(104,17,4,19,4),(105,17,2,8,4),(106,18,4,19,2),(107,19,3,15,2),(108,20,4,20,3);
/*!40000 ALTER TABLE `user_domain_option` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-04 17:08:12
