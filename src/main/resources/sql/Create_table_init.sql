-- CREATE DATABASE camo_maintenance;

-- use camo_maintenance;
ALTER USER 'jasa_amer'@'%' IDENTIFIED WITH mysql_native_password BY 'sokop123';
FLUSH PRIVILEGES;

CREATE TABLE companies (
    company_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(255) NOT NULL,
    company_address VARCHAR(255),
    company_web VARCHAR(255),
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE users (
    user_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    user_name VARCHAR(255) NOT NULL,
    user_password VARCHAR(255) NOT NULL,
    user_first_name VARCHAR(255),
    user_last_name VARCHAR(255),
    company_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_users_company
        FOREIGN KEY (company_id)
        REFERENCES companies(company_id)
);


CREATE TABLE roles (
    role_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    role_code VARCHAR(255) NOT NULL,
    role_description TEXT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);


CREATE TABLE user_roles (
    user_role_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    role_id INT NOT NULL,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_user_roles_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id),
    CONSTRAINT fk_user_roles_role
        FOREIGN KEY (role_id)
        REFERENCES roles(role_id)
);


CREATE TABLE make (
    make_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    make_name VARCHAR(255) NOT NULL,
    make_description TEXT,
    veryon_id VARCHAR(255),
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP   
);


CREATE TABLE model (
    model_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    make_id INT NOT NULL,
    model_name VARCHAR(255) NOT NULL,
    veryon_id VARCHAR(255),
    model_type VARCHAR(255),
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_make
    FOREIGN KEY (make_id)
    REFERENCES make(make_id)
);


CREATE TABLE aircraft (
    aircraft_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    registration VARCHAR(255) NOT NULL,
    serial VARCHAR(255),
    make_id INT NOT NULL,
    model_id INT NOT NULL,
    aircraft_status VARCHAR(255),
    amm_reference VARCHAR(255),
    manufacture_date DATE,
    mpd_reference VARCHAR(255),
    mtow_kg FLOAT,
    total_cycles INT,
    total_hours FLOAT,
    caution_cycles INT,
    caution_days INT,
    caution_hours FLOAT,
    user_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_aircraft_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_aircraft_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id),
    CONSTRAINT fk_aircraft_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
);


CREATE TABLE user_aircrafts (
    user_aircraft_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    aircraft_id INT NOT NULL,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_user_aircrafts_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id),
    CONSTRAINT fk_user_aircrafts_aircraft
        FOREIGN KEY (aircraft_id)
        REFERENCES aircraft(aircraft_id),
    CONSTRAINT uc_user_aircrafts UNIQUE (user_id, aircraft_id)
);


CREATE TABLE skill (
    skill_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    skill_name VARCHAR(255) NOT NULL,
    description TEXT,
    active BOOLEAN,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO skill (skill_name, description, active) VALUES
('A', 'Minor scheduled line maintenance and simple defect rectification', TRUE),
('A1', 'A1 - Aeroplanes Turbine', FALSE),
('A2', 'A2 - Aeroplanes Piston', FALSE),
('A3', 'A3 - Helicopters Turbine', FALSE),
('A4', 'A4 - Helicopters Piston', FALSE),
('B1', 'Maintenance on aircraft structure, powerplant, and mechanical electrical systems, avionic systems requiring simple test to prove their serviceability and no troubleshooting', TRUE),
('B1.1', 'B1.1 - Aeroplanes Turbine', FALSE),
('B1.2', 'B1.2 - Aeroplanes Piston', FALSE),
('B1.3', 'B1.3 - Helicopters Turbine', FALSE),
('B1.4', 'B1.4 - Helicopters Piston', FALSE),
('B2', 'Maintenance performed on avionic and electrical systems and electric avionic tasks within powerplant and mechanical systems requiring only simple test and minor scheduled maintenance and simple defect rectification', TRUE),
('B3', 'Maintenance on aeroplane structure, powerplant and mechanical and electrical systemsl and on avionics systems requiring only simple tests to prove their serviceability and not requiring troubleshooting limited to non-pressurized aeroplanes of 2000 kg and below.', FALSE),
('B2L', 'The same as B2 but limited to the systems endorsed on the licence divided into the following system ratings: communication/navigation (com/nav), instruments, auto flight, surveillance, airframe systems.', FALSE),
('C', 'Base maintenance', TRUE);

CREATE TABLE defect_aircraft (
    defect_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    -- Ovdje cu preskociti registration i serial i vezati sa aircraft_id
    -- registration VARCHAR(255) NOT NULL,
    -- serial VARCHAR(255),
    aircraft_id INT NOT NULL,
    ata VARCHAR(255),
    defect_description TEXT,
    defect_status VARCHAR(255),
    defect_title VARCHAR(255),
    date DATE,
    defect_source VARCHAR(255),
    due_cycles INT,
    due_date DATE,
    due_hours FLOAT,
    mel_number VARCHAR(255),
    rectification TEXT,
    skill_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_aircraft_id
        FOREIGN KEY (aircraft_id)
        REFERENCES aircraft(aircraft_id),
    CONSTRAINT fk_defect_skill
        FOREIGN KEY (skill_id)
        REFERENCES skill(skill_id)
);

CREATE TABLE part (
    part_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    part_number VARCHAR(255),
    part_description TEXT,
    make_id INT,
    model_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_part_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_part_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id)
);


