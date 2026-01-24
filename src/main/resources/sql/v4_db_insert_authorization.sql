INSERT INTO camo_maintenance.user_authorizations
(active, authorization_code, authorization_description, sys_created_by, sys_created_date, sys_modified_by,
 sys_modified_date, role_id)
VALUES (1, 'add', 'addind items', NULL, NULL, NULL, NULL, 1),
       (1, 'edit', 'editing items', NULL, NULL, NULL, NULL, 1),
       (1, 'delete', 'delete items', NULL, NULL, NULL, NULL, 1),
       (1, 'view', 'view items', NULL, NULL, NULL, NULL, 1),
       (1, 'add', 'addind items', NULL, NULL, NULL, NULL, 2),
       (1, 'view', 'view items', NULL, NULL, NULL, NULL, 2),
       (1, 'view', 'view items', NULL, NULL, NULL, NULL, 3);
