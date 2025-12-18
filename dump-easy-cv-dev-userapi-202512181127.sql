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
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'superadmin','$argon2id$v=19$m=65536,t=3,p=2$/RAsB2/p5ZSLEKjVdsYvng$UOI/GrUajhS366pW0ebYU/qcydZwLNAdZlxGMe9DbWM','Super','Admin','eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiI3MmUzNWViZi0yMGY5LTQ0NjYtYjNhNS05NTc3YTFkZWFlMmQiLCJzdWIiOiIxIiwiaXNzIjoiZWFzeWN2LWJmZi13ZWItYXBwIiwiaWF0IjoxNzY0ODY0MjUxLCJ1c2VybmFtZSI6InN1cGVyYWRtaW4iLCJleHAiOjE3NjQ4NjkyNTF9.8k8fWiVo8a2JdneirOElGfZWQ1pGnsjVKq5VaIcEz00','SUPERADMIN','superadmin@company.com'),(2,'admin','$argon2id$v=19$m=65536,t=3,p=2$gQrZUkD5QYP0DOuLv/52KA$RaP7aVtdmf0HsNIeuAkN0LrKMxCJK1ZgpF6E2QsHqpc','Main','Admin','eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiJjNDYzM2NjNC02NTRkLTQzOGYtOWNkYi1mZmQ2OGNiZWEyMmQiLCJzdWIiOiIyIiwiaXNzIjoiZWFzeWN2LWJmZi13ZWItYXBwIiwiaWF0IjoxNzY0NTg0OTYzLCJ1c2VybmFtZSI6ImFkbWluIiwiZXhwIjoxNzY0NTg5OTYzfQ.3jG3j7bzCXXii72BmAyLy1oOpM4rW--kZpZzYzBj4qI','ADMIN','admin@company.com'),(3,'manager1','$argon2id$v=19$m=65536,t=3,p=2$XI7zCazBYMLFODrI7QRVXw$xT00YxUDWULra14clWOB/fnxRlmD2FAKBta0Mi3sKTs','Manager','One','eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiJmNmE3YjU1Ny0zNWUxLTQ5MTMtOWFmYy0zMmRiZjM5YzRlMzYiLCJzdWIiOiIzIiwiaXNzIjoiZWFzeWN2LWJmZi13ZWItYXBwIiwiaWF0IjoxNzY0ODY0NDg2LCJ1c2VybmFtZSI6Im1hbmFnZXIxIiwiZXhwIjoxNzY0ODY5NDg2fQ.MoiGXjF2sbojKpwloiDzT0mLFB1XQ0YzQQ0bqYHO-Lk','MANAGER','manager1@company.com'),(4,'manager2','$argon2id$v=19$m=65536,t=3,p=2$qdegIVmn8dDt2iQjPAJavA$ZUYXZINplS3Rp9+x2IDouUdSipm8y3GOVXsBpI5tVkA','Manager','Two','eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiI3NTY5MTg5My05YWRlLTQ2NDktYTMxZS1kOTNmNDE3MzQxZGMiLCJzdWIiOiI0IiwiaXNzIjoiZWFzeWN2LWJmZi13ZWItYXBwIiwiaWF0IjoxNzY0NzQ5NTIyLCJ1c2VybmFtZSI6Im1hbmFnZXIyIiwiZXhwIjoxNzY0NzU0NTIyfQ.A5IldxF0VDOJ5OImE3FeM4_8FsyUupGs00XPE8n34-s','MANAGER','manager2@company.com'),(5,'emp_m1_1','$argon2id$v=19$m=65536,t=3,p=2$cPWO2w9SoGuaytfpExdctw$Hd/Wrk+BPYEljcnUH3uDhM0lmemzx9lCzAZAu7XhFB0','Employee','M1_1','eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiJiNjgyNDJhYS0yODhlLTQxMmMtYTA3OC1kNGFmNDU5ZWM4MWQiLCJzdWIiOiI1IiwiaXNzIjoiZWFzeWN2LWJmZi13ZWItYXBwIiwiaWF0IjoxNzY0MzYzODY1LCJ1c2VybmFtZSI6ImVtcF9tMV8xIiwiZXhwIjoxNzY0MzY4ODY1fQ.GK1I4Mjf7SjW2Ce15qNEHPtHinGhRW95CgqVb0lhUN0','EMPLOYEE','emp_m1_1@company.com'),(6,'emp_m1_2','$argon2id$v=19$m=65536,t=3,p=2$WJqKvxqc5D7la6XIzpRqkA$ZYmCBaXeBeMve1Spevpcq0nmZ2WoPbPtkUt/gdlJOlg','Employee','M1_2','eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiIwZTE3NzEwNS01MDM4LTRmMDctOWZjZS01MzJlZTJkYmE4Y2IiLCJzdWIiOiI2IiwiaXNzIjoiZWFzeWN2LWJmZi13ZWItYXBwIiwiaWF0IjoxNzY0NTgyNzM1LCJ1c2VybmFtZSI6ImVtcF9tMV8yIiwiZXhwIjoxNzY0NTg3NzM1fQ.a6Hbpb6oSBvPSYGFi3n42svWDozVle9WCsNxq27IwZA','EMPLOYEE','emp_m1_2@company.com'),(7,'emp_m1_3','$argon2id$v=19$m=65536,t=3,p=2$Nvgmn8yFvj+ZPGqV1bzhGg$2aqBAhVTaxiJasICuHL/m92fWvn+Kqqzsl/br63Xt4g','Employee','M1_3',NULL,'EMPLOYEE','emp_m1_3@company.com'),(8,'emp_m1_4','$argon2id$v=19$m=65536,t=3,p=2$qQdkbGtgqzyIOJ/0G/aC0w$iGCU0sFwDbZV7/jI7lYzdMhYsU+HNx7Ci1A0uAgtjAY','Employee','M1_4',NULL,'EMPLOYEE','emp_m1_4@company.com'),(9,'emp_m1_5','$argon2id$v=19$m=65536,t=3,p=2$4aFxWuEmvcxkGCJyhy69gA$sJnVzjQ7Qfintlc4J3Z4EbBpda+4cybFHrHvw/2EIvw','Employee','M1_5',NULL,'EMPLOYEE','emp_m1_5@company.com'),(10,'emp_m1_6','$argon2id$v=19$m=65536,t=3,p=2$lqXPCo8cvo15f3y5x2EuTg$JUklPPlfBbEglZns6ZPZl6oPCppPit2zeLcGMfy3Uqs','Employee','M1_6',NULL,'EMPLOYEE','emp_m1_6@company.com'),(11,'emp_m1_7','$argon2id$v=19$m=65536,t=3,p=2$9C7k/5HLxmCzW0g1lsJXtg$8GWWSYoljzJpAX36pXbXn+0HaG/+N6ceMAdeexnke8M','Employee','M1_7',NULL,'EMPLOYEE','emp_m1_7@company.com'),(12,'emp_m1_8','$argon2id$v=19$m=65536,t=3,p=2$5XlIB6TixwgT6tmCVTlwrA$T2ZyG90e5eZ0zMKbGMn84LG81JV1kM2KzYw5K1YaUAI','Employee','M1_8',NULL,'EMPLOYEE','emp_m1_8@company.com'),(13,'emp_m2_1','$argon2id$v=19$m=65536,t=3,p=2$Nfy5oThy53j/259h80ZqVg$z0jXd+OBA5tDBZQ9A59x5sdSWzCeuCq2QIL4IJBDSEI','Employee','M2_1',NULL,'EMPLOYEE','emp_m2_1@company.com'),(14,'emp_m2_2','$argon2id$v=19$m=65536,t=3,p=2$fW5/cWcSnqEGNy0wwlPQQA$opoSUyF6fmz9ZUjLC79i6ScbWQ63rjWN5/tXGuk+nWs','Employee','M2_2',NULL,'EMPLOYEE','emp_m2_2@company.com'),(15,'emp_m2_3','$argon2id$v=19$m=65536,t=3,p=2$i5eKgn2KVBF2oMk8Z/ADAQ$4YSVZ00A2u9BS/vetNz/HhDzu1Xb8jmYASVePj24vQo','Employee','M2_3',NULL,'EMPLOYEE','emp_m2_3@company.com'),(16,'emp_m2_4','$argon2id$v=19$m=65536,t=3,p=2$Ow+cRKzywCyXhlkMMyAHyw$CBQbmILa7Jb/otlh1V/UItiM/zg4zwSmSStycoJ8bxA','Employee','M2_4',NULL,'EMPLOYEE','emp_m2_4@company.com'),(17,'emp_m2_5','$argon2id$v=19$m=65536,t=3,p=2$qSJJHvbR3lHOn0TcWfv7Qg$MJXlgrgEd+CaifNMoAFJIQDfh0IT65NEdbp2GbEweLo','Employee','M2_5',NULL,'EMPLOYEE','emp_m2_5@company.com'),(18,'emp_m2_6','$argon2id$v=19$m=65536,t=3,p=2$yEeWXp8bmeVWrv5kaQtJJg$VmfhKypUpQGHLUrgI3uNhMiNG6sL7vfWlVNzwv9mJM0','Employee','M2_6',NULL,'EMPLOYEE','emp_m2_6@company.com'),(19,'emp_m2_7','$argon2id$v=19$m=65536,t=3,p=2$Taz9wKi+Fk6JxPE5Hg1a9g$TUKMTVA0CY91zwufkZeLKvEnF/v2vvLWVkQIlRoQmSc','Employee','M2_7',NULL,'EMPLOYEE','emp_m2_7@company.com'),(20,'emp_m2_8','$argon2id$v=19$m=65536,t=3,p=2$INKzqEsQgEjJWLszvHEqjw$qoZLHaQmEyyAgXWdF+dLUv7cYIDJ97JJ549POfYee+c','Employee','M2_8',NULL,'EMPLOYEE','emp_m2_8@company.com'),(22,'giuseppe','$argon2id$v=19$m=65536,t=3,p=2$3qLp9orCGNvoP+v4UsMB+Q$c+9/V9BFrpVDh5ifiUcdwnewQwfoolr2onhl2VE7BtQ','Giuseppe','Falcone','eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiJiMGVhMGU5MS02ZjcyLTRjYjMtOTAwYy0wM2ZiMzIwMWU5MzUiLCJzdWIiOiIyMiIsImlzcyI6ImVhc3ljdi1iZmYtd2ViLWFwcCIsImlhdCI6MTc2NDY5MzcxOSwidXNlcm5hbWUiOiJnaXVzZXBwZSIsImV4cCI6MTc2NDY5ODcxOX0._mBglt4e1icQk2qhxo0IjSA5qoVp7sKG0L5kFhaZ6nQ','EMPLOYEE','giuseppe.falcone@company.com');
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
) ENGINE=InnoDB AUTO_INCREMENT=302 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_domain_option`
--

LOCK TABLES `user_domain_option` WRITE;
/*!40000 ALTER TABLE `user_domain_option` DISABLE KEYS */;
INSERT INTO `user_domain_option` VALUES (73,1,2,6,5),(74,1,2,8,5),(75,2,2,7,4),(76,2,1,1,5),(77,3,2,7,5),(78,3,2,8,4),(79,3,4,18,3),(80,3,3,16,3),(81,4,2,7,5),(82,4,4,19,3),(83,4,3,13,3),(84,5,4,18,4),(85,5,3,16,4),(89,7,4,18,3),(90,7,2,7,4),(91,8,4,18,2),(92,9,4,18,3),(93,10,3,13,2),(94,11,4,18,1),(95,12,3,16,3),(96,13,4,19,4),(97,13,3,13,4),(98,14,4,19,5),(99,14,4,20,3),(100,15,4,20,5),(101,15,3,15,5),(102,16,4,20,4),(103,16,3,15,3),(104,17,4,19,4),(105,17,2,8,4),(106,18,4,19,2),(107,19,3,15,2),(108,20,4,20,3),(299,22,2,6,5),(300,22,4,18,3),(301,22,2,11,2);
/*!40000 ALTER TABLE `user_domain_option` ENABLE KEYS */;
UNLOCK TABLES;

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
INSERT INTO `employee_manager` VALUES (5,3),(6,3),(7,3),(8,3),(9,3),(10,3),(11,3),(12,3),(13,4),(14,4),(15,4),(16,4),(17,4),(18,4),(19,4),(20,4),(22,4);
/*!40000 ALTER TABLE `employee_manager` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-18 11:27:31