CREATE TABLE positions (
    position_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    position_name VARCHAR(255),
    ata VARCHAR(255),
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);


CREATE TABLE component (
    component_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    part_id INT,
    serial VARCHAR(255),
    make_id INT,
    model_id INT,
    position_id INT,
    -- Parent PN je vezan sa parent_part_id
    -- Ovako sam shvatio Vedrana da svaki part ima svoj parent part pa sam ga vezao po ID
    parent_part_id INT,
    -- Parent SN preimenovan u parent_serial
    parent_serial VARCHAR(255),
    aircraft_id INT,
    manufacturing_date DATE,
    note TEXT,
    total_cycles INT,
    total_hours FLOAT,
    install_cycles INT,
    install_date DATE,
    install_hours FLOAT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_component_part
        FOREIGN KEY (part_id)
        REFERENCES part(part_id),
    CONSTRAINT fk_component_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_component_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id),
    CONSTRAINT fk_component_position
        FOREIGN KEY (position_id)
        REFERENCES positions(position_id),
    CONSTRAINT fk_component_parent_part
        FOREIGN KEY (parent_part_id)
        REFERENCES part(part_id),
    CONSTRAINT fk_component_aircraft
        FOREIGN KEY (aircraft_id)
        REFERENCES aircraft(aircraft_id)
);


CREATE TABLE defect_component (
    def_com_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    component_id INT,
    ata VARCHAR(255),
    defect_description TEXT,
    defect_status VARCHAR(255),
    defect_title VARCHAR(255),
    date DATE,
    defect_source VARCHAR(255),
    due_cycles INT,
    due_date DATE,
    due_hours FLOAT,
    mel_number VARCHAR(255),
    rectification TEXT,
    skill_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_defect_component_component
        FOREIGN KEY (component_id)
        REFERENCES component(component_id),
    CONSTRAINT fk_defect_component_skill
        FOREIGN KEY (skill_id)
        REFERENCES skill(skill_id)
);


