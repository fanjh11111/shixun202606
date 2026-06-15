CREATE DATABASE IF NOT EXISTS channel_system
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE channel_system;

DROP TABLE IF EXISTS channel_operation_log;
DROP TABLE IF EXISTS channel_assistant_knowledge;
DROP TABLE IF EXISTS channel_commission_detail;
DROP TABLE IF EXISTS channel_commission_rule;
DROP TABLE IF EXISTS channel_business_audit;
DROP TABLE IF EXISTS channel_business_record;
DROP TABLE IF EXISTS channel_business_type;
DROP TABLE IF EXISTS channel_member_relation;
DROP TABLE IF EXISTS channel_member;
DROP TABLE IF EXISTS channel_club;
DROP TABLE IF EXISTS channel_campus;
DROP TABLE IF EXISTS channel_organization;
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
  user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  nick_name VARCHAR(50) NOT NULL,
  role_key VARCHAR(50) NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'enabled',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户';

CREATE TABLE channel_organization (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  level VARCHAR(30) NOT NULL,
  parent_id BIGINT NOT NULL DEFAULT 0,
  manager VARCHAR(50),
  phone VARCHAR(30),
  status VARCHAR(20) NOT NULL DEFAULT 'enabled',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME NULL ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='联通组织机构';

CREATE TABLE channel_campus (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  campus_name VARCHAR(100) NOT NULL,
  city_id BIGINT NOT NULL,
  manager_user_id BIGINT,
  address VARCHAR(255),
  status VARCHAR(20) NOT NULL DEFAULT 'enabled',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_campus_city (city_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='校园';

CREATE TABLE channel_club (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  club_name VARCHAR(100) NOT NULL,
  campus_id BIGINT NOT NULL,
  president_user_id BIGINT,
  status VARCHAR(20) NOT NULL DEFAULT 'enabled',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_club_campus (campus_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='校园青创社';

CREATE TABLE channel_member (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT,
  name VARCHAR(50) NOT NULL,
  role VARCHAR(30) NOT NULL COMMENT 'president/leader/member',
  campus_id BIGINT NOT NULL,
  club_id BIGINT NOT NULL,
  phone VARCHAR(30),
  status VARCHAR(20) NOT NULL DEFAULT 'enabled',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_member_campus (campus_id),
  INDEX idx_member_club (club_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='青创成员';

CREATE TABLE channel_member_relation (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  member_user_id BIGINT NOT NULL,
  parent_user_id BIGINT,
  effective_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  end_time DATETIME NULL,
  reason VARCHAR(255),
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_relation_member (member_user_id),
  INDEX idx_relation_parent (parent_user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成员上下级关系';

CREATE TABLE channel_business_type (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  type_code VARCHAR(50) NOT NULL UNIQUE,
  type_name VARCHAR(50) NOT NULL,
  base_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  status VARCHAR(20) NOT NULL DEFAULT 'enabled',
  remark VARCHAR(255),
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME NULL ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务类型';

CREATE TABLE channel_business_record (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  record_no VARCHAR(50) NOT NULL UNIQUE,
  business_type_id BIGINT NOT NULL,
  customer_name VARCHAR(80) NOT NULL,
  customer_phone VARCHAR(30),
  developer_user_id BIGINT NOT NULL,
  campus_id BIGINT NOT NULL,
  audit_status VARCHAR(20) NOT NULL DEFAULT 'pending',
  submit_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  audit_user_id BIGINT,
  audit_time DATETIME,
  remark VARCHAR(255),
  INDEX idx_record_status (audit_status),
  INDEX idx_record_developer (developer_user_id),
  INDEX idx_record_campus (campus_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务发展登记';

CREATE TABLE channel_business_audit (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  record_id BIGINT NOT NULL,
  audit_user_id BIGINT NOT NULL,
  audit_status VARCHAR(20) NOT NULL,
  audit_remark VARCHAR(255),
  audit_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_audit_record (record_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务审核记录';

CREATE TABLE channel_commission_rule (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  business_type_id BIGINT NOT NULL,
  base_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  leader_rate DECIMAL(6,4) NOT NULL DEFAULT 0.0000,
  president_rate DECIMAL(6,4) NOT NULL DEFAULT 0.0000,
  start_date DATE NOT NULL,
  end_date DATE NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'enabled',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_rule_type (business_type_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='佣金规则';

CREATE TABLE channel_commission_detail (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  record_id BIGINT NOT NULL,
  record_no VARCHAR(50) NOT NULL,
  receiver_user_id BIGINT NOT NULL,
  commission_type VARCHAR(30) NOT NULL,
  base_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  rate DECIMAL(6,4) NOT NULL DEFAULT 0.0000,
  amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  settle_status VARCHAR(20) NOT NULL DEFAULT 'pending',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  settle_time DATETIME,
  INDEX idx_commission_record (record_id),
  INDEX idx_commission_receiver (receiver_user_id),
  INDEX idx_commission_status (settle_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='佣金明细';

CREATE TABLE channel_assistant_knowledge (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(100) NOT NULL,
  category VARCHAR(50),
  content TEXT NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'enabled',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME NULL ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI助手知识库';

CREATE TABLE channel_operation_log (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  module_name VARCHAR(50) NOT NULL,
  operation_type VARCHAR(50) NOT NULL,
  operator VARCHAR(50),
  content VARCHAR(500),
  operation_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_log_time (operation_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志';

INSERT INTO sys_user (username, password, nick_name, role_key)
VALUES ('admin', 'admin123', '省分管理员', 'province_admin');

INSERT INTO channel_organization (id, name, level, parent_id, manager, phone)
VALUES
  (1, '江西联通省分公司', 'province', 0, '省分管理员', '13800000001'),
  (2, '南昌市分公司', 'city', 1, '刘经理', '13800000002');

INSERT INTO channel_campus (id, campus_name, city_id, manager_user_id, address)
VALUES
  (1, '江西财经大学', 2, 1, '江西省南昌市昌北经济技术开发区'),
  (2, '南昌大学', 2, 1, '江西省南昌市红谷滩区');

INSERT INTO channel_club (id, club_name, campus_id, president_user_id)
VALUES
  (1, '江西财经大学青创社', 1, 1),
  (2, '南昌大学青创社', 2, 1);

INSERT INTO channel_business_type (id, type_code, type_name, base_amount, remark)
VALUES
  (1, 'broadband', '宽带', 200.00, '校园宽带新装'),
  (2, 'mobile_card', '移网电话卡', 80.00, '校园号卡办理'),
  (3, 'secondary', '二卡', 50.00, '存量用户加办');

INSERT INTO channel_commission_rule (business_type_id, base_amount, leader_rate, president_rate, start_date, end_date)
VALUES
  (1, 200.00, 0.1000, 0.0500, '2026-06-01', '2026-12-31'),
  (2, 80.00, 0.0800, 0.0400, '2026-06-01', '2026-12-31'),
  (3, 50.00, 0.0600, 0.0300, '2026-06-01', '2026-12-31');
