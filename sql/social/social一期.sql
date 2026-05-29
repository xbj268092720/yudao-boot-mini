-- social 一期：建表 + 字典 + OAuth2 客户端初始化（MySQL）

CREATE TABLE IF NOT EXISTS `social_user_profile` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `user_id` bigint NOT NULL,
  `device_id` varchar(128) NOT NULL,
  `nickname` varchar(64) NOT NULL,
  `avatar` varchar(255) DEFAULT NULL,
  `avatar_code` varchar(64) DEFAULT NULL,
  `gender` tinyint NOT NULL DEFAULT 0,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_social_user_profile_user` (`tenant_id`,`user_id`),
  UNIQUE KEY `uk_social_user_profile_device` (`tenant_id`,`device_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_space_template` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `name` varchar(64) NOT NULL,
  `resource_id` varchar(128) NOT NULL,
  `resource_version` varchar(32) NOT NULL DEFAULT 'v1',
  `seat_layout_json` text,
  `camera_config_json` text,
  `status` tinyint NOT NULL DEFAULT 1,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_room_template` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `name` varchar(64) NOT NULL,
  `host_seat_count` int NOT NULL DEFAULT 1,
  `guest_seat_count` int NOT NULL DEFAULT 8,
  `guest_click_take` bit(1) NOT NULL DEFAULT b'1',
  `default_space_template_id` bigint DEFAULT NULL,
  `status` tinyint NOT NULL DEFAULT 1,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_room` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `room_name` varchar(64) NOT NULL,
  `cover_url` varchar(255) DEFAULT NULL,
  `owner_user_id` bigint NOT NULL,
  `host_user_id` bigint DEFAULT NULL,
  `room_template_id` bigint NOT NULL,
  `space_template_id` bigint NOT NULL,
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '0草稿 1上架 2暂停 3关闭',
  `recommend_weight` int NOT NULL DEFAULT 0,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_room_member_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `room_id` bigint NOT NULL,
  `user_id` bigint NOT NULL,
  `join_time` datetime NOT NULL,
  `leave_time` datetime DEFAULT NULL,
  `leave_reason` varchar(32) DEFAULT 'LEAVE',
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_chat_message` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `room_id` bigint NOT NULL,
  `sender_user_id` bigint NOT NULL,
  `sender_nickname` varchar(64) NOT NULL,
  `message_type` varchar(16) NOT NULL DEFAULT 'TEXT',
  `content` varchar(500) NOT NULL,
  `audit_status` varchar(16) NOT NULL DEFAULT 'PASS',
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_gift_event` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `room_id` bigint NOT NULL,
  `sender_user_id` bigint NOT NULL,
  `sender_nickname` varchar(64) NOT NULL,
  `receiver_user_id` bigint DEFAULT NULL,
  `receiver_nickname` varchar(64) DEFAULT NULL,
  `gift_code` varchar(64) NOT NULL,
  `gift_name` varchar(64) NOT NULL,
  `gift_count` int NOT NULL DEFAULT 1,
  `asset_status` varchar(16) NOT NULL DEFAULT 'MOCK',
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_room_operation_log` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `room_id` bigint NOT NULL,
  `operator_user_id` bigint NOT NULL,
  `target_user_id` bigint DEFAULT NULL,
  `operation_type` varchar(32) NOT NULL,
  `reason` varchar(255) DEFAULT NULL,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  KEY `idx_social_room_operation_log_room` (`tenant_id`, `room_id`, `operation_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_seat_change_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `room_id` bigint NOT NULL,
  `seat_no` int NOT NULL,
  `user_id` bigint NOT NULL,
  `change_type` varchar(16) NOT NULL,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `system_oauth2_client`
(`client_id`,`secret`,`name`,`logo`,`description`,`status`,`access_token_validity_seconds`,`refresh_token_validity_seconds`,
 `redirect_uris`,`authorized_grant_types`,`scopes`,`auto_approve_scopes`,`authorities`,`resource_ids`,
 `additional_information`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 'social-godot-app','social-godot-app-secret','social-godot-app','', 'social app client',0,7200,2592000,
       '[]','[\"password\",\"refresh_token\"]','[\"social:app\"]','[\"social:app\"]','[]','[]','{}','1',NOW(),'1',NOW(),b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_oauth2_client` WHERE `client_id`='social-godot-app');

