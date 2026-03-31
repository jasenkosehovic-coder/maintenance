use camo_maintenance;

CREATE TABLE `invoice_header` (
  `invoice_header_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) DEFAULT NULL,
  `company_id` int(11) DEFAULT NULL,
  `invoice_number` varchar(100) NOT NULL,
  `invoice_date` date NOT NULL,
  `supplier_name` varchar(255) NOT NULL,
  `description` varchar(500) DEFAULT NULL,
  `vat_rate` decimal(5,2) DEFAULT '17.00',
  `total_amount_without_vat` decimal(15,2) DEFAULT '0.00',
  `total_amount_with_vat` decimal(15,2) DEFAULT '0.00',
  `active` tinyint(1) DEFAULT '1',
  `sys_created_by` varchar(55) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(55) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`invoice_header_id`),
  KEY `fk_invoice_header_user` (`user_id`),
  KEY `fk_invoice_header_company` (`company_id`),
  CONSTRAINT `fk_invoice_header_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`),
  CONSTRAINT `fk_invoice_header_company` FOREIGN KEY (`company_id`) REFERENCES `companies` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `invoice_item` (
  `invoice_item_id` int(11) NOT NULL AUTO_INCREMENT,
  `invoice_header_id` int(11) NOT NULL,
  `article_code` varchar(100) DEFAULT NULL,
  `article_name` varchar(255) NOT NULL,
  `quantity` decimal(15,4) NOT NULL DEFAULT '1.0000',
  `purchase_price` decimal(15,4) NOT NULL DEFAULT '0.0000',
  `margin_percent` decimal(5,2) DEFAULT '0.00',
  `price_without_vat` decimal(15,4) DEFAULT '0.0000',
  `vat_rate` decimal(5,2) DEFAULT '17.00',
  `mpc_price` decimal(15,4) DEFAULT '0.0000',
  `total_amount` decimal(15,4) DEFAULT '0.0000',
  `active` tinyint(1) DEFAULT '1',
  `sys_created_by` varchar(55) DEFAULT NULL,
  `sys_created_date` datetime(6) DEFAULT NULL,
  `sys_modified_by` varchar(55) DEFAULT NULL,
  `sys_modified_date` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`invoice_item_id`),
  KEY `fk_invoice_item_header` (`invoice_header_id`),
  CONSTRAINT `fk_invoice_item_header` FOREIGN KEY (`invoice_header_id`) REFERENCES `invoice_header` (`invoice_header_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