CREATE TABLE critical_inspection (
    crit_ins_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(255),
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO critical_inspection (type) VALUES
('Independent inspection'),
('Re-inspection'),
('Leak check');

CREATE TABLE section (
    section_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    description TEXT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO section (name, description) VALUES
(1, 'Introduction'),
(2, 'Systems and Powerplant'),
(3, 'Structures'),
(4, 'Zonal Inspections'),
(5, 'Life limited parts'),
(6, 'Airworthiness Direktives or Inspection Service Bulletin repettitive tasks'),
(7, 'STC and motifications derived tasks'),
(8, 'Structual repairs tasks');


CREATE TABLE access_panel (
    access_panel_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    man_hours FLOAT,
    description TEXT,
    make_id INT,
    model_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_access_panel_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_access_panel_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id)
);


CREATE TABLE zone (
    zone_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    description TEXT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Ovdje bi trebalo kreirati tabelu task_types u kojoj trebaju biti imena za taskove 
/* 
	-SVC
	-CHK
	-DET
	-RST
	-DIS
	-FPI
	-USI
	-FNC
	-OPC
	-LUB
	-BSI
*/

-- Ovdje sam napravio novu tabelu sa tipovima taskova
CREATE TABLE task_types (
    task_type_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_code VARCHAR(255) NOT NULL,
    task_name VARCHAR(255),
    task_description TEXT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- podatke sam pronasao na internetu i potrebno ih je provjeriti
INSERT INTO task_types (task_code, task_name, task_description) VALUES
('SVC', 'Service', 'Refers to tasks like checking fluid levels, draining traps, or refilling a system.'),
('CHK', 'Check', 'A general inspection to verify the condition or presence of an item.'),
('DET', 'Detailed Inspection', 'A more thorough visual inspection that may require magnification or a specific angle of view.'),
('RST', 'Restore', 'Restoring a component or system to a serviceable condition, which might involve an overhaul.'),
('DIS', 'Discard', 'A part has reached the end of its life limit and must be removed from service and disposed of.'),
('FPI', 'Fluorescent Penetrant Inspection', 'A non-destructive test to detect surface flaws in a material.'),
('USI', 'Ultrasonic Inspection', 'A non-destructive test that uses sound waves to detect flaws inside a material.'),
('FNC', 'Functional Check', 'A test to ensure a system or component is operating as it should, without necessarily measuring specific performance parameters.'),
('OPC', 'Operational Check', 'A simple test to confirm an item works correctly, often performed in a normal operating environment.'),
('LUB', 'Lubrication', 'The task of lubricating a component with grease or oil.'),
('BSI', 'Borescope Inspection', 'A visual inspection of an inaccessible area using a borescope.');


CREATE TABLE task_definition (
    task_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_number VARCHAR(255),
    -- sam_task VARCHAR(255),  -- izbacio
    -- sam_task se sastoji od:
		-- efectivity,
        -- task_number i
        -- pozicije (valjda), ali nije vezana sa tabelom positions
	title VARCHAR(255),
    description TEXT,
    company_text TEXT,
    component_action VARCHAR(255),
    task_type_id INT, -- Dodan foreign key za task_types tabelu
    critical_inspection_id INT,
    effectivity VARCHAR(255),
    source VARCHAR(255),
    interval_type VARCHAR(255),
    section_id INT,
    skill_id INT,
    ata VARCHAR(255),
    cdccl BOOLEAN,
    ewis BOOLEAN,
    task_hours FLOAT,
    action_taken TEXT,
    interval_cycles INT,
    interval_date VARCHAR(255),
    interval_hours INT,
    threshold_cycles INT,
    threshold_date VARCHAR(255),
    threshold_days INT,
    threshold_hours INT,
    tolerance_cycles INT,
    tolerance_date VARCHAR(255),
    tolerance_hours INT,
    make_id INT,
    model_id INT,
    zone_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_type
        FOREIGN KEY (task_type_id)
        REFERENCES task_types(task_type_id),
    CONSTRAINT fk_task_critical_inspection
        FOREIGN KEY (critical_inspection_id)
        REFERENCES critical_inspection(crit_ins_id),
    CONSTRAINT fk_task_section
        FOREIGN KEY (section_id)
        REFERENCES section(section_id),
    CONSTRAINT fk_task_skill
        FOREIGN KEY (skill_id)
        REFERENCES skill(skill_id),
    CONSTRAINT fk_task_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_task_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id),
    CONSTRAINT fk_task_zone
        FOREIGN KEY (zone_id)
        REFERENCES zone(zone_id)
);


CREATE TABLE task_access_panel (
    task_access_panel_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_number VARCHAR(255),
    -- prefix VARCHAR(255),
    -- suffix VARCHAR(255),
    access_panel_id INT,
    make_id INT,
    model_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_access_panel_panel
        FOREIGN KEY (access_panel_id)
        REFERENCES access_panel(access_panel_id),
    CONSTRAINT fk_task_access_panel_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_task_access_panel_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id)
);


CREATE TABLE task_zone (
    task_zone_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id INT,
    zone_id INT,
    notes TEXT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_zone_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id),
    CONSTRAINT fk_task_zone_zone
        FOREIGN KEY (zone_id)
        REFERENCES zone(zone_id)
);

