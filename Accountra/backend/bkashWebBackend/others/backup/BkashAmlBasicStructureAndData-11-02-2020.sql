CREATE DATABASE  IF NOT EXISTS `aml360_uat` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `aml360_uat`;
-- MySQL dump 10.13  Distrib 5.7.27, for Linux (x86_64)
--
-- Host: 192.168.200.26    Database: aml360_uat
-- ------------------------------------------------------
-- Server version	8.0.18

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `agent`
--

DROP TABLE IF EXISTS `agent`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `agent` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `account_number` varchar(255) DEFAULT NULL,
  `account_status` bit(1) DEFAULT NULL,
  `agent_code` varchar(255) DEFAULT NULL,
  `agent_name` varchar(255) DEFAULT NULL,
  `business_area` varchar(255) DEFAULT NULL,
  `dh_master_acct_number` varchar(255) DEFAULT NULL,
  `discontinue_status` bit(1) DEFAULT NULL,
  `distributor_house` varchar(255) DEFAULT NULL,
  `district_name` varchar(255) DEFAULT NULL,
  `dso_acct_number` varchar(255) DEFAULT NULL,
  `identity_status` bit(1) DEFAULT NULL,
  `operator_status` bit(1) DEFAULT NULL,
  `organization_tin` varchar(255) DEFAULT NULL,
  `ownership_type` varchar(255) DEFAULT NULL,
  `photo_type_id` varchar(255) DEFAULT NULL,
  `region_name` varchar(255) DEFAULT NULL,
  `registration_date` timestamp NULL DEFAULT NULL,
  `shop_address` varchar(255) DEFAULT NULL,
  `shop_name` varchar(255) DEFAULT NULL,
  `state_tag` varchar(255) DEFAULT NULL,
  `status` bit(1) DEFAULT NULL,
  `thana_name` varchar(255) DEFAULT NULL,
  `till_status` bit(1) DEFAULT NULL,
  `tl_expiry_date` timestamp NULL DEFAULT NULL,
  `trade_licence_effective_date` timestamp NULL DEFAULT NULL,
  `trade_license_no` varchar(255) DEFAULT NULL,
  `type_of_business` varchar(255) DEFAULT NULL,
  `vat_registration_no` varchar(255) DEFAULT NULL,
  `dso_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKfeu4u1x0n0072qu8exdf9gwxg` (`dso_id`),
  CONSTRAINT `FKfeu4u1x0n0072qu8exdf9gwxg` FOREIGN KEY (`dso_id`) REFERENCES `dso` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `agent`
--