-- social 一期：后台菜单 + 权限点（ADMIN）
-- 约定：
-- 1) parent_id 使用系统管理（id=1）
-- 2) 角色映射使用管理员角色 role_id=1、tenant_id=1

SET @social_menu_root_id = 6800;
SET @social_room_menu_id = 6801;
SET @social_room_template_menu_id = 6802;
SET @social_space_template_menu_id = 6803;

-- 顶层目录：社交管理
INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT @social_menu_root_id, '社交管理', '', 1, 90, 1, '/social', 'ep:chat-dot-round', NULL, NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = @social_menu_root_id);

-- 房间实例管理
INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT @social_room_menu_id, '房间实例管理', 'social:room:query', 2, 1, @social_menu_root_id, 'room',
       'ep:office-building', 'social/room/index', 'SocialRoomAdmin',
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = @social_room_menu_id);

-- 房间模板管理
INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT @social_room_template_menu_id, '房间模板管理', 'social:room-template:query', 2, 2, @social_menu_root_id,
       'room-template', 'ep:files', 'social/room-template/index', 'SocialRoomTemplateAdmin',
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = @social_room_template_menu_id);

-- 空间模板管理
INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT @social_space_template_menu_id, '空间模板管理', 'social:space-template:query', 2, 3, @social_menu_root_id,
       'space-template', 'ep:box', 'social/space-template/index', 'SocialSpaceTemplateAdmin',
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = @social_space_template_menu_id);

-- 房间按钮权限
INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6811, '房间新增', 'social:room:create', 3, 1, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6811);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6812, '房间编辑', 'social:room:update', 3, 2, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6812);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6813, '房间上下线', 'social:room:update-status', 3, 3, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6813);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6814, '设置房主', 'social:room:set-owner', 3, 4, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6814);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6815, '设置主持', 'social:room:set-host', 3, 5, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6815);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6816, '踢人', 'social:room:kick-out', 3, 6, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6816);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6817, '关房', 'social:room:close', 3, 7, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6817);

-- 房间模板按钮权限
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6821, '房间模板新增', 'social:room-template:create', 3, 1, @social_room_template_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6821);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6822, '房间模板编辑', 'social:room-template:update', 3, 2, @social_room_template_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6822);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6823, '房间模板删除', 'social:room-template:delete', 3, 3, @social_room_template_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6823);

-- 空间模板按钮权限
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6831, '空间模板新增', 'social:space-template:create', 3, 1, @social_space_template_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6831);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 6832, '空间模板编辑', 'social:space-template:update', 3, 2, @social_space_template_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 6832);