CREATE TABLE task_reference (
    task_reference_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id INT,
    reference VARCHAR(255),
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_reference_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id)
);


CREATE TABLE task_model_applicability (
    task_model_applicability_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id INT,
    make_id INT,
    model_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_model_applicability_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id),
    CONSTRAINT fk_task_model_applicability_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_task_model_applicability_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id)
);


CREATE TABLE task_model_position (
    task_model_position_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id INT,
    make_id INT,
    model_id INT,
    position_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_model_position_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id),
    CONSTRAINT fk_task_model_position_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_task_model_position_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id),
    CONSTRAINT fk_task_model_position_position
        FOREIGN KEY (position_id)
        REFERENCES positions(position_id)
);


CREATE TABLE task_model_position_part (
    task_model_position_part_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id INT,
    make_id INT,
    model_id INT,
    position_id INT,
    part_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_model_position_part_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id),
    CONSTRAINT fk_task_model_position_part_make
        FOREIGN KEY (make_id)
        REFERENCES make(make_id),
    CONSTRAINT fk_task_model_position_part_model
        FOREIGN KEY (model_id)
        REFERENCES model(model_id),
    CONSTRAINT fk_task_model_position_part_position
        FOREIGN KEY (position_id)
        REFERENCES positions(position_id),
    CONSTRAINT fk_task_model_position_part_part
        FOREIGN KEY (part_id)
        REFERENCES part(part_id)
);


CREATE TABLE task_part_position (
    task_part_position_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id INT,
    position_id INT,
    part_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_part_position_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id),
    CONSTRAINT fk_task_part_position_position
        FOREIGN KEY (position_id)
        REFERENCES positions(position_id),
    CONSTRAINT fk_task_part_position_part
        FOREIGN KEY (part_id)
        REFERENCES part(part_id)
);


CREATE TABLE task_part_applicability (
    task_part_applicability_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id INT,
    part_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_part_applicability_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id),
    CONSTRAINT fk_task_part_applicability_part
        FOREIGN KEY (part_id)
        REFERENCES part(part_id)
);


CREATE TABLE task_initialize_aircraft (
    init_task_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    aircraft_id INT,
    task_id INT,
    is_active BOOLEAN,
    note TEXT,
    last_acc_hours FLOAT,
    last_acc_cycles INT,
    last_acc_date DATE,
    last_due_hours FLOAT,
    last_due_cycles INT,
    last_due_date DATE,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_init_aircraft
        FOREIGN KEY (aircraft_id)
        REFERENCES aircraft(aircraft_id),
    CONSTRAINT fk_init_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id)
);

CREATE TABLE task_initialize_component (
    init_task_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    component_id INT,
    task_id INT,
    is_active BOOLEAN,
    note TEXT,
    last_acc_hours FLOAT,
    last_acc_cycles INT,
    last_acc_date DATE,
    last_due_hours FLOAT,
    last_due_cycles INT,
    last_due_date DATE,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_init_component
        FOREIGN KEY (component_id)
        REFERENCES component(component_id),
    CONSTRAINT fk_init_component_task
        FOREIGN KEY (task_id)
        REFERENCES task_definition(task_id)
);

