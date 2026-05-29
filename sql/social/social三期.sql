-- 三期（第一波次）DDL：钱包 + Mock 支付

CREATE TABLE IF NOT EXISTS `social_wallet_account` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `user_id` bigint NOT NULL,
  `candy_balance` bigint NOT NULL DEFAULT 0,
  `diamond_balance` bigint NOT NULL DEFAULT 0,
  `version` bigint NOT NULL DEFAULT 0,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_social_wallet_account_user` (`tenant_id`, `user_id`),
  KEY `idx_social_wallet_account_user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社交-钱包账户';

CREATE TABLE IF NOT EXISTS `social_wallet_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `user_id` bigint NOT NULL,
  `currency_type` varchar(16) NOT NULL,
  `record_type` varchar(16) NOT NULL,
  `amount` bigint NOT NULL,
  `balance_after` bigint NOT NULL,
  `biz_type` varchar(32) NOT NULL,
  `biz_id` varchar(64) NOT NULL,
  `idempotency_key` varchar(64) DEFAULT NULL,
  `remark` varchar(255) DEFAULT NULL,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  KEY `idx_social_wallet_record_user` (`tenant_id`, `user_id`, `id`),
  KEY `idx_social_wallet_record_biz` (`tenant_id`, `biz_type`, `biz_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社交-钱包流水';

CREATE TABLE IF NOT EXISTS `social_payment_order` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `order_no` varchar(64) NOT NULL,
  `user_id` bigint NOT NULL,
  `currency_type` varchar(16) NOT NULL,
  `amount` bigint NOT NULL,
  `provider` varchar(16) NOT NULL,
  `status` varchar(16) NOT NULL,
  `idempotency_key` varchar(64) NOT NULL,
  `provider_order_id` varchar(64) DEFAULT NULL,
  `paid_at` datetime DEFAULT NULL,
  `fail_reason` varchar(255) DEFAULT NULL,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_social_payment_order_no` (`tenant_id`, `order_no`),
  UNIQUE KEY `uk_social_payment_order_idem` (`tenant_id`, `user_id`, `idempotency_key`),
  UNIQUE KEY `uk_social_payment_order_provider` (`tenant_id`, `provider`, `provider_order_id`),
  KEY `idx_social_payment_order_user` (`tenant_id`, `user_id`, `id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社交-Mock支付订单';

CREATE TABLE IF NOT EXISTS `social_mall_product` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `product_type` varchar(32) NOT NULL,
  `product_code` varchar(64) NOT NULL,
  `product_name` varchar(64) NOT NULL,
  `currency_type` varchar(16) NOT NULL,
  `price` bigint NOT NULL,
  `status` tinyint NOT NULL DEFAULT 1,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_social_mall_product_code` (`tenant_id`, `product_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社交-商城商品';

CREATE TABLE IF NOT EXISTS `social_mall_order` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `order_no` varchar(64) NOT NULL,
  `user_id` bigint NOT NULL,
  `product_id` bigint NOT NULL,
  `product_code` varchar(64) NOT NULL,
  `product_name` varchar(64) NOT NULL,
  `currency_type` varchar(16) NOT NULL,
  `amount` bigint NOT NULL,
  `quantity` int NOT NULL DEFAULT 1,
  `status` varchar(16) NOT NULL,
  `idempotency_key` varchar(64) NOT NULL,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_social_mall_order_no` (`tenant_id`, `order_no`),
  UNIQUE KEY `uk_social_mall_order_idem` (`tenant_id`, `user_id`, `idempotency_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社交-商城订单';

CREATE TABLE IF NOT EXISTS `social_user_asset` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `user_id` bigint NOT NULL,
  `asset_type` varchar(32) NOT NULL,
  `asset_code` varchar(64) NOT NULL,
  `asset_name` varchar(64) NOT NULL,
  `quantity` int NOT NULL DEFAULT 1,
  `expire_at` datetime DEFAULT NULL,
  `source_biz_type` varchar(32) DEFAULT NULL,
  `source_biz_id` varchar(64) DEFAULT NULL,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  KEY `idx_social_user_asset_user` (`tenant_id`, `user_id`, `id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社交-用户资产背包';

CREATE TABLE IF NOT EXISTS `social_relationship` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `user_id` bigint NOT NULL,
  `target_user_id` bigint NOT NULL,
  `followed` tinyint NOT NULL DEFAULT 0,
  `intimacy_score` bigint NOT NULL DEFAULT 0,
  `guard_status` varchar(16) NOT NULL DEFAULT 'NONE',
  `cp_status` varchar(16) NOT NULL DEFAULT 'NONE',
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_social_relationship_pair` (`tenant_id`, `user_id`, `target_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社交-关系链';

CREATE TABLE IF NOT EXISTS `social_activity_reward` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint NOT NULL DEFAULT 0,
  `user_id` bigint NOT NULL,
  `activity_type` varchar(32) NOT NULL,
  `reward_currency_type` varchar(16) NOT NULL,
  `reward_amount` bigint NOT NULL,
  `biz_id` varchar(64) DEFAULT NULL,
  `creator` varchar(64) DEFAULT '',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updater` varchar(64) DEFAULT '',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` bit(1) NOT NULL DEFAULT b'0',
  PRIMARY KEY (`id`),
  KEY `idx_social_activity_reward_user` (`tenant_id`, `user_id`, `id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社交-活动奖励记录';