-- 管理员角色授权（role_id=1，tenant_id=1）
INSERT INTO `system_role_menu`
(`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT 1, m.id, '1', NOW(), '1', NOW(), b'0', 1
FROM `system_menu` m
WHERE m.id IN (@social_menu_root_id, @social_room_menu_id, @social_room_template_menu_id, @social_space_template_menu_id,
               6811, 6812, 6813, 6814, 6815, 6816, 6817, 6821, 6822, 6823, 6831, 6832)
  AND NOT EXISTS (
    SELECT 1 FROM `system_role_menu` rm
    WHERE rm.role_id = 1 AND rm.menu_id = m.id AND rm.tenant_id = 1 AND rm.deleted = b'0'
  );

-- social 二期：礼物目录与聊天审核扩展（MySQL）
CREATE TABLE IF NOT EXISTS `social_gift_catalog` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `name` varchar(64) NOT NULL,
  `gift_code` varchar(64) NOT NULL,
  `price_cent` bigint NOT NULL DEFAULT 0,
  `effect_key` varchar(64) DEFAULT NULL,
  `status` tinyint NOT NULL DEFAULT 1,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_social_gift_catalog_code` (`tenant_id`,`gift_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `social_chat_audit` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `message_id` bigint NOT NULL,
  `room_id` bigint NOT NULL,
  `sender_user_id` bigint NOT NULL,
  `content` varchar(500) NOT NULL,
  `audit_status` varchar(16) NOT NULL DEFAULT 'PENDING',
  `reject_reason` varchar(255) DEFAULT NULL,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  KEY `idx_social_chat_audit_room` (`tenant_id`, `room_id`, `audit_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 二期默认礼物
INSERT INTO `social_gift_catalog`
(`tenant_id`,`name`,`gift_code`,`price_cent`,`effect_key`,`status`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 1,'测试玫瑰','rose_01',100,'rose_fx',1,'1',NOW(),'1',NOW(),b'0'
WHERE NOT EXISTS (
  SELECT 1 FROM `social_gift_catalog`
  WHERE `tenant_id` = 1 AND `gift_code` = 'rose_01' AND `deleted` = b'0'
);

-- 二期开关默认值（本地/预发可按环境覆盖）
INSERT INTO `system_config` (`id`,`category`,`type`,`name`,`key`,`value`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 96001, 'social', 1, '社交 RTC 真实通道开关', 'social.rtc.real-enabled', 'false', '二期默认关闭', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_config` WHERE `key` = 'social.rtc.real-enabled' AND `deleted` = b'0');
INSERT INTO `system_config` (`id`,`category`,`type`,`name`,`key`,`value`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 96002, 'social', 1, '社交礼物开关', 'social.gift.enabled', 'false', '二期默认关闭', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_config` WHERE `key` = 'social.gift.enabled' AND `deleted` = b'0');
INSERT INTO `system_config` (`id`,`category`,`type`,`name`,`key`,`value`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 96003, 'social', 1, '社交聊天审核开关', 'social.chat.audit-enabled', 'false', '二期默认关闭', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_config` WHERE `key` = 'social.chat.audit-enabled' AND `deleted` = b'0');
INSERT INTO `system_config` (`id`,`category`,`type`,`name`,`key`,`value`,`remark`,`creator`,`create_time`,`updater`,`update_time`,`deleted`)
SELECT 96004, 'social', 1, '社交房间干预开关', 'social.room.operation-enabled', 'false', '二期默认关闭', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_config` WHERE `key` = 'social.room.operation-enabled' AND `deleted` = b'0');

-- 二期后台菜单与权限（礼物/审核/干预）
SET @social_gift_menu_id = 6841;
SET @social_chat_audit_menu_id = 6842;
SET @social_room_operation_menu_id = 6843;

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT @social_gift_menu_id, '礼物管理', 'social:gift:query', 2, 4, @social_menu_root_id, 'gift',
       'ep:present', 'social/gift/index', 'SocialGiftAdmin',
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = @social_gift_menu_id);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT @social_chat_audit_menu_id, '聊天审核', 'social:chat-audit:query', 2, 5, @social_menu_root_id, 'chat-audit',
       'ep:chat-line-round', 'social/chat-audit/index', 'SocialChatAuditAdmin',
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = @social_chat_audit_menu_id);

INSERT INTO `system_menu`
(`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT @social_room_operation_menu_id, '房间干预', 'social:room:operation', 2, 6, @social_menu_root_id, 'room-operation',
       'ep:warning', 'social/room/index', 'SocialRoomAdmin',
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = @social_room_operation_menu_id);

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 68411, '礼物新增', 'social:gift:create', 3, 1, @social_gift_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 68411);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 68412, '礼物编辑', 'social:gift:update', 3, 2, @social_gift_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 68412);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 68413, '礼物流水查询', 'social:gift-record:query', 3, 3, @social_gift_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 68413);

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 68421, '审核通过', 'social:chat-audit:approve', 3, 1, @social_chat_audit_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 68421);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 68422, '审核拒绝', 'social:chat-audit:reject', 3, 2, @social_chat_audit_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 68422);

INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 68431, '锁麦', 'social:room:lock-seat', 3, 1, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 68431);
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`,
 `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
SELECT 68432, '强制闭麦', 'social:room:force-mute', 3, 2, @social_room_menu_id, '', '', '', NULL,
       0, b'1', b'1', b'1', '1', NOW(), '1', NOW(), b'0'
WHERE NOT EXISTS (SELECT 1 FROM `system_menu` WHERE `id` = 68432);

INSERT INTO `system_role_menu`
(`role_id`, `menu_id`, `creator`, `create_time`, `updater`, `update_time`, `deleted`, `tenant_id`)
SELECT 1, m.id, '1', NOW(), '1', NOW(), b'0', 1
FROM `system_menu` m
WHERE m.id IN (@social_gift_menu_id, @social_chat_audit_menu_id, @social_room_operation_menu_id,
               68411,68412,68413,68421,68422,68431,68432)
  AND NOT EXISTS (
    SELECT 1 FROM `system_role_menu` rm
    WHERE rm.role_id = 1 AND rm.menu_id = m.id AND rm.tenant_id = 1 AND rm.deleted = b'0'
  );
