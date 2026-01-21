INSERT INTO camo_maintenance.aircraft (registration,serial,amm_reference,manufacture_date,mpd_reference,mtow_kg,total_cycles,total_hours,caution_cycles,caution_hours,company_id,active,sys_created_by,sys_created_date,sys_modified_by,sys_modified_date,status,caution_date,install_cycles,install_date,install_hours,make_name,model_name) VALUES
	 ('E7-NEL','340A-078','AMM-434324','2000-01-03','MPD-235254',5555.00,54354,'4444:55',10,'200:00',1,1,'jasa','2026-01-21 23:01:35.344971','jasa','2026-01-21 23:04:03.727165','FLY','2026-01-29',34434,'2026-01-02','4332:00','SAAB','SF340A'),
	 ('35345-35355','4235-TT-4536',NULL,NULL,NULL,NULL,NULL,'00:00',NULL,'00:00',1,1,'jasa','2026-01-21 23:06:23.064641',NULL,'2026-01-21 23:06:23.064641','SERVICE',NULL,NULL,NULL,'00:00','Airbus','A300');
INSERT INTO camo_maintenance.user_aircrafts (user_id,aircraft_id,active,sys_created_by,sys_created_date,sys_modified_by,sys_modified_date,default_aircraft) VALUES
	 (1,1,1,'jasa','2026-01-21 23:01:35.416099','jasa','2026-01-21 23:04:03.727165',1),
	 (1,2,1,'jasa','2026-01-21 23:06:23.078016',NULL,'2026-01-21 23:06:23.078016',0);
