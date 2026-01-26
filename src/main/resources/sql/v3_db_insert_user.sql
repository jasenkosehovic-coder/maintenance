INSERT INTO camo_maintenance.roles (role_id,role_code,role_description,sys_created_date)
	VALUES (1,'admin','administrator','2025-11-01');
INSERT INTO camo_maintenance.roles (role_id,role_code,role_description,sys_created_date)
    VALUES (2,'user','user','2025-11-01');
INSERT INTO camo_maintenance.roles (role_id,role_code,role_description,sys_created_date)
    VALUES (3,'camo','CAMO user','2025-11-01');
INSERT INTO camo_maintenance.users (user_id,user_name,password,first_name,last_name,sys_created_by,sys_created_date, company_id)
VALUES (1,'jasa','jasa2408','Jasenko','Sehovic','','2025-11-01',1);
INSERT INTO camo_maintenance.user_roles (user_id,role_id,active,sys_created_by,sys_created_date,sys_modified_by,sys_modified_date) VALUES
	 (1,1,1,NULL,'2025-11-01 00:00:00',NULL,NULL),
	 (1,2,1,NULL,'2025-11-01 00:00:00',NULL,NULL),
	 (1,3,1,NULL,'2025-11-01 00:00:00',NULL,NULL);