CREATE TABLE si_type (
    si_type_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(255),
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO si_type (type) VALUES
('AD'),
('SB'),
('EAD'),
('STC');

CREATE TABLE si_issuer (
    si_issuer_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    issuer VARCHAR(255),
    issuer_shorthand VARCHAR(255),
    website VARCHAR(255),
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO si_issuer (issuer, issuer_shorthand, website) VALUES
('European Union Aviation Safety Agency', 'EASA', 'https://ad.easa.europa.eu/'),
('Federal Aviation Administration', 'FAA', NULL),
('French Civil Aviation Authority', 'DGAC', NULL),
('Civil Aviation Authority', 'CAA', NULL),
('Transport Canada Civil Aviation', 'TCAA', NULL),
('Civil Aviation Safety Authority', 'CASA', NULL),
('International Civil Aviation Organization', 'ICAO', NULL),
('European Organisation for the Safety of Air Navigation', 'EUROCONTROL', NULL),
('SAAB A.B.', 'SAAB', NULL),
('General Electric', 'GE', NULL),
('Apph Wichita Inc', 'APPH', NULL),
('Dowty Rotol', 'DOWTY', NULL),
('UK Civil Aviation Authority', 'UK CAA', NULL),
('Swedish Airwothiness Directives', 'SAD', NULL);


CREATE TABLE si_classification (
    si_classification_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO si_classification (name) VALUES
('Mandatory'),
('Optional'),
('Recommended');


CREATE TABLE si_definition (
    si_definition_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    si_issuer_id INT,
    issue_number VARCHAR(255),
    publish_date DATE,
    effective_date DATE,
    title VARCHAR(255),
    si_type_id INT,
    si_classification_id INT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_si_definition_issuer
        FOREIGN KEY (si_issuer_id)
        REFERENCES si_issuer(si_issuer_id),
    CONSTRAINT fk_si_definition_type
        FOREIGN KEY (si_type_id)
        REFERENCES si_type(si_type_id),
    CONSTRAINT fk_si_definition_classification
        FOREIGN KEY (si_classification_id)
        REFERENCES si_classification(si_classification_id)
);


-- Dodatna tabela koja veze compliance_task_type
CREATE TABLE compliance_task_type (
    compliance_task_type_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO compliance_task_type (name) VALUES
('Manual Revision'),
('Modification'),
('Inspection'),
('Part Replacement'),
('Records Verification'),
('Repair');


CREATE TABLE paragraph_information (
    paragraph_information_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    si_type_id INT,
    identifier VARCHAR(255),
    remark TEXT,
    compliance_task_type_id INT,
    threshold_date DATE,
    threshold_days INT,
    threshold_hours FLOAT,
    tolerance_cycles INT,
    tolerance_date DATE,
    tolerance_hours FLOAT,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_paragraph_info_si_type
        FOREIGN KEY (si_type_id)
        REFERENCES si_type(si_type_id),
    CONSTRAINT fk_paragraph_info_compliance_task_type
        FOREIGN KEY (compliance_task_type_id)
        REFERENCES compliance_task_type(compliance_task_type_id)
);


CREATE TABLE paragraph_status_code (
    paragraph_status_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(255) NOT NULL,
    is_closed BOOLEAN,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO paragraph_status_code (code, is_closed) VALUES
('Open', FALSE),
('Closed', TRUE),
('Not Applicable', TRUE),
('Repetitive', FALSE),
('Superseded', TRUE),
('Completed', TRUE),
('Canceled', TRUE);


CREATE TABLE paragraph_information_ac (
    paragraph_information_ac_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    issue_number VARCHAR(255),
    remarks TEXT,
    paragraph_status_code_id INT,
    last_acc_hours FLOAT,
    last_acc_cycles INT,
    last_acc_date DATE,
    last_due_hours FLOAT,
    last_due_cycles INT,
    last_due_date DATE,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_paragraph_info_ac_status
        FOREIGN KEY (paragraph_status_code_id)
        REFERENCES paragraph_status_code(paragraph_status_id)
);


CREATE TABLE paragraph_information_comp (
    paragraph_info_comp_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    component_id INT,
    si_type_id INT,
    si_definition_id INT,
    identifier VARCHAR(255),
    remarks TEXT,
    paragraph_status_code_id INT,
    last_acc_hours FLOAT,
    last_acc_cycles INT,
    last_acc_date DATE,
    last_due_hours FLOAT,
    last_due_cycles INT,
    last_due_date DATE,
    sys_created_by VARCHAR(255),
    sys_created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_paragraph_info_comp_component
        FOREIGN KEY (component_id)
        REFERENCES component(component_id),
    CONSTRAINT fk_paragraph_info_comp_si_type
        FOREIGN KEY (si_type_id)
        REFERENCES si_type(si_type_id),
    CONSTRAINT fk_paragraph_info_comp_si_def
        FOREIGN KEY (si_definition_id)
        REFERENCES si_definition(si_definition_id),
    CONSTRAINT fk_paragraph_info_comp_status
        FOREIGN KEY (paragraph_status_code_id)
        REFERENCES paragraph_status_code(paragraph_status_id)
);
