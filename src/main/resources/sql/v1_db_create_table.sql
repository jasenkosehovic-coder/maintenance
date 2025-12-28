CREATE
DATABASE `camo_maintenance` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
-- use camo_maintenance;
ALTER
USER 'jasa_amer'@'%' IDENTIFIED WITH mysql_native_password BY 'sokop123';
FLUSH
PRIVILEGES;

CREATE TABLE camo_maintenance.revoked_tokens
(
    id                INTEGER auto_increment NOT NULL,
    token             varchar(512) NOT NULL,
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    sys_modified_date TIMESTAMP on update CURRENT_TIMESTAMP NULL,
    CONSTRAINT revoked_tokens_PK PRIMARY KEY (id)
) ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE user_message
(
    code                VARCHAR(50) NOT NULL,
    description         VARCHAR(250),
    message             VARCHAR(350),
    date_from           DATE,
    date_to             DATE NULL,
    type_message        VARCHAR(10),
    `sys_created_by`    varchar(255),
    `sys_created_date`  timestamp DEFAULT CURRENT_TIMESTAMP,
    `sys_modified_by`   varchar(255),
    `sys_modified_date` timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`code`)
);

CREATE TABLE `countries`
(
    `country_id`        int          NOT NULL AUTO_INCREMENT,
    `name`              varchar(255) NOT NULL,
    `code`              varchar(2)   NOT NULL,
    `code3`             varchar(3)   DEFAULT NULL,
    `numeric_code`      varchar(3)   DEFAULT NULL,
    `active`            tinyint(1)   DEFAULT '1',
    `sys_created_by`    varchar(255) DEFAULT NULL,
    `sys_created_date`  datetime(6) DEFAULT NULL,
    `sys_modified_by`   varchar(255) DEFAULT NULL,
    `sys_modified_date` datetime(6) DEFAULT NULL,
    PRIMARY KEY (`country_id`),
    UNIQUE KEY `countries_code_un` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `companies`
(
    `company_id`        int          NOT NULL AUTO_INCREMENT,
    `name`              varchar(255) NOT NULL,
    `address`           varchar(255) DEFAULT NULL,
    `web`               varchar(255) DEFAULT NULL,
    `oib`               varchar(100) DEFAULT NULL,
    `mail`              varchar(100) DEFAULT NULL,
    `city`              varchar(100) DEFAULT NULL,
    `country_id`        int          DEFAULT NULL,
    `active`            tinyint(1)   DEFAULT '1',
    `sys_created_by`    varchar(255) DEFAULT NULL,
    `sys_created_date`  datetime(6) DEFAULT NULL,
    `sys_modified_by`   varchar(255) DEFAULT NULL,
    `sys_modified_date` datetime(6) DEFAULT NULL,
    PRIMARY KEY (`company_id`),
    KEY                 `fk_companies_country` (`country_id`),
    CONSTRAINT `fk_companies_country` FOREIGN KEY (`country_id`) REFERENCES `countries` (`country_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `users`
(
    `user_id`              int          NOT NULL AUTO_INCREMENT,
    `user_name`            varchar(255) NOT NULL,
    `password`             varchar(255) NOT NULL,
    `first_name`           varchar(255) DEFAULT NULL,
    `last_name`            varchar(255) DEFAULT NULL,
    `company_id`           int          DEFAULT NULL,
    `last_login`           datetime(6) DEFAULT NULL,
    `refresh_Token`        varchar(255) DEFAULT NULL,
    `licence_active_until` date         DEFAULT NULL,
    `active`               tinyint(1)   DEFAULT '1',
    `sys_created_by`       varchar(255) DEFAULT NULL,
    `sys_created_date`     datetime(6) DEFAULT NULL,
    `sys_modified_by`      varchar(255) DEFAULT NULL,
    `sys_modified_date`    datetime(6) DEFAULT NULL,
    PRIMARY KEY (`user_id`),
    UNIQUE KEY `users_UN` (`user_name`),
    KEY                    `fk_users_company` (`company_id`),
    CONSTRAINT `fk_users_company` FOREIGN KEY (`company_id`) REFERENCES `companies` (`company_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `roles`
(
    `role_id`           int          NOT NULL AUTO_INCREMENT,
    `role_code`         varchar(255) NOT NULL,
    `role_description`  text,
    `active`            tinyint(1)   DEFAULT '1',
    `sys_created_by`    varchar(255) DEFAULT NULL,
    `sys_created_date`  datetime(6) DEFAULT NULL,
    `sys_modified_by`   varchar(255) DEFAULT NULL,
    `sys_modified_date` datetime(6) DEFAULT NULL,
    PRIMARY KEY (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `user_roles`
(
    `user_role_id`      int NOT NULL AUTO_INCREMENT,
    `user_id`           int NOT NULL,
    `role_id`           int NOT NULL,
    `active`            tinyint(1)   DEFAULT '1',
    `sys_created_by`    varchar(255) DEFAULT NULL,
    `sys_created_date`  datetime(6) DEFAULT NULL,
    `sys_modified_by`   varchar(255) DEFAULT NULL,
    `sys_modified_date` datetime(6) DEFAULT NULL,
    PRIMARY KEY (`user_role_id`),
    KEY                 `fk_user_roles_user` (`user_id`),
    KEY                 `fk_user_roles_role` (`role_id`),
    CONSTRAINT `fk_user_roles_role` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`),
    CONSTRAINT `fk_user_roles_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `authorizations`
(
    `authorization_id`          int          NOT NULL AUTO_INCREMENT,
    `role_id`                   int          NOT NULL,
    `authorization_code`        varchar(255) NOT NULL,
    `authorization_description` text,
    `active`                    tinyint(1) DEFAULT '1',
    `sys_created_date`          datetime(6) DEFAULT NULL,
    `sys_created_by`            varchar(255) DEFAULT NULL,
    `sys_modified_date`         datetime(6) DEFAULT NULL,
    `sys_modified_by`           varchar(255) DEFAULT NULL,
    PRIMARY KEY (`authorization_id`),
    KEY                         `FKsygfckdxyi3tl4wi5slpcwdnv` (`role_id`),
    CONSTRAINT `FKsygfckdxyi3tl4wi5slpcwdnv` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE make
(
    make_id           INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    make_name         VARCHAR(255) NOT NULL,
    make_description  TEXT,
    veryon_id         VARCHAR(255),
    active            tinyint(1)   DEFAULT '1',
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE model
(
    model_id          INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    make_id           INT          NOT NULL,
    model_name        VARCHAR(255) NOT NULL,
    veryon_id         VARCHAR(255),
    model_type        VARCHAR(255),
    active            tinyint(1)   DEFAULT '1',
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id)
);

CREATE TABLE `aircraft`
(
    `aircraft_id`       int          NOT NULL AUTO_INCREMENT,
    `registration`      varchar(255) NOT NULL,
    `serial`            varchar(255) DEFAULT NULL,
    `make_id`           int          NOT NULL,
    `model_id`          int          NOT NULL,
    `aircraft_status`   varchar(255) DEFAULT NULL,
    `amm_reference`     varchar(255) DEFAULT NULL,
    `manufacture_date`  date         DEFAULT NULL,
    `mpd_reference`     varchar(255) DEFAULT NULL,
    `mtow_kg` double DEFAULT NULL,
    `total_cycles`      int          DEFAULT NULL,
    `total_hours` double DEFAULT NULL,
    `caution_cycles`    int          DEFAULT NULL,
    `caution_days`      int          DEFAULT NULL,
    `caution_hours` double DEFAULT NULL,
    `company_id`        int          DEFAULT NULL,
    `active`            tinyint(1)  DEFAULT '1',
    `sys_created_by`    varchar(255) DEFAULT NULL,
    `sys_created_date`  datetime(6) DEFAULT NULL,
    `sys_modified_by`   varchar(255) DEFAULT NULL,
    `sys_modified_date` datetime(6) DEFAULT NULL,
    PRIMARY KEY (`aircraft_id`),
    KEY                 `fk_aircraft_company` (`company_id`),
    CONSTRAINT `fk_aircraft_company` FOREIGN KEY (`company_id`) REFERENCES `companies` (`company_id`),
    CONSTRAINT fk_aircraft_make FOREIGN KEY (make_id) REFERENCES make (make_id),
    CONSTRAINT fk_aircraft_model FOREIGN KEY (model_id) REFERENCES model (model_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `user_aircrafts`
(
    `user_aircraft_id`  int NOT NULL AUTO_INCREMENT,
    `user_id`           int NOT NULL,
    `aircraft_id`       int NOT NULL,
    `active`            tinyint(1)   DEFAULT '1',
    `sys_created_by`    varchar(255) DEFAULT NULL,
    `sys_created_date`  datetime(6) DEFAULT NULL,
    `sys_modified_by`   varchar(255) DEFAULT NULL,
    `sys_modified_date` datetime(6) DEFAULT NULL,
    PRIMARY KEY (`user_aircraft_id`),
    UNIQUE KEY `uc_user_aircrafts` (`user_id`,`aircraft_id`),
    UNIQUE KEY `UK1c4n5qfd7wbmq38teaot0kmte` (`user_id`,`aircraft_id`),
    KEY                 `fk_user_aircrafts_aircraft` (`aircraft_id`),
    CONSTRAINT `fk_user_aircrafts_aircraft` FOREIGN KEY (`aircraft_id`) REFERENCES `aircraft` (`aircraft_id`),
    CONSTRAINT `fk_user_aircrafts_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

use camo_maintenance;
CREATE TABLE skill
(
    skill_id          INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    skill_name        VARCHAR(255) NOT NULL,
    description       TEXT,
    active            BOOLEAN,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE defect_aircraft
(
    defect_id          INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    -- Ovdje cu preskociti registration i serial i vezati sa aircraft_id
    -- registration VARCHAR(255) NOT NULL,
    -- serial VARCHAR(255),
    aircraft_id        INT NOT NULL,
    ata                VARCHAR(255),
    defect_description TEXT,
    defect_status      VARCHAR(255),
    defect_title       VARCHAR(255),
    date               DATE,
    defect_source      VARCHAR(255),
    due_cycles         INT,
    due_date           DATE,
    due_hours          FLOAT,
    mel_number         VARCHAR(255),
    rectification      TEXT,
    skill_id           INT,
    sys_created_by     VARCHAR(255),
    sys_created_date   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by    VARCHAR(255),
    sys_modified_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_aircraft_id
        FOREIGN KEY (aircraft_id)
            REFERENCES aircraft (aircraft_id),
    CONSTRAINT fk_defect_skill
        FOREIGN KEY (skill_id)
            REFERENCES skill (skill_id)
);

CREATE TABLE part
(
    part_id           INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    part_number       VARCHAR(255),
    part_description  TEXT,
    make_id           INT,
    model_id          INT,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_part_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id),
    CONSTRAINT fk_part_model
        FOREIGN KEY (model_id)
            REFERENCES model (model_id)
);

CREATE TABLE positions
(
    position_id       INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    position_name     VARCHAR(255),
    ata               VARCHAR(255),
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE component
(
    component_id       INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    part_id            INT,
    serial             VARCHAR(255),
    make_id            INT,
    model_id           INT,
    position_id        INT,
    -- Parent PN je vezan sa parent_part_id
    -- Ovako sam shvatio Vedrana da svaki part ima svoj parent part pa sam ga vezao po ID
    parent_part_id     INT,
    -- Parent SN preimenovan u parent_serial
    parent_serial      VARCHAR(255),
    aircraft_id        INT,
    manufacturing_date DATE,
    note               TEXT,
    total_cycles       INT,
    total_hours        FLOAT,
    install_cycles     INT,
    install_date       DATE,
    install_hours      FLOAT,
    sys_created_by     VARCHAR(255),
    sys_created_date   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by    VARCHAR(255),
    sys_modified_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_component_part
        FOREIGN KEY (part_id)
            REFERENCES part (part_id),
    CONSTRAINT fk_component_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id),
    CONSTRAINT fk_component_model
        FOREIGN KEY (model_id)
            REFERENCES model (model_id),
    CONSTRAINT fk_component_position
        FOREIGN KEY (position_id)
            REFERENCES positions (position_id),
    CONSTRAINT fk_component_parent_part
        FOREIGN KEY (parent_part_id)
            REFERENCES part (part_id),
    CONSTRAINT fk_component_aircraft
        FOREIGN KEY (aircraft_id)
            REFERENCES aircraft (aircraft_id)
);

CREATE TABLE defect_component
(
    def_com_id         INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    component_id       INT,
    ata                VARCHAR(255),
    defect_description TEXT,
    defect_status      VARCHAR(255),
    defect_title       VARCHAR(255),
    date               DATE,
    defect_source      VARCHAR(255),
    due_cycles         INT,
    due_date           DATE,
    due_hours          FLOAT,
    mel_number         VARCHAR(255),
    rectification      TEXT,
    skill_id           INT,
    sys_created_by     VARCHAR(255),
    sys_created_date   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by    VARCHAR(255),
    sys_modified_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_defect_component_component
        FOREIGN KEY (component_id)
            REFERENCES component (component_id),
    CONSTRAINT fk_defect_component_skill
        FOREIGN KEY (skill_id)
            REFERENCES skill (skill_id)
);

CREATE TABLE critical_inspection
(
    crit_ins_id       INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    type              VARCHAR(255),
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE section
(
    section_id        INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name              VARCHAR(255),
    description       TEXT,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE access_panel
(
    access_panel_id   INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    man_hours         FLOAT,
    description       TEXT,
    make_id           INT,
    model_id          INT,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_access_panel_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id),
    CONSTRAINT fk_access_panel_model
        FOREIGN KEY (model_id)
            REFERENCES model (model_id)
);

CREATE TABLE zone
(
    zone_id           INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name              VARCHAR(255),
    description       TEXT,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE task_types
(
    task_type_id      INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_code         VARCHAR(255) NOT NULL,
    task_name         VARCHAR(255),
    task_description  TEXT,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE task_definition
(
    task_id                INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_number            VARCHAR(255),
    -- sam_task VARCHAR(255),  -- izbacio
    -- sam_task se sastoji od:
    -- efectivity,
    -- task_number i
    -- pozicije (valjda), ali nije vezana sa tabelom positions
    title                  VARCHAR(255),
    description            TEXT,
    company_text           TEXT,
    component_action       VARCHAR(255),
    task_type_id           INT, -- Dodan foreign key za task_types tabelu
    critical_inspection_id INT,
    effectivity            VARCHAR(255),
    source                 VARCHAR(255),
    interval_type          VARCHAR(255),
    section_id             INT,
    skill_id               INT,
    ata                    VARCHAR(255),
    cdccl                  BOOLEAN,
    ewis                   BOOLEAN,
    task_hours             FLOAT,
    action_taken           TEXT,
    interval_cycles        INT,
    interval_date          VARCHAR(255),
    interval_hours         INT,
    threshold_cycles       INT,
    threshold_date         VARCHAR(255),
    threshold_days         INT,
    threshold_hours        INT,
    tolerance_cycles       INT,
    tolerance_date         VARCHAR(255),
    tolerance_hours        INT,
    make_id                INT,
    model_id               INT,
    zone_id                INT,
    sys_created_by         VARCHAR(255),
    sys_created_date       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by        VARCHAR(255),
    sys_modified_date      TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_type
        FOREIGN KEY (task_type_id)
            REFERENCES task_types (task_type_id),
    CONSTRAINT fk_task_critical_inspection
        FOREIGN KEY (critical_inspection_id)
            REFERENCES critical_inspection (crit_ins_id),
    CONSTRAINT fk_task_section
        FOREIGN KEY (section_id)
            REFERENCES section (section_id),
    CONSTRAINT fk_task_skill
        FOREIGN KEY (skill_id)
            REFERENCES skill (skill_id),
    CONSTRAINT fk_task_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id),
    CONSTRAINT fk_task_model
        FOREIGN KEY (model_id)
            REFERENCES model (model_id),
    CONSTRAINT fk_task_zone
        FOREIGN KEY (zone_id)
            REFERENCES zone (zone_id)
);

CREATE TABLE task_access_panel
(
    task_access_panel_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_number          VARCHAR(255),
    -- prefix VARCHAR(255),
    -- suffix VARCHAR(255),
    access_panel_id      INT,
    make_id              INT,
    model_id             INT,
    sys_created_by       VARCHAR(255),
    sys_created_date     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by      VARCHAR(255),
    sys_modified_date    TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_access_panel_panel
        FOREIGN KEY (access_panel_id)
            REFERENCES access_panel (access_panel_id),
    CONSTRAINT fk_task_access_panel_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id),
    CONSTRAINT fk_task_access_panel_model
        FOREIGN KEY (model_id)
            REFERENCES model (model_id)
);

CREATE TABLE task_zone
(
    task_zone_id      INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id           INT,
    zone_id           INT,
    notes             TEXT,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_zone_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id),
    CONSTRAINT fk_task_zone_zone
        FOREIGN KEY (zone_id)
            REFERENCES zone (zone_id)
);

CREATE TABLE task_reference
(
    task_reference_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id           INT,
    reference         VARCHAR(255),
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_reference_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id)
);

CREATE TABLE task_model_applicability
(
    task_model_applicability_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id                     INT,
    make_id                     INT,
    model_id                    INT,
    sys_created_by              VARCHAR(255),
    sys_created_date            TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by             VARCHAR(255),
    sys_modified_date           TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_model_applicability_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id),
    CONSTRAINT fk_task_model_applicability_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id),
    CONSTRAINT fk_task_model_applicability_model
        FOREIGN KEY (model_id)
            REFERENCES model (model_id)
);

CREATE TABLE task_model_position
(
    task_model_position_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id                INT,
    make_id                INT,
    model_id               INT,
    position_id            INT,
    sys_created_by         VARCHAR(255),
    sys_created_date       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by        VARCHAR(255),
    sys_modified_date      TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_model_position_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id),
    CONSTRAINT fk_task_model_position_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id),
    CONSTRAINT fk_task_model_position_model
        FOREIGN KEY (model_id)
            REFERENCES model (model_id),
    CONSTRAINT fk_task_model_position_position
        FOREIGN KEY (position_id)
            REFERENCES positions (position_id)
);

CREATE TABLE task_model_position_part
(
    task_model_position_part_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id                     INT,
    make_id                     INT,
    model_id                    INT,
    position_id                 INT,
    part_id                     INT,
    sys_created_by              VARCHAR(255),
    sys_created_date            TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by             VARCHAR(255),
    sys_modified_date           TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_model_position_part_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id),
    CONSTRAINT fk_task_model_position_part_make
        FOREIGN KEY (make_id)
            REFERENCES make (make_id),
    CONSTRAINT fk_task_model_position_part_model
        FOREIGN KEY (model_id)
            REFERENCES model (model_id),
    CONSTRAINT fk_task_model_position_part_position
        FOREIGN KEY (position_id)
            REFERENCES positions (position_id),
    CONSTRAINT fk_task_model_position_part_part
        FOREIGN KEY (part_id)
            REFERENCES part (part_id)
);

CREATE TABLE task_part_position
(
    task_part_position_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id               INT,
    position_id           INT,
    part_id               INT,
    sys_created_by        VARCHAR(255),
    sys_created_date      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by       VARCHAR(255),
    sys_modified_date     TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_part_position_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id),
    CONSTRAINT fk_task_part_position_position
        FOREIGN KEY (position_id)
            REFERENCES positions (position_id),
    CONSTRAINT fk_task_part_position_part
        FOREIGN KEY (part_id)
            REFERENCES part (part_id)
);

CREATE TABLE task_part_applicability
(
    task_part_applicability_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    task_id                    INT,
    part_id                    INT,
    sys_created_by             VARCHAR(255),
    sys_created_date           TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by            VARCHAR(255),
    sys_modified_date          TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_task_part_applicability_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id),
    CONSTRAINT fk_task_part_applicability_part
        FOREIGN KEY (part_id)
            REFERENCES part (part_id)
);

CREATE TABLE task_initialize_aircraft
(
    init_task_id      INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    aircraft_id       INT,
    task_id           INT,
    is_active         BOOLEAN,
    note              TEXT,
    last_acc_hours    FLOAT,
    last_acc_cycles   INT,
    last_acc_date     DATE,
    last_due_hours    FLOAT,
    last_due_cycles   INT,
    last_due_date     DATE,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_init_aircraft
        FOREIGN KEY (aircraft_id)
            REFERENCES aircraft (aircraft_id),
    CONSTRAINT fk_init_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id)
);

CREATE TABLE task_initialize_component
(
    init_task_id      INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    component_id      INT,
    task_id           INT,
    is_active         BOOLEAN,
    note              TEXT,
    last_acc_hours    FLOAT,
    last_acc_cycles   INT,
    last_acc_date     DATE,
    last_due_hours    FLOAT,
    last_due_cycles   INT,
    last_due_date     DATE,
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_init_component
        FOREIGN KEY (component_id)
            REFERENCES component (component_id),
    CONSTRAINT fk_init_component_task
        FOREIGN KEY (task_id)
            REFERENCES task_definition (task_id)
);

CREATE TABLE si_type
(
    si_type_id        INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    type              VARCHAR(255),
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

INSERT INTO si_type (type)
VALUES ('AD'),
       ('SB'),
       ('EAD'),
       ('STC');

CREATE TABLE si_issuer
(
    si_issuer_id      INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    issuer            VARCHAR(255),
    issuer_shorthand  VARCHAR(255),
    website           VARCHAR(255),
    sys_created_by    VARCHAR(255),
    sys_created_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by   VARCHAR(255),
    sys_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE si_classification
(
    si_classification_id INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name                 VARCHAR(255) NOT NULL,
    description          TEXT,
    sys_created_by       VARCHAR(255),
    sys_created_date     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by      VARCHAR(255),
    sys_modified_date    TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE si_definition
(
    si_definition_id     INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    si_issuer_id         INT,
    issue_number         VARCHAR(255),
    publish_date         DATE,
    effective_date       DATE,
    title                VARCHAR(255),
    si_type_id           INT,
    si_classification_id INT,
    sys_created_by       VARCHAR(255),
    sys_created_date     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by      VARCHAR(255),
    sys_modified_date    TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_si_definition_issuer
        FOREIGN KEY (si_issuer_id)
            REFERENCES si_issuer (si_issuer_id),
    CONSTRAINT fk_si_definition_type
        FOREIGN KEY (si_type_id)
            REFERENCES si_type (si_type_id),
    CONSTRAINT fk_si_definition_classification
        FOREIGN KEY (si_classification_id)
            REFERENCES si_classification (si_classification_id)
);

-- Dodatna tabela koja veze compliance_task_type
CREATE TABLE compliance_task_type
(
    compliance_task_type_id INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name                    VARCHAR(255) NOT NULL,
    description             TEXT,
    sys_created_by          VARCHAR(255),
    sys_created_date        TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by         VARCHAR(255),
    sys_modified_date       TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE paragraph_information
(
    paragraph_information_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    si_type_id               INT,
    identifier               VARCHAR(255),
    remark                   TEXT,
    compliance_task_type_id  INT,
    threshold_date           DATE,
    threshold_days           INT,
    threshold_hours          FLOAT,
    tolerance_cycles         INT,
    tolerance_date           DATE,
    tolerance_hours          FLOAT,
    sys_created_by           VARCHAR(255),
    sys_created_date         TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by          VARCHAR(255),
    sys_modified_date        TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_paragraph_info_si_type
        FOREIGN KEY (si_type_id)
            REFERENCES si_type (si_type_id),
    CONSTRAINT fk_paragraph_info_compliance_task_type
        FOREIGN KEY (compliance_task_type_id)
            REFERENCES compliance_task_type (compliance_task_type_id)
);

CREATE TABLE paragraph_status_code
(
    paragraph_status_id INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    code                VARCHAR(255) NOT NULL,
    is_closed           BOOLEAN,
    sys_created_by      VARCHAR(255),
    sys_created_date    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by     VARCHAR(255),
    sys_modified_date   TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE paragraph_information_ac
(
    paragraph_information_ac_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    issue_number                VARCHAR(255),
    remarks                     TEXT,
    paragraph_status_code_id    INT,
    last_acc_hours              FLOAT,
    last_acc_cycles             INT,
    last_acc_date               DATE,
    last_due_hours              FLOAT,
    last_due_cycles             INT,
    last_due_date               DATE,
    sys_created_by              VARCHAR(255),
    sys_created_date            TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by             VARCHAR(255),
    sys_modified_date           TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_paragraph_info_ac_status
        FOREIGN KEY (paragraph_status_code_id)
            REFERENCES paragraph_status_code (paragraph_status_id)
);

CREATE TABLE paragraph_information_comp
(
    paragraph_info_comp_id   INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    component_id             INT,
    si_type_id               INT,
    si_definition_id         INT,
    identifier               VARCHAR(255),
    remarks                  TEXT,
    paragraph_status_code_id INT,
    last_acc_hours           FLOAT,
    last_acc_cycles          INT,
    last_acc_date            DATE,
    last_due_hours           FLOAT,
    last_due_cycles          INT,
    last_due_date            DATE,
    sys_created_by           VARCHAR(255),
    sys_created_date         TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sys_modified_by          VARCHAR(255),
    sys_modified_date        TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_paragraph_info_comp_component
        FOREIGN KEY (component_id)
            REFERENCES component (component_id),
    CONSTRAINT fk_paragraph_info_comp_si_type
        FOREIGN KEY (si_type_id)
            REFERENCES si_type (si_type_id),
    CONSTRAINT fk_paragraph_info_comp_si_def
        FOREIGN KEY (si_definition_id)
            REFERENCES si_definition (si_definition_id),
    CONSTRAINT fk_paragraph_info_comp_status
        FOREIGN KEY (paragraph_status_code_id)
            REFERENCES paragraph_status_code (paragraph_status_id)
);
