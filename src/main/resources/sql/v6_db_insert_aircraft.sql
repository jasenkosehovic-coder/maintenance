INSERT INTO camo_maintenance.aircraft (make_name,model_name,serial,registration,company_id,status,manufacture_date,mtow_kg,amp_reference,dsg_cycles,dsg_hours,cycle_since_new,time_since_new,caution_days,caution_cycles,caution_hours,active,sys_created_by,sys_created_date,sys_modified_by,sys_modified_date,phase_in_cycles,phase_in_date,phase_in_hours) VALUES
	 ('SAAB','SF340A','340A-078','E7-NEL',1,'AIR','2000-01-22',50000.00,'AMP_REF',99000,'99000:00',43000,'45000:55',5,10,'20:00',1,'jasa','2026-01-26 23:04:24.427147',NULL,'2026-01-26 23:04:24.427147',43000,'2026-01-14','45000:55'),
	 ('Airbus','A300','3453455345-33','3545-45-4534534',1,'NONAIR','2020-01-09',49999.00,NULL,80000,'90000:00',0,'00:00',5,5,'5:00',1,'jasa','2026-01-26 23:08:19.684117',NULL,'2026-01-26 23:08:19.684117',NULL,NULL,NULL);

INSERT INTO camo_maintenance.user_aircrafts (user_id,aircraft_id,active,sys_created_by,sys_created_date,sys_modified_by,sys_modified_date,default_aircraft) VALUES
	 (1,1,1,'jasa','2026-01-21 23:01:35.416099','jasa','2026-01-21 23:04:03.727165',1),
	 (1,2,1,'jasa','2026-01-21 23:06:23.078016',NULL,'2026-01-21 23:06:23.078016',0);