LOCK TABLES `agent` WRITE;
/*!40000 ALTER TABLE `agent` DISABLE KEYS */;
INSERT INTO `agent` VALUES (1,'2020-01-14 21:48:06.000000','2020-01-25 21:50:27.000000','01824967336',_binary '','03','Forid Enterprise','Dhaka','01839597856',_binary '\0','AIRTEL','Dhaka','01809688102',_binary '',_binary '','or-1212','personal','ph_type-1','Dhaka','2020-01-14 15:49:23','ag-shop-add-1','ag-shop-name-1','Dhaka',_binary '','ag-thana-1',_binary '','2020-01-14 15:50:07','2020-01-25 15:50:09','5151','shop keeping','121',1),(2,'2020-01-21 16:20:48.000000',NULL,'01824967339',_binary '','05','Habib Enterprise','Dhaka','01839597856',_binary '\0','dh1','Dhaka','01809688102',_binary '',_binary '','or-1313','personal','ph_type-2','Dhaka','2020-01-15 15:49:23','ag-shop-add-2','ag-shop-name-2','Dhaka',_binary '','ag-thana-2',_binary '',NULL,NULL,NULL,'shop keeping','192',1),(3,'2020-01-21 16:20:48.000000',NULL,'01524967338',_binary '','06','Sahid Enterprise','Dhaka','01839597856',_binary '\0','dh1','Dhaka','01809688103',_binary '',_binary '','or-13133','personal','ph_type-3','Dhaka','2020-01-16 15:49:23','ag-shop-add-3','ag-shop-name-3','Dhaka',_binary '','ag-thana-3',_binary '',NULL,NULL,NULL,'shop keeping','182',2),(4,'2020-01-21 16:20:48.000000',NULL,'01524967333',_binary '','07','Jabir Enterprise','Dhaka','01839597856',_binary '\0','dh1','Dhaka','01809688103',_binary '',_binary '','or-131345','personal','ph_type-4','Dhaka','2020-01-17 15:49:23','ag-shop-add-4','ag-shop-name-4','Dhaka',_binary '','ag-thana-4',_binary '',NULL,NULL,NULL,'shop keeping','162',2),(5,'2020-01-21 16:20:48.000000',NULL,'01924967346',_binary '','08','Bashar Enterprise','Rangpur','01839597857',_binary '\0','dh2','Rangpur','01809688104',_binary '',_binary '','or-131345','personal','ph_type-5','Rangpur','2020-01-18 15:49:23','ag-shop-add-5','ag-shop-name-5','Rangpur',_binary '','ag-thana-5',_binary '',NULL,NULL,NULL,'shop keeping','172',1),(6,'2020-01-21 16:20:48.000000',NULL,'01924967536',_binary '','09','Kamal Enterprise','Rangpur','01839597857',_binary '\0','dh2','Rangpur','01809688104',_binary '',_binary '','or-13134534','personal','ph_type-6','Rangpur','2020-01-19 15:49:23','ag-shop-add-6','ag-shop-name-6','Rangpur',_binary '','ag-thana-6',_binary '',NULL,NULL,NULL,'shop keeping','152',1),(7,'2020-01-21 16:20:48.000000',NULL,'01724967396',_binary '','10','Sagir Enterprise','Rangpur','01839597858',_binary '\0','dh2','Rangpur','01809688104',_binary '',_binary '','or-1313','personal','ph_type-7','Rangpur','2020-01-20 15:49:23','ag-shop-add-7','ag-shop-name-7','Rangpur',_binary '','ag-thana-7',_binary '',NULL,NULL,NULL,'shop keeping','112',1),(8,'2020-01-21 16:20:48.000000',NULL,'01713489305',_binary '','01','Ma Enterprise','Dhaka','01839597858',_binary '\0','Ma Enterprise','Dhaka','01709688100',_binary '',_binary '','3421345','personal','ph_type-8','Dhaka','2020-01-21 15:49:23','Road-9, House-9,Rupnagar(R/A)','Jimil Pharmacy','dhaka',_binary '','mirpur',_binary '',NULL,NULL,NULL,'shop keeping','122',1),(9,'2020-01-21 16:20:48.000000',NULL,'01713489306',_binary '','02','Baba Enterprise','Dhaka','01839597858',_binary '\0','Baba Enterprise','Dhaka','01709688100',_binary '',_binary '','3421346','personal','ph_type-9','Dhaka','2020-01-21 15:49:23','Road-9, House-18, Mukti Housing','Mukta Telecom','dhaka',_binary '','gendaria',_binary '',NULL,NULL,NULL,'shop keeping','123',1);
/*!40000 ALTER TABLE `agent` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `agent_transaction`
--

DROP TABLE IF EXISTS `agent_transaction`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `agent_transaction` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `b2b_amount_sent_last` decimal(19,2) DEFAULT NULL,
  `b2b_last_day_amount_received` timestamp NULL DEFAULT NULL,
  `b2b_last_day_amount_sent` timestamp NULL DEFAULT NULL,
  `b2b_last_received_amount` decimal(19,2) DEFAULT NULL,
  `b2b_sixty_days_amount_sent_last` decimal(19,2) DEFAULT NULL,
  `b2b_total_sixty_days_amount_received` decimal(19,2) DEFAULT NULL,
  `last_day_customer_acc_registration` timestamp NULL DEFAULT NULL,
  `sixty_days_amount_cash_in_avg_last` decimal(19,2) DEFAULT NULL,
  `sixty_days_amount_cash_in_last` decimal(19,2) DEFAULT NULL,
  `sixty_days_amount_cash_out_avg_last` decimal(19,2) DEFAULT NULL,
  `sixty_days_amount_cash_out_last` decimal(19,2) DEFAULT NULL,
  `sixty_days_total_customer_acc_registration_last` int(11) DEFAULT NULL,
  `sixty_days_total_rejected_kyc_last` int(11) DEFAULT NULL,
  `unique_ci_customer_last` int(11) DEFAULT NULL,
  `unique_co_customer_last` int(11) DEFAULT NULL,
  `agent_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK3ara51eipm89wcpy1xap6u57a` (`agent_id`),
  CONSTRAINT `FK3ara51eipm89wcpy1xap6u57a` FOREIGN KEY (`agent_id`) REFERENCES `agent` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `agent_transaction`
--

LOCK TABLES `agent_transaction` WRITE;
/*!40000 ALTER TABLE `agent_transaction` DISABLE KEYS */;
/*!40000 ALTER TABLE `agent_transaction` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `assessee`
--

DROP TABLE IF EXISTS `assessee`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `assessee` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `assessee_type` varchar(255) DEFAULT NULL,
  `create_by_id` int(11) DEFAULT NULL,
  `updated_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKtasa8y33rhnob7udufnbqudg3` (`create_by_id`),
  KEY `FKi6tl7ml93taqgp1auckc72b9x` (`updated_by_id`),
  CONSTRAINT `FKi6tl7ml93taqgp1auckc72b9x` FOREIGN KEY (`updated_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKtasa8y33rhnob7udufnbqudg3` FOREIGN KEY (`create_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `assessee`
--

LOCK TABLES `assessee` WRITE;
/*!40000 ALTER TABLE `assessee` DISABLE KEYS */;
INSERT INTO `assessee` VALUES (1,'2020-02-10 19:43:48.000000',NULL,'AGENT',1,NULL),(2,'2020-02-10 19:43:48.000000',NULL,'MERCHANT',1,NULL),(3,'2020-02-10 19:43:48.000000',NULL,'DH',1,NULL),(4,'2020-02-10 19:43:48.000000',NULL,'DSO',1,NULL),(5,'2020-02-10 19:43:48.000000',NULL,'DAO',1,NULL);
/*!40000 ALTER TABLE `assessee` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cao_kpi_records`
--

DROP TABLE IF EXISTS `cao_kpi_records`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `cao_kpi_records` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `achieved_edd` int(11) DEFAULT NULL,
  `achieved_random` int(11) DEFAULT NULL,
  `month` varchar(255) DEFAULT NULL,
  `year` int(11) DEFAULT NULL,
  `assessee_id` int(11) DEFAULT NULL,
  `assigned_by_id` int(11) DEFAULT NULL,
  `cao_id` int(11) DEFAULT NULL,
  `kpi_id` int(11) DEFAULT NULL,
  `region_id` int(11) DEFAULT NULL,
  `updated_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKhafsn85mgdr76kebhiu7wknry` (`assessee_id`),
  KEY `FK4yjs08e3uxo9rqok2ldrigjke` (`assigned_by_id`),
  KEY `FK42hc6086fpdcbyvfua6j6viq6` (`cao_id`),
  KEY `FK9eta3h79x0iuifk4702j5sau` (`kpi_id`),
  KEY `FK81clrv3051rj0uv7hom954ccs` (`region_id`),
  KEY `FK66qw92iijmexjlj5w4fiqe9od` (`updated_by_id`),
  CONSTRAINT `FK42hc6086fpdcbyvfua6j6viq6` FOREIGN KEY (`cao_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FK4yjs08e3uxo9rqok2ldrigjke` FOREIGN KEY (`assigned_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FK66qw92iijmexjlj5w4fiqe9od` FOREIGN KEY (`updated_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FK81clrv3051rj0uv7hom954ccs` FOREIGN KEY (`region_id`) REFERENCES `region` (`id`),
  CONSTRAINT `FK9eta3h79x0iuifk4702j5sau` FOREIGN KEY (`kpi_id`) REFERENCES `kpi` (`id`),
  CONSTRAINT `FKhafsn85mgdr76kebhiu7wknry` FOREIGN KEY (`assessee_id`) REFERENCES `assessee` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cao_kpi_records`
--

LOCK TABLES `cao_kpi_records` WRITE;
/*!40000 ALTER TABLE `cao_kpi_records` DISABLE KEYS */;
/*!40000 ALTER TABLE `cao_kpi_records` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dao`
--

DROP TABLE IF EXISTS `dao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `dao` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `account_number` varchar(255) DEFAULT NULL,
  `agent_code` varchar(255) DEFAULT NULL,
  `business_area` varchar(255) DEFAULT NULL,
  `dao_name` varchar(255) DEFAULT NULL,
  `dh_account_number` varchar(255) DEFAULT NULL,
  `dh_name` varchar(255) DEFAULT NULL,
  `discontinue_status` bit(1) DEFAULT NULL,
  `district_name` varchar(255) DEFAULT NULL,
  `operator_name` varchar(255) DEFAULT NULL,
  `operator_status` bit(1) DEFAULT NULL,
  `region_name` varchar(255) DEFAULT NULL,
  `registration_date` timestamp NULL DEFAULT NULL,
  `status` bit(1) DEFAULT NULL,
  `thana_name` varchar(255) DEFAULT NULL,
  `till_status` bit(1) DEFAULT NULL,
  `created_by_id` int(11) DEFAULT NULL,
  `dh_id` int(11) DEFAULT NULL,
  `updated_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKl53rga70r4aumvpsdi78uvaxo` (`created_by_id`),
  KEY `FK2fomoung7qj6ldkvxc66r1dcj` (`dh_id`),
  KEY `FK44eb72r1u01jnnfi86ghrx50j` (`updated_by_id`),
  CONSTRAINT `FK2fomoung7qj6ldkvxc66r1dcj` FOREIGN KEY (`dh_id`) REFERENCES `dh` (`id`),
  CONSTRAINT `FK44eb72r1u01jnnfi86ghrx50j` FOREIGN KEY (`updated_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKl53rga70r4aumvpsdi78uvaxo` FOREIGN KEY (`created_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dao`
--

LOCK TABLES `dao` WRITE;
/*!40000 ALTER TABLE `dao` DISABLE KEYS */;
INSERT INTO `dao` VALUES (1,'2020-01-25 18:38:05.000000','2020-01-25 18:38:16.000000','01733858585',NULL,'Dhaka','Hasib Khan','01839597856',NULL,_binary '','Dhaka','Hasib',_binary '','Dhaka','2020-01-25 12:40:41',_binary '','Tejgaon',_binary '',NULL,1,NULL),(2,'2020-01-25 20:23:44.000000','2020-01-25 20:23:48.000000','01733858586',NULL,'Dhaka','Alamin Khan','01839597856',NULL,_binary '','Dhaka','Al Amin',_binary '','Dhaka','2020-01-25 12:40:41',_binary '','Gulshan',_binary '',NULL,1,NULL);
/*!40000 ALTER TABLE `dao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `daotransaction`
--

DROP TABLE IF EXISTS `daotransaction`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `daotransaction` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `b2b_received_amount` decimal(19,2) DEFAULT NULL,
  `e_kyc_whitelisted` bit(1) DEFAULT NULL,
  `registration_count` int(11) DEFAULT NULL,
  `rejection_count` int(11) DEFAULT NULL,
  `total_cash_in` decimal(19,2) DEFAULT NULL,
  `total_commission` decimal(19,2) DEFAULT NULL,
  `dao_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKp2pkayfp67e5qihbs77s9u18f` (`dao_id`),
  CONSTRAINT `FKp2pkayfp67e5qihbs77s9u18f` FOREIGN KEY (`dao_id`) REFERENCES `dao` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `daotransaction`
--

LOCK TABLES `daotransaction` WRITE;
/*!40000 ALTER TABLE `daotransaction` DISABLE KEYS */;
INSERT INTO `daotransaction` VALUES (1,NULL,NULL,10.00,NULL,10,10,10.00,10.00,1),(2,NULL,NULL,20.00,NULL,20,20,20.00,20.00,2);
/*!40000 ALTER TABLE `daotransaction` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dh`
--

DROP TABLE IF EXISTS `dh`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `dh` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `account_number` varchar(255) DEFAULT NULL,
  `account_status` bit(1) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `business_area` varchar(255) DEFAULT NULL,
  `business_region` varchar(255) DEFAULT NULL,
  `business_type` varchar(255) DEFAULT NULL,
  `dh_code` varchar(255) DEFAULT NULL,
  `dh_name` varchar(255) DEFAULT NULL,
  `operator_status` bit(1) DEFAULT NULL,
  `owner_name` varchar(255) DEFAULT NULL,
  `region_name` varchar(255) DEFAULT NULL,
  `registration_date` timestamp NULL DEFAULT NULL,
  `status` bit(1) DEFAULT NULL,
  `till_status` bit(1) DEFAULT NULL,
  `tl_expiry_date` timestamp NULL DEFAULT NULL,
  `created_by_id` int(11) DEFAULT NULL,
  `updated_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKpo5sqc8cmtvcq94gluu98y29c` (`created_by_id`),
  KEY `FKal07giasu02sf3yfpaxdg8h1a` (`updated_by_id`),
  CONSTRAINT `FKal07giasu02sf3yfpaxdg8h1a` FOREIGN KEY (`updated_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKpo5sqc8cmtvcq94gluu98y29c` FOREIGN KEY (`created_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dh`
--

LOCK TABLES `dh` WRITE;
/*!40000 ALTER TABLE `dh` DISABLE KEYS */;
INSERT INTO `dh` VALUES (1,'2020-01-14 15:59:07.000000','2020-01-14 16:03:01.000000','01839597856',_binary '','House-25, Road-134, Motizil, Plaza Keari, 5th Floor, Motizil,Dhaka','Dhaka South','Dhaka',NULL,'1234','AIRTEL',_binary '',NULL,'Dhaka','2020-01-14 10:02:51',_binary '',_binary '','2020-01-14 10:02:59',1,NULL),(2,'2020-01-14 15:59:07.000000','2020-01-14 16:03:01.000000','01839597858',_binary '','House-2, Road-14, Dhanmondi, Plaza AR, 5th Floor, Dhanmondi, Dhaka','Dhaka North','Dhaka',NULL,'dh-ran-2','ROBI',_binary '',NULL,'Dhaka','2014-07-05 10:02:51',_binary '',_binary '','2020-01-31 10:02:59',1,NULL);
/*!40000 ALTER TABLE `dh` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dhtransaction`
--

DROP TABLE IF EXISTS `dhtransaction`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `dhtransaction` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `b2b_last_day_amount_received` timestamp NULL DEFAULT NULL,
  `b2b_last_day_amount_sent` timestamp NULL DEFAULT NULL,
  `b2b_mid_night_balance` decimal(19,2) DEFAULT NULL,
  `b2b_morning_balance` decimal(19,2) DEFAULT NULL,
  `b2b_sixty_days_amount_received_from_dso_last` decimal(19,2) DEFAULT NULL,
  `b2b_sixty_days_amount_sent_to_dso_last` decimal(19,2) DEFAULT NULL,
  `dh_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK34yyjxqd59bsfeuj7islbn814` (`dh_id`),
  CONSTRAINT `FK34yyjxqd59bsfeuj7islbn814` FOREIGN KEY (`dh_id`) REFERENCES `dh` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dhtransaction`
--

LOCK TABLES `dhtransaction` WRITE;
/*!40000 ALTER TABLE `dhtransaction` DISABLE KEYS */;
INSERT INTO `dhtransaction` VALUES (1,NULL,NULL,NULL,NULL,20.00,20.00,20.00,20.00,1),(2,NULL,NULL,NULL,NULL,10.00,10.00,10.00,10.00,2);
/*!40000 ALTER TABLE `dhtransaction` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dso`
--

DROP TABLE IF EXISTS `dso`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `dso` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `account_number` varchar(255) DEFAULT NULL,
  `account_status` bit(1) DEFAULT NULL,
  `business_area` varchar(255) DEFAULT NULL,
  `cps_account_status` bit(1) DEFAULT NULL,
  `dh_master_acct_number` varchar(255) DEFAULT NULL,
  `discontinue_status` bit(1) DEFAULT NULL,
  `district_name` varchar(255) DEFAULT NULL,
  `dso_name` varchar(255) DEFAULT NULL,
  `office_address` varchar(255) DEFAULT NULL,
  `operator_name` varchar(255) DEFAULT NULL,
  `operator_status` bit(1) DEFAULT NULL,
  `organization_tin` varchar(255) DEFAULT NULL,
  `ownership_type` varchar(255) DEFAULT NULL,
  `region_name` varchar(255) DEFAULT NULL,
  `registration_date` timestamp NULL DEFAULT NULL,
  `status` bit(1) DEFAULT NULL,
  `thana_name` varchar(255) DEFAULT NULL,
  `till_status` bit(1) DEFAULT NULL,
  `trade_license_no` varchar(255) DEFAULT NULL,
  `type_of_business` varchar(255) DEFAULT NULL,
  `vat_registration_no` varchar(255) DEFAULT NULL,
  `created_by_id` int(11) DEFAULT NULL,
  `dh_id` int(11) DEFAULT NULL,
  `updated_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKny55x9thuf5uj0m9cna5vmg2u` (`created_by_id`),
  KEY `FKafio7jnxyektcft8vdvg9vr9g` (`dh_id`),
  KEY `FKr8tiqcpm6jaxfx0hk12258rgb` (`updated_by_id`),
  CONSTRAINT `FKafio7jnxyektcft8vdvg9vr9g` FOREIGN KEY (`dh_id`) REFERENCES `dh` (`id`),
  CONSTRAINT `FKny55x9thuf5uj0m9cna5vmg2u` FOREIGN KEY (`created_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKr8tiqcpm6jaxfx0hk12258rgb` FOREIGN KEY (`updated_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dso`
--

LOCK TABLES `dso` WRITE;
/*!40000 ALTER TABLE `dso` DISABLE KEYS */;
INSERT INTO `dso` VALUES (1,'2020-01-14 15:54:04.000000','2020-01-15 15:55:59.000000','01809688102',_binary '','Dhaka-Mirpur',_binary '','01839597856',_binary '\0','Dhaka','dso-1','ds-off-ad-1','shetu',_binary '','154555','personal','Dhaka','2020-01-14 09:55:27',_binary '','Mirpur',_binary '','5145151','personal','43434',1,1,NULL),(2,'2020-01-14 15:54:04.000000','2020-01-15 15:55:59.000000','01809688103',_binary '','Dhaka-Gulshan',_binary '','01839597856',_binary '','Dhaka','dso-2','ds-off-ad-2','shetu',_binary '','1545556','associative','Dhaka','2020-01-14 09:55:27',_binary '','Gulshan',_binary '','5145151','associate','5455',1,1,NULL);
/*!40000 ALTER TABLE `dso` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dsotransaction`
--

DROP TABLE IF EXISTS `dsotransaction`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `dsotransaction` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `b2b_last_day_amount_received` timestamp NULL DEFAULT NULL,
  `b2b_last_day_amount_sent` timestamp NULL DEFAULT NULL,
  `b2b_mid_night_balance` decimal(19,2) DEFAULT NULL,
  `b2b_morning_balance` decimal(19,2) DEFAULT NULL,
  `sixty_days_mid_night_balance_last` decimal(19,2) DEFAULT NULL,
  `sixty_days_morning_balance_last` decimal(19,2) DEFAULT NULL,
  `dso_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK1ch1svh3s1phs85ntscxh4r89` (`dso_id`),
  CONSTRAINT `FK1ch1svh3s1phs85ntscxh4r89` FOREIGN KEY (`dso_id`) REFERENCES `dso` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dsotransaction`
--

LOCK TABLES `dsotransaction` WRITE;
/*!40000 ALTER TABLE `dsotransaction` DISABLE KEYS */;
/*!40000 ALTER TABLE `dsotransaction` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hibernate_sequence`
--

DROP TABLE IF EXISTS `hibernate_sequence`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hibernate_sequence` (
  `next_val` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hibernate_sequence`
--

LOCK TABLES `hibernate_sequence` WRITE;
/*!40000 ALTER TABLE `hibernate_sequence` DISABLE KEYS */;
INSERT INTO `hibernate_sequence` VALUES (1),(1),(1),(1),(1),(1),(1),(1),(1);
/*!40000 ALTER TABLE `hibernate_sequence` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kpi`
--

DROP TABLE IF EXISTS `kpi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kpi` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `is_published` bit(1) DEFAULT NULL,
  `is_valid` bit(1) DEFAULT NULL,
  `month` varchar(255) DEFAULT NULL,
  `target` int(11) DEFAULT NULL,
  `targetedd` int(11) DEFAULT NULL,
  `target_random` int(11) DEFAULT NULL,
  `year` int(11) DEFAULT NULL,
  `assessee_id` int(11) DEFAULT NULL,
  `created_by_id` int(11) DEFAULT NULL,
  `region_id` int(11) DEFAULT NULL,
  `updated_by_id` int(11) DEFAULT NULL,
  `user_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKfq4skgh5lsqululmg96bxq0fm` (`assessee_id`),
  KEY `FK212jd0opvtddw2xs7ofnd0a7p` (`created_by_id`),
  KEY `FKloc2y67t14u4lwu31mg69c469` (`region_id`),
  KEY `FK43k0gd49e6wbrowkhfmrms5kr` (`updated_by_id`),
  KEY `FKltsgx85pwqb2aoa1ygpvc3lrm` (`user_id`),
  CONSTRAINT `FK212jd0opvtddw2xs7ofnd0a7p` FOREIGN KEY (`created_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FK43k0gd49e6wbrowkhfmrms5kr` FOREIGN KEY (`updated_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKfq4skgh5lsqululmg96bxq0fm` FOREIGN KEY (`assessee_id`) REFERENCES `assessee` (`id`),
  CONSTRAINT `FKloc2y67t14u4lwu31mg69c469` FOREIGN KEY (`region_id`) REFERENCES `region` (`id`),
  CONSTRAINT `FKltsgx85pwqb2aoa1ygpvc3lrm` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kpi`
--

LOCK TABLES `kpi` WRITE;
/*!40000 ALTER TABLE `kpi` DISABLE KEYS */;
INSERT INTO `kpi` VALUES (1,'2020-02-10 19:54:19.127000','2020-02-10 19:58:05.629000',_binary '',_binary '\0','FEBRUARY',200,100,100,2020,1,NULL,1,NULL,24),(2,'2020-02-10 19:54:33.036000','2020-02-10 19:58:05.641000',_binary '',_binary '\0','MARCH',110,10,100,2020,1,NULL,1,NULL,24),(3,'2020-02-10 19:54:43.237000','2020-02-10 19:58:05.646000',_binary '',_binary '\0','APRIL',120,20,100,2020,1,NULL,1,NULL,24),(4,'2020-02-10 19:54:54.040000','2020-02-10 19:58:05.656000',_binary '',_binary '\0','MAY',150,50,100,2020,1,NULL,1,NULL,24),(5,'2020-02-10 19:55:04.599000','2020-02-10 19:58:05.662000',_binary '',_binary '\0','JUNE',160,60,100,2020,1,NULL,1,NULL,24),(6,'2020-02-10 19:55:16.050000','2020-02-10 19:58:05.668000',_binary '',_binary '\0','JULY',170,70,100,2020,1,NULL,1,NULL,24),(7,'2020-02-10 19:55:30.032000','2020-02-10 19:58:05.673000',_binary '',_binary '\0','AUGUST',154,4,150,2020,1,NULL,1,NULL,24),(8,'2020-02-10 19:55:42.445000','2020-02-10 19:58:05.681000',_binary '',_binary '\0','SEPTEMBER',135,35,100,2020,1,NULL,1,NULL,24),(9,'2020-02-10 19:55:55.974000','2020-02-10 19:58:05.686000',_binary '',_binary '\0','OCTOBER',126,100,26,2020,1,NULL,1,NULL,24),(10,'2020-02-10 19:56:07.085000','2020-02-10 19:58:05.691000',_binary '',_binary '\0','NOVEMBER',100,50,50,2020,1,NULL,1,NULL,24),(11,'2020-02-10 19:56:18.498000','2020-02-10 19:58:05.696000',_binary '',_binary '\0','DECEMBER',400,100,300,2020,1,NULL,1,NULL,24),(12,'2020-02-10 19:54:33.036000','2020-02-10 19:58:05.705000',_binary '',_binary '\0','JANUARY',110,10,100,2020,1,NULL,1,NULL,24),(13,'2020-02-11 10:44:39.258000','2020-02-11 11:50:33.078000',_binary '',_binary '\0','FEBRUARY',20,10,10,2020,3,NULL,1,NULL,1),(14,'2020-02-11 10:44:48.062000','2020-02-11 11:50:33.089000',_binary '',_binary '\0','MARCH',22,12,10,2020,3,NULL,1,NULL,1),(15,'2020-02-11 10:44:58.304000','2020-02-11 11:50:33.097000',_binary '',_binary '\0','APRIL',18,9,9,2020,3,NULL,1,NULL,1),(16,'2020-02-11 10:45:10.357000','2020-02-11 11:50:33.108000',_binary '',_binary '\0','MAY',25,17,8,2020,3,NULL,1,NULL,1),(17,'2020-02-11 10:45:24.819000','2020-02-11 11:50:33.117000',_binary '',_binary '\0','JUNE',12,2,10,2020,3,NULL,1,NULL,1),(18,'2020-02-11 10:45:43.619000','2020-02-11 11:50:33.132000',_binary '',_binary '\0','JULY',24,5,19,2020,3,NULL,1,NULL,1),(19,'2020-02-11 10:45:53.505000','2020-02-11 11:50:33.152000',_binary '',_binary '\0','AUGUST',18,10,8,2020,3,NULL,1,NULL,1),(20,'2020-02-11 10:46:02.339000','2020-02-11 11:50:33.159000',_binary '',_binary '\0','SEPTEMBER',16,10,6,2020,3,NULL,1,NULL,1),(21,'2020-02-11 10:46:15.722000','2020-02-11 11:50:33.177000',_binary '',_binary '\0','OCTOBER',16,10,6,2020,3,NULL,1,NULL,1),(22,'2020-02-11 10:46:25.141000','2020-02-11 11:50:33.190000',_binary '',_binary '\0','NOVEMBER',18,8,10,2020,3,NULL,1,NULL,1),(23,'2020-02-11 10:46:33.714000','2020-02-11 11:50:33.208000',_binary '',_binary '\0','DECEMBER',15,10,5,2020,3,NULL,1,NULL,1),(24,'2020-02-11 11:11:18.926000','2020-02-11 11:50:33.213000',_binary '',_binary '\0','FEBRUARY',50,0,50,2020,5,NULL,1,NULL,1),(25,'2020-02-11 11:11:41.460000','2020-02-11 11:50:33.222000',_binary '',_binary '\0','MARCH',50,0,50,2020,5,NULL,1,NULL,1),(26,'2020-02-11 11:11:51.806000','2020-02-11 11:50:33.231000',_binary '',_binary '\0','APRIL',50,50,0,2020,5,NULL,1,NULL,1),(27,'2020-02-11 11:12:01.891000','2020-02-11 11:50:33.236000',_binary '',_binary '\0','MAY',50,50,0,2020,5,NULL,1,NULL,1),(28,'2020-02-11 11:12:14.347000','2020-02-11 11:50:33.241000',_binary '',_binary '\0','JUNE',50,0,50,2020,5,NULL,1,NULL,1),(29,'2020-02-11 11:12:32.976000','2020-02-11 11:50:33.249000',_binary '',_binary '\0','JULY',50,0,50,2020,5,NULL,1,NULL,1),(30,'2020-02-11 11:12:43.277000','2020-02-11 11:50:33.257000',_binary '',_binary '\0','AUGUST',50,0,50,2020,5,NULL,1,NULL,1),(31,'2020-02-11 11:12:52.619000','2020-02-11 11:50:33.264000',_binary '',_binary '\0','SEPTEMBER',50,0,50,2020,5,NULL,1,NULL,1),(32,'2020-02-11 11:13:05.205000','2020-02-11 11:50:33.269000',_binary '',_binary '\0','OCTOBER',50,50,0,2020,5,NULL,1,NULL,1),(33,'2020-02-11 11:13:20.849000','2020-02-11 11:50:33.274000',_binary '',_binary '\0','NOVEMBER',50,50,0,2020,5,NULL,1,NULL,1),(34,'2020-02-11 11:13:38.141000','2020-02-11 11:50:33.279000',_binary '',_binary '\0','DECEMBER',50,50,0,2020,5,NULL,1,NULL,1),(35,'2020-02-11 11:40:15.869000','2020-02-11 11:50:33.285000',_binary '',_binary '\0','FEBRUARY',50,0,50,2020,1,NULL,1,NULL,1),(36,'2020-02-11 11:40:25.843000','2020-02-11 11:50:33.290000',_binary '',_binary '\0','MARCH',28,14,14,2020,1,NULL,1,NULL,1),(37,'2020-02-11 11:40:33.171000','2020-02-11 11:50:33.295000',_binary '',_binary '\0','APRIL',15,7,8,2020,1,NULL,1,NULL,1),(38,'2020-02-11 11:40:43.259000','2020-02-11 11:50:33.300000',_binary '',_binary '\0','MAY',55,5,50,2020,1,NULL,1,NULL,1),(39,'2020-02-11 11:40:50.290000','2020-02-11 11:50:33.305000',_binary '',_binary '\0','JUNE',44,22,22,2020,1,NULL,1,NULL,1),(40,'2020-02-11 11:41:07.343000','2020-02-11 11:50:33.309000',_binary '',_binary '\0','JULY',77,33,44,2020,1,NULL,1,NULL,1),(41,'2020-02-11 11:41:14.859000','2020-02-11 11:50:33.332000',_binary '',_binary '\0','AUGUST',66,33,33,2020,1,NULL,1,NULL,1),(42,'2020-02-11 11:41:24.399000','2020-02-11 11:50:33.341000',_binary '',_binary '\0','SEPTEMBER',89,19,70,2020,1,NULL,1,NULL,1),(43,'2020-02-11 11:41:37.036000','2020-02-11 11:50:33.346000',_binary '',_binary '\0','OCTOBER',254,54,200,2020,1,NULL,1,NULL,1),(44,'2020-02-11 11:41:45.473000','2020-02-11 11:50:33.368000',_binary '',_binary '\0','NOVEMBER',44,33,11,2020,1,NULL,1,NULL,1),(45,'2020-02-11 11:42:00.104000','2020-02-11 11:50:33.381000',_binary '',_binary '\0','DECEMBER',88,8,80,2020,1,NULL,1,NULL,1),(46,'2020-02-11 12:04:08.092000','2020-02-11 12:04:08.092000',_binary '\0',_binary '\0','FEBRUARY',100,50,50,2020,1,NULL,1,NULL,2);
/*!40000 ALTER TABLE `kpi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `plan`
--

DROP TABLE IF EXISTS `plan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `plan` (
  `id` int(11) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `assessment_type` varchar(255) DEFAULT NULL,
  `date` date NOT NULL,
  `is_published` bit(1) NOT NULL,
  `is_valid` bit(1) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `agent_id` int(11) DEFAULT NULL,
  `assessee_id` int(11) DEFAULT NULL,
  `cao_id` int(11) DEFAULT NULL,
  `dao_id` int(11) DEFAULT NULL,
  `dh_id` int(11) DEFAULT NULL,
  `dso_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK1cphu5a6gapywg9q9tauoleeh` (`agent_id`),
  KEY `FKkv64p586ireibfuop7kehb1vs` (`assessee_id`),
  KEY `FKo3puey8rdy1oon3rjsg5wuct7` (`cao_id`),
  KEY `FKnqpevsxqpvmk603lauteu5u4u` (`dao_id`),
  KEY `FKmaqogutv0xfj7ccinq84uvx1f` (`dh_id`),
  KEY `FKd3cfwq76b282vi1sdnltx9fou` (`dso_id`),
  CONSTRAINT `FK1cphu5a6gapywg9q9tauoleeh` FOREIGN KEY (`agent_id`) REFERENCES `agent` (`id`),
  CONSTRAINT `FKd3cfwq76b282vi1sdnltx9fou` FOREIGN KEY (`dso_id`) REFERENCES `dso` (`id`),
  CONSTRAINT `FKkv64p586ireibfuop7kehb1vs` FOREIGN KEY (`assessee_id`) REFERENCES `assessee` (`id`),
  CONSTRAINT `FKmaqogutv0xfj7ccinq84uvx1f` FOREIGN KEY (`dh_id`) REFERENCES `dh` (`id`),
  CONSTRAINT `FKnqpevsxqpvmk603lauteu5u4u` FOREIGN KEY (`dao_id`) REFERENCES `dao` (`id`),
  CONSTRAINT `FKo3puey8rdy1oon3rjsg5wuct7` FOREIGN KEY (`cao_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `plan`
--

LOCK TABLES `plan` WRITE;
/*!40000 ALTER TABLE `plan` DISABLE KEYS */;
/*!40000 ALTER TABLE `plan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `published_question_bank`
--

DROP TABLE IF EXISTS `published_question_bank`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `published_question_bank` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `deactive_at` timestamp NULL DEFAULT NULL,
  `effective_date` timestamp NULL DEFAULT NULL,
  `memo_info` varchar(255) DEFAULT NULL,
  `published_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `status` bit(1) DEFAULT NULL,
  `assessee_id` int(11) DEFAULT NULL,
  `published_by_id` int(11) DEFAULT NULL,
  `question_bank_id` int(11) DEFAULT NULL,
  `updated_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK69up4simlc2aqfbg1brxomf4k` (`assessee_id`),
  KEY `FKtf6p1lj4avgqkk788jtkih5j4` (`published_by_id`),
  KEY `FKa9sn9f5pjyhdptc7jabd0rn7r` (`question_bank_id`),
  KEY `FKfhlexg3e9x7jycbpuwaied3r4` (`updated_by_id`),
  CONSTRAINT `FK69up4simlc2aqfbg1brxomf4k` FOREIGN KEY (`assessee_id`) REFERENCES `assessee` (`id`),
  CONSTRAINT `FKa9sn9f5pjyhdptc7jabd0rn7r` FOREIGN KEY (`question_bank_id`) REFERENCES `question_bank` (`id`),
  CONSTRAINT `FKfhlexg3e9x7jycbpuwaied3r4` FOREIGN KEY (`updated_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKtf6p1lj4avgqkk788jtkih5j4` FOREIGN KEY (`published_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `published_question_bank`
--

LOCK TABLES `published_question_bank` WRITE;
/*!40000 ALTER TABLE `published_question_bank` DISABLE KEYS */;
INSERT INTO `published_question_bank` VALUES (1,'2020-02-10 20:08:49.804000','2020-02-10 20:08:49.804000','2020-03-31 00:00:00','2020-02-10 00:00:00','memo-10/02','2020-02-10 00:00:00',_binary '',1,1,1,NULL),(2,'2020-02-11 10:39:17.664000','2020-02-11 10:39:17.664000','2020-02-29 00:00:00','2020-02-16 00:00:00','sample053','2020-02-11 00:00:00',_binary '',1,1,2,NULL);
/*!40000 ALTER TABLE `published_question_bank` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `question_bank`
--

DROP TABLE IF EXISTS `question_bank`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `question_bank` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `question_set` json DEFAULT NULL,
  `question_title` varchar(255) DEFAULT NULL,
  `question_type` varchar(255) DEFAULT NULL,
  `question_version` varchar(255) DEFAULT NULL,
  `assessee_id` int(11) DEFAULT NULL,
  `create_by_id` int(11) DEFAULT NULL,
  `update_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKnfo5fr1bdbfihgaxlo5041yfv` (`assessee_id`),
  KEY `FKpsui6msyx3jptn3j2p5ayk1mk` (`create_by_id`),
  KEY `FKaeh24s3b8oe1f94sey7cps0iu` (`update_by_id`),
  CONSTRAINT `FKaeh24s3b8oe1f94sey7cps0iu` FOREIGN KEY (`update_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKnfo5fr1bdbfihgaxlo5041yfv` FOREIGN KEY (`assessee_id`) REFERENCES `assessee` (`id`),
  CONSTRAINT `FKpsui6msyx3jptn3j2p5ayk1mk` FOREIGN KEY (`create_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `question_bank`
--

LOCK TABLES `question_bank` WRITE;
/*!40000 ALTER TABLE `question_bank` DISABLE KEYS */;
INSERT INTO `question_bank` VALUES (1,'2020-02-10 20:04:00.415000','2020-02-11 10:37:46.738000','{\"tabs\": [{\"id\": \"section-tab-\", \"name\": \"Section \", \"type\": \"section\", \"tabNo\": 1, \"target\": \"section-\", \"isActive\": true}], \"questionnaire\": [{\"id\": \"s-b2385003-3f2c-4248-8db5-7542a914ede3\", \"type\": \"section\", \"questions\": [{\"id\": \"q-35ffdcb0-4f36-41ed-b21f-d6ae8f6f6f2f\", \"type\": \"question\", \"sectionNo\": 1, \"isRequired\": false, \"questionNo\": 1, \"answerTypes\": [{\"type\": \"textbox\", \"children\": [{\"value\": \"\", \"answer\": \"\", \"valueBangla\": \"\", \"weightValue\": \"\"}]}], \"hasEvidence\": false, \"evidenceFileName\": \"\", \"previousQuestionNo\": 1, \"questionNameBangla\": \"\", \"questionNameEnglish\": \"What is your name?\", \"mappedToSameOrAnotherSection\": false}, {\"id\": \"q-3ce5ffd1-9da9-45d9-99d3-c55fcab5a51e\", \"type\": \"question\", \"sectionNo\": 1, \"isRequired\": false, \"questionNo\": 2, \"answerTypes\": [{\"name\": \"\", \"type\": \"radio\", \"answer\": \"\", \"children\": [{\"value\": \"Yes\", \"mappings\": [{\"type\": \"sectionQuestion\", \"condition\": \"\", \"sectionNo\": 1, \"conditions\": [], \"questionNo\": 1, \"sectionQuestionId\": \"q-c9b1e606-e290-4839-bd98-a4ff5eeadba1\", \"sectionQuestionNo\": 3, \"hasConditionalMapping\": false, \"previousSectionQuestionNo\": 3}], \"hasMapping\": true, \"valueBangla\": \"\", \"weightValue\": \"0\"}, {\"value\": \"No\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": \"5\"}]}], \"hasEvidence\": false, \"evidenceFileName\": \"\", \"previousQuestionNo\": 2, \"questionNameBangla\": \"\", \"questionNameEnglish\": \"Do you have any unauthorized transaction in last 3 months?\", \"mappedToSameOrAnotherSection\": false}, {\"id\": \"q-c9b1e606-e290-4839-bd98-a4ff5eeadba1\", \"type\": \"question\", \"sectionNo\": 1, \"isRequired\": false, \"questionNo\": 3, \"answerTypes\": [{\"name\": \"\", \"type\": \"checkbox\", \"children\": [{\"value\": \"Often\", \"answer\": \"\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": \"5\"}, {\"value\": \"Sometimes\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": \"3\"}, {\"value\": \"Never\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": \"0\"}], \"hasCombinedMapping\": false, \"combinedMappingItems\": [], \"combinedMappingChildren\": {}, \"combinedMappingItemStatus\": [{\"selected\": false}, {\"selected\": false}, {\"selected\": false}]}], \"hasEvidence\": false, \"evidenceFileName\": \"\", \"mappedQuestionId\": \"q-3ce5ffd1-9da9-45d9-99d3-c55fcab5a51e\", \"mappedQuestionNo\": 2, \"previousQuestionNo\": 3, \"questionNameBangla\": \"\", \"questionNameEnglish\": \"Did you make transaction after 1.00 am in last 3 months?\", \"mappedToSameOrAnotherSection\": true}], \"sectionNo\": 1, \"previousSectionNo\": 1, \"sectionNameBangla\": \"\", \"sectionNameEnglish\": \"Priliminary Section\"}], \"questionnaireTitles\": [{\"titleBangla\": \"\", \"titleEnglish\": \"\"}]}','Agent Specific  FCA data','random','2020-AR1-V-0.0.1',1,1,NULL),(2,'2020-02-11 10:28:07.016000','2020-02-11 10:39:17.618000','{\"tabs\": [{\"id\": \"section-tab-\", \"name\": \"Section \", \"type\": \"section\", \"tabNo\": 1, \"target\": \"section-\", \"isActive\": true}], \"questionnaire\": [{\"id\": \"s-c4e85e80-5755-4789-8e60-f4a67760d548\", \"type\": \"section\", \"questions\": [{\"id\": \"q-85cce9b7-dc09-4e03-8846-2de53732944d\", \"type\": \"question\", \"sectionNo\": 1, \"isRequired\": false, \"questionNo\": 1, \"answerTypes\": [{\"name\": \"\", \"type\": \"radio\", \"answer\": \"\", \"children\": [{\"value\": \"Yes\", \"mappings\": [{\"type\": \"sectionQuestion\", \"condition\": \"\", \"sectionNo\": 1, \"conditions\": [], \"questionNo\": 1, \"sectionQuestionId\": \"q-e31ab163-7bd9-424f-822c-9cd7c88dc25a\", \"sectionQuestionNo\": 2, \"hasConditionalMapping\": false, \"previousSectionQuestionNo\": 2}], \"hasMapping\": true, \"valueBangla\": \"\", \"weightValue\": 0}, {\"value\": \"No\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": 0}]}], \"hasEvidence\": false, \"evidenceFileName\": \"\", \"previousQuestionNo\": 1, \"questionNameBangla\": \"\", \"questionNameEnglish\": \"Was  the  Transaction  book  regularly updated and properly maintained?\", \"mappedToSameOrAnotherSection\": false}, {\"id\": \"q-e31ab163-7bd9-424f-822c-9cd7c88dc25a\", \"type\": \"question\", \"sectionNo\": 1, \"isRequired\": false, \"questionNo\": 2, \"answerTypes\": [{\"name\": \"\", \"type\": \"checkbox\", \"children\": [{\"value\": \"Yes\", \"answer\": \"\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": 0}, {\"value\": \"No\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": 0}, {\"value\": \"Not defined\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": 0}], \"hasCombinedMapping\": true, \"combinedMappingItems\": [[1, 2]], \"combinedMappingChildren\": {\"0\": [{\"type\": \"sectionQuestion\", \"condition\": \"\", \"sectionNo\": 1, \"conditions\": [], \"questionNo\": 1, \"sectionQuestionId\": \"q-3253fd0b-7c2e-4d70-92ca-a0c13c43ecc6\", \"sectionQuestionNo\": 3, \"hasConditionalMapping\": false, \"previousSectionQuestionNo\": 3}]}, \"combinedMappingItemStatus\": [{\"selected\": false}, {\"selected\": false}, {\"selected\": false}]}], \"hasEvidence\": false, \"evidenceFileName\": \"\", \"mappedQuestionId\": \"q-85cce9b7-dc09-4e03-8846-2de53732944d\", \"mappedQuestionNo\": 1, \"previousQuestionNo\": 2, \"questionNameBangla\": \"\", \"questionNameEnglish\": \"Does the agent receive Blank STR/SAR forms from DSO?\", \"mappedToSameOrAnotherSection\": true}, {\"id\": \"q-3253fd0b-7c2e-4d70-92ca-a0c13c43ecc6\", \"type\": \"question\", \"sectionNo\": 1, \"isRequired\": false, \"questionNo\": 3, \"answerTypes\": [{\"type\": \"textbox\", \"children\": [{\"value\": \" Opening form No.\", \"answer\": \"\", \"valueBangla\": \"\", \"weightValue\": \"\"}]}], \"hasEvidence\": false, \"evidenceFileName\": \"\", \"mappedQuestionId\": \"q-e31ab163-7bd9-424f-822c-9cd7c88dc25a\", \"mappedQuestionNo\": 2, \"previousQuestionNo\": 3, \"questionNameBangla\": \"\", \"questionNameEnglish\": \"Does the agent receive account opening forms from DSO regularly?\", \"mappedToSameOrAnotherSection\": true}, {\"id\": \"q-c9f472be-c9c6-4d51-9f81-c31fdd7016f9\", \"type\": \"question\", \"sectionNo\": 1, \"isRequired\": false, \"questionNo\": 4, \"answerTypes\": [{\"name\": \"\", \"type\": \"range\", \"children\": [{\"answer\": {\"toValue\": \"\", \"fromValue\": \"\"}, \"toValue\": \"\", \"mappings\": [], \"fromValue\": \"\", \"rangeType\": \"number\", \"hasMapping\": false, \"weightValue\": 0}]}], \"hasEvidence\": false, \"evidenceFileName\": \"\", \"previousQuestionNo\": 4, \"questionNameBangla\": \"\", \"questionNameEnglish\": \"Does the Agent prompt to carry out transaction using Agent’s personal Customer Accounts?\", \"mappedToSameOrAnotherSection\": false}, {\"id\": \"q-313b2347-aa17-4b3d-8b35-7f0aca4a58f8\", \"type\": \"question\", \"sectionNo\": 1, \"isRequired\": false, \"questionNo\": 5, \"answerTypes\": [{\"name\": \"Managed by\", \"type\": \"dropdown\", \"answer\": \"\", \"children\": [{\"value\": \"Owner\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": 0}, {\"value\": \"Employee\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": 0}, {\"value\": \"Relative/shared\", \"mappings\": [], \"hasMapping\": false, \"valueBangla\": \"\", \"weightValue\": 0}]}], \"hasEvidence\": false, \"evidenceFileName\": \"\", \"previousQuestionNo\": 5, \"questionNameBangla\": \"\", \"questionNameEnglish\": \"Who runs the bKash wallet at Agent Point?\", \"mappedToSameOrAnotherSection\": false}], \"sectionNo\": 1, \"previousSectionNo\": 1, \"sectionNameBangla\": \"\", \"sectionNameEnglish\": \"\"}], \"questionnaireTitles\": [{\"titleBangla\": \"\", \"titleEnglish\": \"Sample Assessment\"}]}','FCA Assessment Sample','random','2020-AR1-V-0.0.1',1,1,NULL);
/*!40000 ALTER TABLE `question_bank` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `region`
--

DROP TABLE IF EXISTS `region`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `region` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `no_of_cao` int(11) DEFAULT NULL,
  `region_name` varchar(255) DEFAULT NULL,
  `create_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKmuy7p6b9obxb0b1j4fcwg7stc` (`create_by_id`),
  CONSTRAINT `FKmuy7p6b9obxb0b1j4fcwg7stc` FOREIGN KEY (`create_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `region`
--

LOCK TABLES `region` WRITE;
/*!40000 ALTER TABLE `region` DISABLE KEYS */;
INSERT INTO `region` VALUES (1,'2020-01-18 15:45:16.000000','2020-02-11 10:43:48.655000',3,'Dhaka',NULL),(2,'2020-01-18 15:56:26.000000','2020-02-10 19:46:43.985000',0,'Commilla',NULL),(3,'2020-01-18 15:46:23.000000','2020-02-10 19:46:43.998000',0,'Sylhet',NULL),(4,'2020-01-18 15:46:23.000000','2020-02-10 19:46:44.014000',0,'Rajshahi',NULL),(5,'2020-01-18 15:46:23.000000','2020-02-10 19:46:44.025000',0,'Chittagong',NULL),(6,'2020-01-18 15:46:23.000000','2020-02-10 19:46:44.033000',0,'Khulna',NULL),(7,'2020-01-18 15:46:23.000000','2020-02-10 19:46:44.040000',0,'Rangpur',NULL);
/*!40000 ALTER TABLE `region` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `region_users`
--

DROP TABLE IF EXISTS `region_users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `region_users` (
  `region_id` int(11) NOT NULL,
  `users_id` int(11) NOT NULL,
  PRIMARY KEY (`region_id`,`users_id`),
  UNIQUE KEY `UK_dqttbvplfsec4j6pmljb403eo` (`users_id`),
  CONSTRAINT `FK9gdh258pq428hibnpxh0rtr2j` FOREIGN KEY (`users_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKpwgcigrk6e7ku63ylxneutf1j` FOREIGN KEY (`region_id`) REFERENCES `region` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `region_users`
--

LOCK TABLES `region_users` WRITE;
/*!40000 ALTER TABLE `region_users` DISABLE KEYS */;
/*!40000 ALTER TABLE `region_users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `role`
--

DROP TABLE IF EXISTS `role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `role` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `role_name` varchar(255) DEFAULT NULL,
  `status` smallint(6) NOT NULL,
  `create_by_id` int(11) DEFAULT NULL,
  `update_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKi6i01055qc2qqjln0m59atpiu` (`create_by_id`),
  KEY `FK5lh9kwon6a5couymg14fid62g` (`update_by_id`),
  CONSTRAINT `FK5lh9kwon6a5couymg14fid62g` FOREIGN KEY (`update_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKi6i01055qc2qqjln0m59atpiu` FOREIGN KEY (`create_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `role`
--

LOCK TABLES `role` WRITE;
/*!40000 ALTER TABLE `role` DISABLE KEYS */;
INSERT INTO `role` VALUES (4,'2020-02-10 19:43:10.118000','2020-02-10 19:43:20.324000','FCA_SUPERVISOR',1,NULL,NULL),(5,'2020-02-10 19:50:57.849000','2020-02-11 10:33:36.368000','FCA_CAO',1,NULL,NULL),(6,'2020-02-11 10:40:47.475000','2020-02-11 10:41:01.803000','test_role',0,NULL,NULL),(7,'2020-02-11 10:41:40.879000','2020-02-11 10:42:34.488000','test_role',0,NULL,NULL);
/*!40000 ALTER TABLE `role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `role_tasks`
--

DROP TABLE IF EXISTS `role_tasks`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `role_tasks` (
  `role_id` int(11) NOT NULL,
  `tasks_id` int(11) NOT NULL,
  PRIMARY KEY (`role_id`,`tasks_id`),
  KEY `FKtfefdrv3w8xijijwmktsd9is4` (`tasks_id`),
  CONSTRAINT `FKh7553fpvtvg4bqa3q4nmhw0ty` FOREIGN KEY (`role_id`) REFERENCES `role` (`id`),
  CONSTRAINT `FKtfefdrv3w8xijijwmktsd9is4` FOREIGN KEY (`tasks_id`) REFERENCES `task` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `role_tasks`
--

LOCK TABLES `role_tasks` WRITE;
/*!40000 ALTER TABLE `role_tasks` DISABLE KEYS */;
INSERT INTO `role_tasks` VALUES (4,2),(5,2),(6,2),(7,2),(4,3),(5,3),(6,3),(7,3),(4,4),(5,4),(6,4),(7,4),(4,5),(5,5),(6,5),(7,5),(4,8),(6,8),(4,10),(7,10),(4,12),(5,12),(6,12),(4,14),(6,14),(7,14),(4,15),(5,15),(4,17),(4,18),(6,18),(4,19),(6,19),(7,19);
/*!40000 ALTER TABLE `role_tasks` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `task`
--

DROP TABLE IF EXISTS `task`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `task` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `is_sub_task` bit(1) DEFAULT NULL,
  `task_name` varchar(255) DEFAULT NULL,
  `url` varchar(255) DEFAULT NULL,
  `created_by_id` int(11) DEFAULT NULL,
  `super_task_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKsaw2pfw389opao1w32cljexhk` (`created_by_id`),
  KEY `FKof5048uqkln81uyg5xmfiyqjv` (`super_task_id`),
  CONSTRAINT `FKof5048uqkln81uyg5xmfiyqjv` FOREIGN KEY (`super_task_id`) REFERENCES `task` (`id`),
  CONSTRAINT `FKsaw2pfw389opao1w32cljexhk` FOREIGN KEY (`created_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `task`
--

LOCK TABLES `task` WRITE;
/*!40000 ALTER TABLE `task` DISABLE KEYS */;
INSERT INTO `task` VALUES (1,'2020-01-05 18:03:42.000000','2020-01-13 16:31:34.000000',_binary '\0','User Management',NULL,NULL,NULL),(2,'2020-01-08 15:31:43.000000','2020-01-13 16:31:34.000000',_binary '','Add User','/user/add',NULL,1),(3,'2020-01-08 15:31:43.000000','2020-01-13 16:31:34.000000',_binary '','Active User List','/user/active',NULL,1),(4,'2020-01-18 16:49:13.000000',NULL,_binary '','Inactive User List','/user/inactive',NULL,1),(5,'2020-01-30 13:18:49.000000','2020-01-30 13:19:49.000000',_binary '','Permanently Inactive User List','/user/pinactive',NULL,1),(6,'2020-01-18 16:51:17.000000',NULL,_binary '\0','KPI Management',NULL,NULL,NULL),(8,'2020-01-18 16:51:59.000000',NULL,_binary '','Add KPI','/kpi',NULL,6),(9,'2020-01-08 15:31:42.000000','2020-01-13 16:31:34.000000',_binary '\0','Questionnaire Management',NULL,NULL,NULL),(10,'2020-01-08 20:01:50.000000','2020-01-13 16:31:34.000000',_binary '','List Questionnaire','/questionnaire',NULL,9),(12,'2020-01-18 17:18:39.000000',NULL,_binary '','Self Planning','/planning',NULL,6),(13,'2020-01-28 17:37:48.000000','2020-01-28 17:38:10.000000',_binary '\0','FCA Deployment',NULL,NULL,NULL),(14,'2020-01-28 17:38:36.000000','2020-01-28 17:39:04.000000',_binary '','FCA Region','/region/list',NULL,13),(15,'2020-01-18 16:54:35.000000',NULL,_binary '','New User List','/user/new',NULL,1),(16,'2020-01-08 15:31:42.000000','2020-01-13 16:31:34.000000',_binary '\0','Role Management',NULL,NULL,NULL),(17,'2020-01-18 16:39:59.000000',NULL,_binary '','Add Role','/role/add',NULL,16),(18,'2020-01-18 16:41:28.000000',NULL,_binary '','Active Role List','/role/active',NULL,16),(19,'2020-01-18 16:48:05.000000',NULL,_binary '','Inactive Role List','/role/inactive',NULL,16);
/*!40000 ALTER TABLE `task` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `active` bit(1) DEFAULT NULL,
  `designation` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `emp_id` varchar(255) DEFAULT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `ip_number` varchar(255) DEFAULT NULL,
  `iscao` bit(1) DEFAULT NULL,
  `login_id` varchar(255) DEFAULT NULL,
  `menu_item` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `phone_number` varchar(255) DEFAULT NULL,
  `role_param` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `user_name` varchar(255) DEFAULT NULL,
  `user_type` varchar(255) DEFAULT NULL,
  `create_by_id` int(11) DEFAULT NULL,
  `update_by_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK7a7mebmjq18nfvn60xbkrayyq` (`create_by_id`),
  KEY `FKb0wgdq282i6b2kwweqvqrmnxd` (`update_by_id`),
  CONSTRAINT `FK7a7mebmjq18nfvn60xbkrayyq` FOREIGN KEY (`create_by_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKb0wgdq282i6b2kwweqvqrmnxd` FOREIGN KEY (`update_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'2020-02-10 00:00:00.000000','2020-02-10 18:49:33.874000',_binary '','FCA SUPERVISOR','baker@yahoo.com','B00917','/user/pic.jpg','192.168.200.26',_binary '','baker_admin',NULL,'{bcrypt}$2a$10$maPxgqF4u8wOpzp/ksWZe.8MMoRmbHrbNCEQ54i2toe24hcjjRu4K','01724967336',NULL,'ACTIVE','baker123','CAO',NULL,NULL),(2,'2020-02-10 00:00:00.000000','2020-02-11 10:29:48.872000',_binary '','CAO USER','hisham@yahoo.com','B00917','/user/pic.jpg','192.168.200.26',_binary '','hisham_cao',NULL,'{bcrypt}$2a$10$maPxgqF4u8wOpzp/ksWZe.8MMoRmbHrbNCEQ54i2toe24hcjjRu4K','01724967336',NULL,'ACTIVE','hisham123','CAO',NULL,2),(24,'2020-02-10 00:00:00.000000','2020-02-11 10:31:07.758000',_binary '','CAO','baker@gmail.com','B00917','/user/pic.jpg','192.168.200.26',_binary '','qa_user_cao',NULL,'{bcrypt}$2a$10$maPxgqF4u8wOpzp/ksWZe.8MMoRmbHrbNCEQ54i2toe24hcjjRu4K','01724967336',NULL,'ACTIVE','mrbaker','CAO',NULL,1),(25,'2020-02-11 10:25:41.509000','2020-02-11 10:32:31.547000',_binary '','Field Manager','zahid@gmail.com','zahid_1010',NULL,NULL,_binary '','zahid_1010',NULL,NULL,'01639985625',NULL,'ACTIVE','Zahid_Hassan','CAO',NULL,25);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_region`
--

DROP TABLE IF EXISTS `user_region`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `user_region` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `deployment_end_date` timestamp NULL DEFAULT NULL,
  `deployment_start_date` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deployed_by_id` int(11) DEFAULT NULL,
  `region_id` int(11) DEFAULT NULL,
  `user_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKnmstlq26m6bquuywhvr777q30` (`deployed_by_id`),
  KEY `FKkfdr7nd3nty4xxdgjfgdtl4b8` (`region_id`),
  KEY `FK98qtsku6o5stmesgt1p0ws7qo` (`user_id`),
  CONSTRAINT `FK98qtsku6o5stmesgt1p0ws7qo` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKkfdr7nd3nty4xxdgjfgdtl4b8` FOREIGN KEY (`region_id`) REFERENCES `region` (`id`),
  CONSTRAINT `FKnmstlq26m6bquuywhvr777q30` FOREIGN KEY (`deployed_by_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_region`
--

LOCK TABLES `user_region` WRITE;
/*!40000 ALTER TABLE `user_region` DISABLE KEYS */;
INSERT INTO `user_region` VALUES (1,'2020-02-10 19:48:13.073000','2020-02-10 19:48:13.073000',NULL,'2020-02-10 13:48:13',1,1,24),(2,'2020-02-10 19:59:52.713000','2020-02-11 10:27:10.515000','2020-02-11 04:27:11','2020-02-10 13:59:53',1,1,2),(3,'2020-02-11 10:27:29.624000','2020-02-11 10:27:29.624000',NULL,'2020-02-11 04:27:30',1,1,2),(4,'2020-02-11 10:42:38.631000','2020-02-11 10:42:38.631000',NULL,'2020-02-11 04:42:39',1,1,1);
/*!40000 ALTER TABLE `user_region` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_roles`
--

DROP TABLE IF EXISTS `user_roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `user_roles` (
  `user_id` int(11) NOT NULL,
  `roles_id` int(11) NOT NULL,
  PRIMARY KEY (`user_id`,`roles_id`),
  KEY `FKj9553ass9uctjrmh0gkqsmv0d` (`roles_id`),
  CONSTRAINT `FK55itppkw3i07do3h7qoclqd4k` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKj9553ass9uctjrmh0gkqsmv0d` FOREIGN KEY (`roles_id`) REFERENCES `role` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_roles`
--

LOCK TABLES `user_roles` WRITE;
/*!40000 ALTER TABLE `user_roles` DISABLE KEYS */;
INSERT INTO `user_roles` VALUES (1,4),(25,4),(2,5),(24,5),(25,5);
/*!40000 ALTER TABLE `user_roles` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2020-02-11 12:01:55
