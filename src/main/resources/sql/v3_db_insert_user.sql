INSERT INTO camo_maintenance.user_roles (user_role_id,user_id,role_id,sys_created_date)
	VALUES (1,1,1,'2025-11-01');
INSERT INTO camo_maintenance.roles (role_id,role_code,role_description,sys_created_date)
	VALUES (1,'admin','administrator','2025-11-01');
INSERT INTO camo_maintenance.roles (role_id,role_code,role_description,sys_created_date)
    VALUES (2,'user','user','2025-11-01');
INSERT INTO camo_maintenance.roles (role_id,role_code,role_description,sys_created_date)
    VALUES (3,'camo','CAMO user','2025-11-01');
INSERT INTO camo_maintenance.users (user_id,user_name,user_password,user_first_name,user_last_name,sys_created_by,sys_created_date)
	VALUES (1,'jasa','jasa2408','Jasenko','Sehovic','','2025-11-01');