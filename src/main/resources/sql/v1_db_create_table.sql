CREATE DATABASE `camo_maintenance` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
-- use camo_maintenance;
ALTER USER 'jasa_amer'@'%' IDENTIFIED WITH mysql_native_password BY 'sokop123';
FLUSH PRIVILEGES;

CREATE TABLE `companies` (
  `company_id` int NOT NULL AUTO_INCREMENT,
  `company_name` varchar(255) NOT NULL,
  `company_address` varchar(255) DEFAULT NULL,
  `company_web` varchar(255) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  `active` tinyint(1) NOT NULL DEFAULT '1',
  `company_oib` varchar(100) DEFAULT NULL,
  `company_mail` varchar(100) DEFAULT NULL,
  `company_city` varchar(100) DEFAULT NULL,
  `country_id` int DEFAULT NULL,
  PRIMARY KEY (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `users` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `user_name` varchar(255) NOT NULL,
  `user_password` varchar(255) NOT NULL,
  `user_first_name` varchar(255) DEFAULT NULL,
  `user_last_name` varchar(255) DEFAULT NULL,
  `company_id` int DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  `active` int NOT NULL DEFAULT 1,
  `last_login` datetime(6) DEFAULT NULL,
  `refresh_Token` varchar(255) DEFAULT NULL,
  `licence_active_until` date DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `users_UN` (`user_name`),
  KEY `fk_users_company` (`company_id`),
  CONSTRAINT `fk_users_company` FOREIGN KEY (`company_id`) REFERENCES `companies` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `aircraft` (
  `aircraft_id` int NOT NULL AUTO_INCREMENT,
  `registration` varchar(255) NOT NULL,
  `serial` varchar(255) DEFAULT NULL,
  `make_id` int NOT NULL,
  `model_id` int NOT NULL,
  `aircraft_status` varchar(255) DEFAULT NULL,
  `amm_reference` varchar(255) DEFAULT NULL,
  `manufacture_date` date DEFAULT NULL,
  `mpd_reference` varchar(255) DEFAULT NULL,
  `mtow_kg` double DEFAULT NULL,
  `total_cycles` int DEFAULT NULL,
  `total_hours` double DEFAULT NULL,
  `caution_cycles` int DEFAULT NULL,
  `caution_days` int DEFAULT NULL,
  `caution_hours` double DEFAULT NULL,
  `company_id` int DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  `active` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`aircraft_id`),
  KEY `fk_aircraft_company` (`company_id`),
  CONSTRAINT `fk_aircraft_company` FOREIGN KEY (`company_id`) REFERENCES `companies` (`company_id`),
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `roles` (
  `role_id` int NOT NULL AUTO_INCREMENT,
  `role_code` varchar(255) NOT NULL,
  `role_description` text,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  `active` varchar(100) NOT NULL DEFAULT '1',
  PRIMARY KEY (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `user_roles` (
  `user_role_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `role_id` int NOT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  `active` varchar(100) NOT NULL DEFAULT '1',
  PRIMARY KEY (`user_role_id`),
  KEY `fk_user_roles_user` (`user_id`),
  KEY `fk_user_roles_role` (`role_id`),
  CONSTRAINT `fk_user_roles_role` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`),
  CONSTRAINT `fk_user_roles_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `user_aircrafts` (
  `user_aircraft_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `aircraft_id` int NOT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  `active` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`user_aircraft_id`),
  UNIQUE KEY `uc_user_aircrafts` (`user_id`,`aircraft_id`),
  UNIQUE KEY `UK1c4n5qfd7wbmq38teaot0kmte` (`user_id`,`aircraft_id`),
  KEY `fk_user_aircrafts_aircraft` (`aircraft_id`),
  CONSTRAINT `fk_user_aircrafts_aircraft` FOREIGN KEY (`aircraft_id`) REFERENCES `aircraft` (`aircraft_id`),
  CONSTRAINT `fk_user_aircrafts_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE user_message (
                              code VARCHAR(50) NOT NULL,
                              description VARCHAR(250),
                              message VARCHAR(350),
                              date_from DATE,
                              date_to DATE NULL,
                              type_message VARCHAR(10),
                              `sys_created_by` varchar(255),
                              `sys_created_date` timestamp DEFAULT CURRENT_TIMESTAMP,
                              `sys_modified_by` varchar(255),
                              `sys_modified_date` timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                              PRIMARY KEY (`code`)
);

CREATE TABLE camo_maintenance.revoked_tokens (
	id INTEGER auto_increment NOT NULL,
	token varchar(512) NOT NULL,
	sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP  NULL,
	sys_modified_date TIMESTAMP  on update CURRENT_TIMESTAMP NULL,
	CONSTRAINT revoked_tokens_PK PRIMARY KEY (id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_0900_ai_ci;
