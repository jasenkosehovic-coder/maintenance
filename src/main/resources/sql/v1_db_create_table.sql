CREATE DATABASE `camo_maintenance` DEFAULT CHARACTER SET utf8;
use camo_maintenance;

CREATE USER 'jasa'@'%' IDENTIFIED BY 'jasa2408';
GRANT CREATE USER ON *.* TO 'jasa'@'%';
GRANT EVENT ON *.* TO 'jasa'@'%';
GRANT FILE ON *.* TO 'jasa'@'%';
GRANT PROCESS ON *.* TO 'jasa'@'%';
GRANT RELOAD ON *.* TO 'jasa'@'%';
GRANT REPLICATION CLIENT ON *.* TO 'jasa'@'%';
GRANT REPLICATION SLAVE ON *.* TO 'jasa'@'%';
GRANT SHOW DATABASES ON *.* TO 'jasa'@'%';
GRANT SHUTDOWN ON *.* TO 'jasa'@'%';
GRANT SUPER ON *.* TO 'jasa'@'%';
GRANT CREATE TABLESPACE ON *.* TO 'jasa'@'%' WITH GRANT OPTION;
GRANT ALL PRIVILEGES ON `camo_maintenance`.* TO 'jasa'@'%';
FLUSH PRIVILEGES;

CREATE TABLE `revoked_tokens` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `token` varchar(512) NOT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `user_message` (
  `code` varchar(50) NOT NULL,
  `message` varchar(250) DEFAULT NULL,
  `description` varchar(50) DEFAULT NULL,
  `date_from` date DEFAULT NULL,
  `date_to` date DEFAULT NULL,
  `type_message` varchar(10) DEFAULT NULL,
  `sys_created_by` varchar(55) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(55) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `countries` (
  `country_id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(55) NOT NULL,
  `code` varchar(2) NOT NULL,
  `code3` varchar(3) DEFAULT NULL,
  `numeric_code` varchar(3) DEFAULT NULL,
  `active` tinyint(1) DEFAULT '1',
  `sys_created_by` varchar(55) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(55) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`country_id`),
  UNIQUE KEY `countries_code_un` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `companies` (
  `company_id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(55) NOT NULL,
  `address` varchar(55) DEFAULT NULL,
  `web` varchar(55) DEFAULT NULL,
  `oib` varchar(13) DEFAULT NULL,
  `mail` varchar(50) DEFAULT NULL,
  `city` varchar(50) DEFAULT NULL,
  `country_id` int(11) DEFAULT NULL,
  `active` tinyint(1) DEFAULT '1',
  `picture` blob,
  `picture_type` varchar(10) DEFAULT NULL,
  `sys_created_by` varchar(55) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(55) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`company_id`),
  KEY `fk_companies_country` (`country_id`),
  CONSTRAINT `fk_companies_country` FOREIGN KEY (`country_id`) REFERENCES `countries` (`country_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_name` varchar(55) NOT NULL,
  `password` varchar(55) NOT NULL,
  `first_name` varchar(100) DEFAULT NULL,
  `last_name` varchar(100) DEFAULT NULL,
  `company_id` int(11) DEFAULT NULL,
  `last_login` datetime(6) DEFAULT NULL,
  `refresh_Token` varchar(255) DEFAULT NULL,
  `licence_active_until` date DEFAULT NULL,
  `active` tinyint(1) DEFAULT '1',
  `mail` varchar(50) DEFAULT NULL,
  `oib` varchar(13) DEFAULT NULL,
  `picture` blob,
  `picture_type` varchar(10) DEFAULT NULL,
  `sys_created_by` varchar(50) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(50) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `users_UN` (`user_name`),
  UNIQUE KEY `UKk8d0f2n7n88w1a16yhua64onx` (`user_name`),
  KEY `fk_users_company` (`company_id`),
  CONSTRAINT `fk_users_company` FOREIGN KEY (`company_id`) REFERENCES `companies` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `roles` (
  `role_id` int(11) NOT NULL AUTO_INCREMENT,
  `role_code` varchar(55) NOT NULL,
  `role_description` text,
  `active` tinyint(1) DEFAULT '1',
  `sys_created_by` varchar(55) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(55) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `aircraft` (
                            `aircraft_id` int(11) NOT NULL AUTO_INCREMENT,
                            `make_name` varchar(50) NOT NULL,
                            `model_name` varchar(50) NOT NULL,
                            `serial` varchar(50) NOT NULL,
                            `registration` varchar(50) NOT NULL,
                            `company_id` int(11) DEFAULT NULL,
                            `status` varchar(20) DEFAULT NULL,
                            `manufacture_date` date DEFAULT NULL,
                            `mtow_kg` decimal(22,2) DEFAULT NULL,
                            `amp_reference` varchar(55) DEFAULT NULL,
                            `dsg_cycles` int(11) DEFAULT NULL,
                            `dsg_hours` varchar(20) DEFAULT NULL,
                            `cycle_since_new` int(11) DEFAULT NULL,
                            `time_since_new` varchar(20) DEFAULT NULL,
                            `phase_in_date` date DEFAULT NULL,
                            `phase_in_cycles` int DEFAULT NULL,
                            `phase_in_hours` varchar(20) DEFAULT NULL,
                            `caution_days` int(11) DEFAULT NULL,
                            `caution_cycles` int(11) DEFAULT NULL,
                            `caution_hours` varchar(20) DEFAULT NULL,
                            `active` tinyint(1) DEFAULT '1',
                            `sys_created_by` varchar(50) DEFAULT NULL,
                            `sys_created_date` datetime(6) DEFAULT NULL,
                            `sys_modified_by` varchar(50) DEFAULT NULL,
                            `sys_modified_date` datetime(6) DEFAULT NULL,
                            PRIMARY KEY (`aircraft_id`),
                            KEY `fk_aircraft_company` (`company_id`),
                            CONSTRAINT `fk_aircraft_company` FOREIGN KEY (`company_id`) REFERENCES `companies` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `user_roles` (
  `user_role_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `role_id` int(11) NOT NULL,
  `active` tinyint(1) DEFAULT '1',
  `sys_created_by` varchar(50) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(50) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`user_role_id`),
  KEY `fk_user_roles_user` (`user_id`),
  KEY `fk_user_roles_role` (`role_id`),
  CONSTRAINT `fk_user_roles_role` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`),
  CONSTRAINT `fk_user_roles_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `user_authorizations` (
  `authorization_id` int(11) NOT NULL AUTO_INCREMENT,
  `role_id` int(11) NOT NULL,
  `active` tinyint(1) DEFAULT '1',
  `authorization_code` varchar(55) NOT NULL,
  `authorization_description` text,
  `sys_created_by` varchar(55) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(55) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`authorization_id`),
  KEY `FKnycprr935d8uvp67lednhrwpg` (`role_id`),
  CONSTRAINT `FKnycprr935d8uvp67lednhrwpg` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `user_aircrafts` (
  `user_aircraft_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL,
  `aircraft_id` int(11) NOT NULL,
  `active` tinyint(1) DEFAULT '1',
  `default_aircraft` bit(1) DEFAULT NULL,
  `sys_created_by` varchar(50) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(50) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`user_aircraft_id`),
  UNIQUE KEY `uc_user_aircrafts` (`user_id`,`aircraft_id`),
  UNIQUE KEY `UK1c4n5qfd7wbmq38teaot0kmte` (`user_id`,`aircraft_id`),
  KEY `fk_user_aircrafts_aircraft` (`aircraft_id`),
  CONSTRAINT `fk_user_aircrafts_aircraft` FOREIGN KEY (`aircraft_id`) REFERENCES `aircraft` (`aircraft_id`),
  CONSTRAINT `fk_user_aircrafts_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `positions` (
  `position_id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `description` varchar(55) DEFAULT NULL,
  `ata` varchar(50) DEFAULT NULL,
  `aircraft_id` int(11) DEFAULT NULL,
  `active` tinyint(1) DEFAULT '1',
  `sys_created_by` varchar(50) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(50) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`position_id`),
  KEY `positions_aircraft_FK` (`aircraft_id`),
  CONSTRAINT `positions_aircraft_FK` FOREIGN KEY (`aircraft_id`) REFERENCES `aircraft` (`aircraft_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `component` (
  `component_id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) DEFAULT NULL,
  `part_number` varchar(50) DEFAULT NULL,
  `serial_number` varchar(50) NOT NULL,
  `position_id` int(11) DEFAULT NULL,
  `make_name` varchar(50) DEFAULT NULL,
  `model_name` varchar(50) DEFAULT NULL,
  `ata` varchar(20) DEFAULT NULL,
  `parent_part_number` varchar(50) DEFAULT NULL,
  `parent_serial_number` varchar(50) DEFAULT NULL,
  `group` varchar(100) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `aircraft_id` int(11) DEFAULT NULL,
  `company_id` int(11) DEFAULT NULL,
  `user_id` int(11) DEFAULT NULL,
  `manufacturing_date` date DEFAULT NULL,
  `install_date` date DEFAULT NULL,
  `install_cycles` int(11) DEFAULT NULL,
  `install_hours` varchar(20) DEFAULT NULL,
  `cycles_since_new` int(11) DEFAULT NULL,
  `time_since_new` varchar(20) DEFAULT NULL,
  `cycles_since_install` int(11) DEFAULT NULL,
  `time_since_install` varchar(20) DEFAULT NULL,
  `cycles_since_overhaul` int(11) DEFAULT NULL,
  `time_since_overhaul` varchar(20) DEFAULT NULL,
  `limit_date` date DEFAULT NULL,
  `limit_cycles` int(11) DEFAULT NULL,
  `limit_hours` varchar(20) DEFAULT NULL,
  `replace_component_serial` varchar(50) DEFAULT NULL,
  `active` bit(1) DEFAULT NULL,
  `sys_created_by` varchar(50) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(50) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`component_id`),
  KEY `fk_component_position` (`position_id`),
  KEY `fk_component_aircraft` (`aircraft_id`),
  KEY `FKkd5jegu8kq1oo9l8hgqorr60x` (`company_id`),
  KEY `FK1lbc8nbiyypesmq61cramv93b` (`user_id`),
  CONSTRAINT `FK1lbc8nbiyypesmq61cramv93b` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`),
  CONSTRAINT `FKkd5jegu8kq1oo9l8hgqorr60x` FOREIGN KEY (`company_id`) REFERENCES `companies` (`company_id`),
  CONSTRAINT `fk_component_aircraft` FOREIGN KEY (`aircraft_id`) REFERENCES `aircraft` (`aircraft_id`),
  CONSTRAINT `fk_component_position` FOREIGN KEY (`position_id`) REFERENCES `positions` (`position_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*-------------------------------------------------------------------*/

CREATE TABLE `skill` (
  `skill_id` int(11) NOT NULL AUTO_INCREMENT,
  `skill_name` varchar(255) NOT NULL,
  `description` text,
  `active` tinyint(1) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`skill_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `si_type` (
  `si_type_id` int(11) NOT NULL AUTO_INCREMENT,
  `type` varchar(255) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`si_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `si_issuer` (
  `si_issuer_id` int(11) NOT NULL AUTO_INCREMENT,
  `issuer` varchar(255) DEFAULT NULL,
  `issuer_shorthand` varchar(255) DEFAULT NULL,
  `website` varchar(255) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`si_issuer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `access_panel` (
  `access_panel_id` int(11) NOT NULL AUTO_INCREMENT,
  `man_hours` double DEFAULT NULL,
  `description` text,
  `make_id` int(11) DEFAULT NULL,
  `model_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`access_panel_id`),
  KEY `FK13sve1q4ap7xkc1l71xjhou7o` (`make_id`),
  KEY `FKrg2j6j6pub9lsmajraq39w4qh` (`model_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `compliance_task_type` (
  `compliance_task_type_id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `description` text,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`compliance_task_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `defect_aircraft` (
  `defect_id` int(11) NOT NULL AUTO_INCREMENT,
  `aircraft_id` int(11) NOT NULL,
  `ata` varchar(255) DEFAULT NULL,
  `defect_description` text,
  `defect_status` varchar(255) DEFAULT NULL,
  `defect_title` varchar(255) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `defect_source` varchar(255) DEFAULT NULL,
  `due_cycles` int(11) DEFAULT NULL,
  `due_date` date DEFAULT NULL,
  `due_hours` double DEFAULT NULL,
  `mel_number` varchar(255) DEFAULT NULL,
  `rectification` text,
  `skill_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`defect_id`),
  KEY `fk_aircraft_id` (`aircraft_id`),
  KEY `fk_defect_skill` (`skill_id`),
  CONSTRAINT `fk_aircraft_id` FOREIGN KEY (`aircraft_id`) REFERENCES `aircraft` (`aircraft_id`),
  CONSTRAINT `fk_defect_skill` FOREIGN KEY (`skill_id`) REFERENCES `skill` (`skill_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `defect_component` (
  `def_com_id` int(11) NOT NULL AUTO_INCREMENT,
  `component_id` int(11) DEFAULT NULL,
  `ata` varchar(255) DEFAULT NULL,
  `defect_description` text,
  `defect_status` varchar(255) DEFAULT NULL,
  `defect_title` varchar(255) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `defect_source` varchar(255) DEFAULT NULL,
  `due_cycles` int(11) DEFAULT NULL,
  `due_date` date DEFAULT NULL,
  `due_hours` double DEFAULT NULL,
  `mel_number` varchar(255) DEFAULT NULL,
  `rectification` text,
  `skill_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`def_com_id`),
  KEY `fk_defect_component_component` (`component_id`),
  KEY `fk_defect_component_skill` (`skill_id`),
  CONSTRAINT `fk_defect_component_component` FOREIGN KEY (`component_id`) REFERENCES `component` (`component_id`),
  CONSTRAINT `fk_defect_component_skill` FOREIGN KEY (`skill_id`) REFERENCES `skill` (`skill_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `paragraph_information` (
  `paragraph_information_id` int(11) NOT NULL AUTO_INCREMENT,
  `si_type_id` int(11) DEFAULT NULL,
  `identifier` varchar(255) DEFAULT NULL,
  `remark` text,
  `compliance_task_type_id` int(11) DEFAULT NULL,
  `threshold_date` date DEFAULT NULL,
  `threshold_days` int(11) DEFAULT NULL,
  `threshold_hours` double DEFAULT NULL,
  `tolerance_cycles` int(11) DEFAULT NULL,
  `tolerance_date` date DEFAULT NULL,
  `tolerance_hours` double DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`paragraph_information_id`),
  KEY `fk_paragraph_info_si_type` (`si_type_id`),
  KEY `fk_paragraph_info_compliance_task_type` (`compliance_task_type_id`),
  CONSTRAINT `fk_paragraph_info_compliance_task_type` FOREIGN KEY (`compliance_task_type_id`) REFERENCES `compliance_task_type` (`compliance_task_type_id`),
  CONSTRAINT `fk_paragraph_info_si_type` FOREIGN KEY (`si_type_id`) REFERENCES `si_type` (`si_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `paragraph_information_ac` (
  `paragraph_information_ac_id` int(11) NOT NULL AUTO_INCREMENT,
  `issue_number` varchar(255) DEFAULT NULL,
  `remarks` text,
  `paragraph_status_code_id` int(11) DEFAULT NULL,
  `last_acc_hours` double DEFAULT NULL,
  `last_acc_cycles` int(11) DEFAULT NULL,
  `last_acc_date` date DEFAULT NULL,
  `last_due_hours` double DEFAULT NULL,
  `last_due_cycles` int(11) DEFAULT NULL,
  `last_due_date` date DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`paragraph_information_ac_id`),
  KEY `fk_paragraph_info_ac_status` (`paragraph_status_code_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `si_definition` (
  `si_definition_id` int(11) NOT NULL AUTO_INCREMENT,
  `si_issuer_id` int(11) DEFAULT NULL,
  `issue_number` varchar(255) DEFAULT NULL,
  `publish_date` date DEFAULT NULL,
  `effective_date` date DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `si_type_id` int(11) DEFAULT NULL,
  `si_classification_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`si_definition_id`),
  KEY `fk_si_definition_issuer` (`si_issuer_id`),
  KEY `fk_si_definition_type` (`si_type_id`),
  KEY `fk_si_definition_classification` (`si_classification_id`),
  CONSTRAINT `fk_si_definition_classification` FOREIGN KEY (`si_classification_id`) REFERENCES `si_classification` (`si_classification_id`),
  CONSTRAINT `fk_si_definition_issuer` FOREIGN KEY (`si_issuer_id`) REFERENCES `si_issuer` (`si_issuer_id`),
  CONSTRAINT `fk_si_definition_type` FOREIGN KEY (`si_type_id`) REFERENCES `si_type` (`si_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `si_classification` (
  `si_classification_id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `description` text,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`si_classification_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `si_definition` (
  `si_definition_id` int(11) NOT NULL AUTO_INCREMENT,
  `si_issuer_id` int(11) DEFAULT NULL,
  `issue_number` varchar(255) DEFAULT NULL,
  `publish_date` date DEFAULT NULL,
  `effective_date` date DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `si_type_id` int(11) DEFAULT NULL,
  `si_classification_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`si_definition_id`),
  KEY `fk_si_definition_issuer` (`si_issuer_id`),
  KEY `fk_si_definition_type` (`si_type_id`),
  KEY `fk_si_definition_classification` (`si_classification_id`),
  CONSTRAINT `fk_si_definition_classification` FOREIGN KEY (`si_classification_id`) REFERENCES `si_classification` (`si_classification_id`),
  CONSTRAINT `fk_si_definition_issuer` FOREIGN KEY (`si_issuer_id`) REFERENCES `si_issuer` (`si_issuer_id`),
  CONSTRAINT `fk_si_definition_type` FOREIGN KEY (`si_type_id`) REFERENCES `si_type` (`si_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `paragraph_information_comp` (
  `paragraph_info_comp_id` int(11) NOT NULL AUTO_INCREMENT,
  `component_id` int(11) DEFAULT NULL,
  `si_type_id` int(11) DEFAULT NULL,
  `si_definition_id` int(11) DEFAULT NULL,
  `identifier` varchar(255) DEFAULT NULL,
  `remarks` text,
  `paragraph_status_code_id` int(11) DEFAULT NULL,
  `last_acc_hours` double DEFAULT NULL,
  `last_acc_cycles` int(11) DEFAULT NULL,
  `last_acc_date` date DEFAULT NULL,
  `last_due_hours` double DEFAULT NULL,
  `last_due_cycles` int(11) DEFAULT NULL,
  `last_due_date` date DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`paragraph_info_comp_id`),
  KEY `fk_paragraph_info_comp_component` (`component_id`),
  KEY `fk_paragraph_info_comp_si_type` (`si_type_id`),
  KEY `fk_paragraph_info_comp_si_def` (`si_definition_id`),
  KEY `fk_paragraph_info_comp_status` (`paragraph_status_code_id`),
  CONSTRAINT `fk_paragraph_info_comp_component` FOREIGN KEY (`component_id`) REFERENCES `component` (`component_id`),
  CONSTRAINT `fk_paragraph_info_comp_si_def` FOREIGN KEY (`si_definition_id`) REFERENCES `si_definition` (`si_definition_id`),
  CONSTRAINT `fk_paragraph_info_comp_si_type` FOREIGN KEY (`si_type_id`) REFERENCES `si_type` (`si_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_access_panel` (
  `task_access_panel_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_number` varchar(255) DEFAULT NULL,
  `access_panel_id` int(11) DEFAULT NULL,
  `make_id` int(11) DEFAULT NULL,
  `model_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_access_panel_id`),
  KEY `fk_task_access_panel_panel` (`access_panel_id`),
  KEY `FKs9s99817o90f23t1vmgidx529` (`make_id`),
  KEY `FKduq6xa37y2lalvaio14gf7h9j` (`model_id`),
  CONSTRAINT `fk_task_access_panel_panel` FOREIGN KEY (`access_panel_id`) REFERENCES `access_panel` (`access_panel_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_types` (
  `task_type_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_code` varchar(255) NOT NULL,
  `task_name` varchar(255) DEFAULT NULL,
  `task_description` text,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_definition` (
  `task_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_number` varchar(255) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `description` text,
  `company_text` text,
  `component_action` varchar(255) DEFAULT NULL,
  `task_type_id` int(11) DEFAULT NULL,
  `critical_inspection_id` int(11) DEFAULT NULL,
  `effectivity` varchar(255) DEFAULT NULL,
  `source` varchar(255) DEFAULT NULL,
  `interval_type` varchar(255) DEFAULT NULL,
  `section_id` int(11) DEFAULT NULL,
  `skill_id` int(11) DEFAULT NULL,
  `ata` varchar(255) DEFAULT NULL,
  `cdccl` tinyint(1) DEFAULT NULL,
  `ewis` tinyint(1) DEFAULT NULL,
  `task_hours` double DEFAULT NULL,
  `action_taken` text,
  `interval_cycles` int(11) DEFAULT NULL,
  `interval_date` varchar(255) DEFAULT NULL,
  `interval_hours` int(11) DEFAULT NULL,
  `threshold_cycles` int(11) DEFAULT NULL,
  `threshold_date` varchar(255) DEFAULT NULL,
  `threshold_days` int(11) DEFAULT NULL,
  `threshold_hours` int(11) DEFAULT NULL,
  `tolerance_cycles` int(11) DEFAULT NULL,
  `tolerance_date` varchar(255) DEFAULT NULL,
  `tolerance_hours` int(11) DEFAULT NULL,
  `make_id` int(11) DEFAULT NULL,
  `model_id` int(11) DEFAULT NULL,
  `zone_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_id`),
  KEY `fk_task_type` (`task_type_id`),
  KEY `fk_task_critical_inspection` (`critical_inspection_id`),
  KEY `fk_task_section` (`section_id`),
  KEY `fk_task_skill` (`skill_id`),
  KEY `fk_task_zone` (`zone_id`),
  KEY `FKfeqyi05wtwj7gl1dcrvnfymo8` (`make_id`),
  KEY `FK7dgbv8n0la43fcr4voig6dgv1` (`model_id`),
  CONSTRAINT `fk_task_skill` FOREIGN KEY (`skill_id`) REFERENCES `skill` (`skill_id`),
  CONSTRAINT `fk_task_type` FOREIGN KEY (`task_type_id`) REFERENCES `task_types` (`task_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_initialize_aircraft` (
  `init_task_id` int(11) NOT NULL AUTO_INCREMENT,
  `aircraft_id` int(11) DEFAULT NULL,
  `task_id` int(11) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT NULL,
  `note` text,
  `last_acc_hours` double DEFAULT NULL,
  `last_acc_cycles` int(11) DEFAULT NULL,
  `last_acc_date` date DEFAULT NULL,
  `last_due_hours` double DEFAULT NULL,
  `last_due_cycles` int(11) DEFAULT NULL,
  `last_due_date` date DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`init_task_id`),
  KEY `fk_init_aircraft` (`aircraft_id`),
  KEY `fk_init_task` (`task_id`),
  CONSTRAINT `fk_init_aircraft` FOREIGN KEY (`aircraft_id`) REFERENCES `aircraft` (`aircraft_id`),
  CONSTRAINT `fk_init_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_initialize_component` (
  `init_task_id` int(11) NOT NULL AUTO_INCREMENT,
  `component_id` int(11) DEFAULT NULL,
  `task_id` int(11) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT NULL,
  `note` text,
  `last_acc_hours` double DEFAULT NULL,
  `last_acc_cycles` int(11) DEFAULT NULL,
  `last_acc_date` date DEFAULT NULL,
  `last_due_hours` double DEFAULT NULL,
  `last_due_cycles` int(11) DEFAULT NULL,
  `last_due_date` date DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`init_task_id`),
  KEY `fk_init_component` (`component_id`),
  KEY `fk_init_component_task` (`task_id`),
  CONSTRAINT `fk_init_component` FOREIGN KEY (`component_id`) REFERENCES `component` (`component_id`),
  CONSTRAINT `fk_init_component_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_model_applicability` (
  `task_model_applicability_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_id` int(11) DEFAULT NULL,
  `make_id` int(11) DEFAULT NULL,
  `model_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_model_applicability_id`),
  KEY `fk_task_model_applicability_task` (`task_id`),
  KEY `FKq40ca50ch2deorstjueq81dlk` (`make_id`),
  KEY `FKdjtqffjh4col7idm7ytc6sev4` (`model_id`),
  CONSTRAINT `fk_task_model_applicability_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_model_position` (
  `task_model_position_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_id` int(11) DEFAULT NULL,
  `make_id` int(11) DEFAULT NULL,
  `model_id` int(11) DEFAULT NULL,
  `position_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_model_position_id`),
  KEY `fk_task_model_position_task` (`task_id`),
  KEY `fk_task_model_position_position` (`position_id`),
  KEY `FKc9ol96hghoidxokkvlgahgufa` (`make_id`),
  KEY `FKjoxi08f9vtitrsv3hkjuueu6i` (`model_id`),
  CONSTRAINT `fk_task_model_position_position` FOREIGN KEY (`position_id`) REFERENCES `positions` (`position_id`),
  CONSTRAINT `fk_task_model_position_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_model_position_part` (
  `task_model_position_part_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_id` int(11) DEFAULT NULL,
  `make_id` int(11) DEFAULT NULL,
  `model_id` int(11) DEFAULT NULL,
  `position_id` int(11) DEFAULT NULL,
  `part_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_model_position_part_id`),
  KEY `fk_task_model_position_part_task` (`task_id`),
  KEY `fk_task_model_position_part_position` (`position_id`),
  KEY `FKcuvq1kbv8vxxqciwvnr12qsxt` (`make_id`),
  KEY `FKna8m534di7df5ahly484544x1` (`model_id`),
  KEY `FKacg067tppx51xqgemh02mtj7h` (`part_id`),
  CONSTRAINT `fk_task_model_position_part_position` FOREIGN KEY (`position_id`) REFERENCES `positions` (`position_id`),
  CONSTRAINT `fk_task_model_position_part_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_part_applicability` (
  `task_part_applicability_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_id` int(11) DEFAULT NULL,
  `part_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_part_applicability_id`),
  KEY `fk_task_part_applicability_task` (`task_id`),
  KEY `FKowlfh9t74jxl8nunh2ie3sxv8` (`part_id`),
  CONSTRAINT `fk_task_part_applicability_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_part_position` (
  `task_part_position_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_id` int(11) DEFAULT NULL,
  `position_id` int(11) DEFAULT NULL,
  `part_id` int(11) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_part_position_id`),
  KEY `fk_task_part_position_task` (`task_id`),
  KEY `fk_task_part_position_position` (`position_id`),
  KEY `FK68uwoo2wedhrjpa9fy12vm7bp` (`part_id`),
  CONSTRAINT `fk_task_part_position_position` FOREIGN KEY (`position_id`) REFERENCES `positions` (`position_id`),
  CONSTRAINT `fk_task_part_position_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_reference` (
  `task_reference_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_id` int(11) DEFAULT NULL,
  `reference` varchar(255) DEFAULT NULL,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_reference_id`),
  KEY `fk_task_reference_task` (`task_id`),
  CONSTRAINT `fk_task_reference_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE `task_zone` (
  `task_zone_id` int(11) NOT NULL AUTO_INCREMENT,
  `task_id` int(11) DEFAULT NULL,
  `zone_id` int(11) DEFAULT NULL,
  `notes` text,
  `sys_created_by` varchar(255) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(255) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`task_zone_id`),
  KEY `fk_task_zone_task` (`task_id`),
  KEY `fk_task_zone_zone` (`zone_id`),
  CONSTRAINT `fk_task_zone_task` FOREIGN KEY (`task_id`) REFERENCES `task_definition` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

