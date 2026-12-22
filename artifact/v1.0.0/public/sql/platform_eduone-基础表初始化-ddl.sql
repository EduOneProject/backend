CREATE TABLE `association_value_entry`
(
    `id`                bigint       NOT NULL COMMENT '主键',
    `saga_id`           varchar(255) NOT NULL COMMENT 'Saga ID',
    `saga_type`         varchar(255) DEFAULT NULL COMMENT 'Saga类型',
    `association_key`   varchar(255) NOT NULL COMMENT '关联键',
    `association_value` varchar(255) DEFAULT NULL COMMENT '关联值',
    PRIMARY KEY (`id`),
    KEY `idx_saga_type_assoc_key_assoc_val` (`saga_type`, `association_key`, `association_value`),
    KEY `idx_saga_id_saga_type` (`saga_id`, `saga_type`)
) ENGINE = InnoDB COMMENT = 'Saga关联值条目';

CREATE TABLE `association_value_entry_seq`
(
    `next_val` bigint DEFAULT NULL COMMENT '下一个值'
) ENGINE = InnoDB COMMENT = 'Saga关联值条目序列';

CREATE TABLE `domain_event_entry`
(
    `global_index`         bigint       NOT NULL COMMENT '全局索引',
    `aggregate_identifier` varchar(255) NOT NULL COMMENT '聚合标识符',
    `sequence_number`      bigint       NOT NULL COMMENT '序列号',
    `type`                 varchar(255) DEFAULT NULL COMMENT '类型',
    `event_identifier`     varchar(255) NOT NULL COMMENT '事件标识符',
    `meta_data`            longtext COMMENT '元数据',
    `payload`              longtext     NOT NULL COMMENT '负载',
    `payload_revision`     varchar(255) DEFAULT NULL COMMENT '负载修订版本',
    `payload_type`         varchar(255) NOT NULL COMMENT '负载类型',
    `time_stamp`           varchar(255) NOT NULL COMMENT '时间戳',
    PRIMARY KEY (`global_index`),
    UNIQUE KEY `uk_aggregate_identifier_sequence_number` (`aggregate_identifier`, `sequence_number`),
    UNIQUE KEY `uk_event_identifier` (`event_identifier`)
) ENGINE = InnoDB COMMENT = '领域事件条目';

CREATE TABLE `domain_event_entry_seq`
(
    `next_val` bigint DEFAULT NULL COMMENT '下一个值'
) ENGINE = InnoDB COMMENT = '领域事件条目序列';

CREATE TABLE `dead_letter_entry`
(
    `dead_letter_id`       varchar(255) NOT NULL COMMENT '死信队列ID',
    `sequence_identifier`  varchar(255) NOT NULL COMMENT '序列标识符',
    `sequence_index`       bigint       NOT NULL COMMENT '序列索引',
    `aggregate_identifier` varchar(255)  DEFAULT NULL COMMENT '聚合标识符',
    `sequence_number`      bigint        DEFAULT NULL COMMENT '序列号',
    `type`                 varchar(255)  DEFAULT NULL COMMENT '类型',
    `event_identifier`     varchar(255) NOT NULL COMMENT '事件标识符',
    `message_type`         varchar(255) NOT NULL COMMENT '消息类型',
    `meta_data`            longtext COMMENT '元数据',
    `payload_type`         varchar(255) NOT NULL COMMENT '负载类型',
    `payload`              longtext     NOT NULL COMMENT '负载',
    `payload_revision`     varchar(255)  DEFAULT NULL COMMENT '负载修订版本',
    `time_stamp`           varchar(255) NOT NULL COMMENT '时间戳',
    `diagnostics`          longtext COMMENT '诊断数据（异常信息）',
    `cause_message`        varchar(1023) DEFAULT NULL COMMENT '异常原因消息',
    `cause_type`           varchar(255)  DEFAULT NULL COMMENT '异常原因类型',
    `enqueued_at`          datetime(6)  NOT NULL COMMENT '入队时间',
    `last_touched`         datetime(6)   DEFAULT NULL COMMENT '最后访问时间',
    `token`                longtext COMMENT '跟踪令牌（序列化）',
    `token_type`           varchar(255)  DEFAULT NULL COMMENT '跟踪令牌类型标识',
    `processing_group`     varchar(255) NOT NULL COMMENT '处理组',
    `processing_started`   datetime(6)   DEFAULT NULL COMMENT '处理开始时间',
    PRIMARY KEY (`dead_letter_id`),
    UNIQUE KEY `uk_processing_group_sequence_identifier_sequence_index` (`processing_group`, `sequence_identifier`, `sequence_index`),
    KEY `idx_processing_group` (`processing_group`),
    KEY `idx_processing_group_sequence_identifier` (`processing_group`, `sequence_identifier`)
) ENGINE = InnoDB COMMENT = '死信队列条目';

CREATE TABLE `saga_entry`
(
    `saga_id`         varchar(255) NOT NULL COMMENT 'Saga ID',
    `saga_type`       varchar(255) DEFAULT NULL COMMENT 'Saga类型',
    `serialized_saga` longtext COMMENT '序列化Saga',
    `revision`        varchar(255) DEFAULT NULL COMMENT '修订版本',
    PRIMARY KEY (`saga_id`)
) ENGINE = InnoDB COMMENT = 'Saga条目';

CREATE TABLE `snapshot_event_entry`
(
    `aggregate_identifier` varchar(255) NOT NULL COMMENT '聚合标识符',
    `sequence_number`      bigint       NOT NULL COMMENT '序列号',
    `type`                 varchar(255) NOT NULL COMMENT '类型',
    `event_identifier`     varchar(255) NOT NULL COMMENT '事件标识符',
    `meta_data`            longtext COMMENT '元数据',
    `payload`              longtext     NOT NULL COMMENT '负载',
    `payload_revision`     varchar(255) DEFAULT NULL COMMENT '负载修订版本',
    `payload_type`         varchar(255) NOT NULL COMMENT '负载类型',
    `time_stamp`           varchar(255) NOT NULL COMMENT '时间戳',
    PRIMARY KEY (`aggregate_identifier`, `sequence_number`, `type`),
    UNIQUE KEY `uk_event_identifier` (`event_identifier`)
) ENGINE = InnoDB COMMENT = '快照事件条目';

CREATE TABLE `token_entry`
(
    `processor_name` varchar(255) NOT NULL COMMENT '处理器名称',
    `segment`        int          NOT NULL COMMENT '分片编号',
    `token`          longtext COMMENT '跟踪令牌（序列化）',
    `token_type`     varchar(255) DEFAULT NULL COMMENT '跟踪令牌类型标识',
    `owner`          varchar(255) DEFAULT NULL COMMENT '所有者',
    `timestamp`      varchar(255) NOT NULL COMMENT '时间戳',
    PRIMARY KEY (`processor_name`, `segment`)
) ENGINE = InnoDB COMMENT = '跟踪令牌条目';

CREATE TABLE `bds_security_object`
(
    `id`             varchar(32) NOT NULL COMMENT '安全对象ID',
    `type`           int           DEFAULT NULL COMMENT '安全对象类型',
    `is_menu`        tinyint(1)    DEFAULT NULL COMMENT '是否是菜单',
    `name`           varchar(1024) DEFAULT NULL COMMENT '名称',
    `view_name`      varchar(1024) DEFAULT NULL COMMENT '显示名称',
    `url_content`    varchar(500)  DEFAULT NULL COMMENT 'URL内容',
    `desc`           varchar(300)  DEFAULT NULL COMMENT '描述',
    `ext`            text COMMENT '扩展信息',
    `parent_id`      varchar(32)   DEFAULT NULL COMMENT '父级对象',
    `sort`           int           DEFAULT NULL COMMENT '排序',
    `create_user_id` varchar(32)   DEFAULT NULL COMMENT '创建者用户ID',
    `create_time`    datetime(3)   DEFAULT NULL COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT ='安全对象表';

CREATE TABLE `bds_accessor_security_authorization`
(
    `id`             varchar(32) NOT NULL COMMENT '授权ID',
    `sot_id`         varchar(32) NOT NULL COMMENT '安全对象ID',
    `accessor_id`    varchar(32) NOT NULL COMMENT '访问者ID',
    `accessor_type`  int         NOT NULL COMMENT '访问者类型',
    `create_user_id` varchar(32) DEFAULT NULL COMMENT '授权人ID',
    `create_time`    datetime    DEFAULT NULL COMMENT '授权时间',
    `is_available`   tinyint(1)  DEFAULT NULL COMMENT '是否可用',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB COMMENT ='安全对象授权信息';

CREATE TABLE `dd_region_tree`
(
    `id`          varchar(32)  NOT NULL COMMENT '主键ID',
    `code`        varchar(10)           DEFAULT NULL COMMENT '地区编码',
    `parent_id`   varchar(32)           DEFAULT NULL COMMENT '上级ID，-1表示顶级地区',
    `parent_code` varchar(10)           DEFAULT NULL COMMENT '上级地区code',
    `level`       int                   DEFAULT NULL COMMENT '地区层级',
    `path`        varchar(50)           DEFAULT NULL COMMENT '地区编码路径',
    `name`        varchar(20)           DEFAULT NULL COMMENT '地区名称',
    `sort`        int                   DEFAULT NULL COMMENT '地区排序',
    `status`      varchar(100) NOT NULL DEFAULT '1' COMMENT '地区状态',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_code` (`code`) USING BTREE,
    KEY `idx_parent_code` (`parent_code`) USING BTREE,
    KEY `idx_parent_id` (`parent_id`)
) ENGINE = InnoDB COMMENT ='地区树';

CREATE TABLE `dd_business_data_dictionary`
(
    `id`             varchar(32) NOT NULL COMMENT '字典ID',
    `type`           varchar(128) DEFAULT NULL COMMENT '字典类型',
    `code`           varchar(255) DEFAULT NULL COMMENT '字典编码',
    `name`           varchar(255) DEFAULT NULL COMMENT '字典名称',
    `parent_id`      varchar(32)  DEFAULT NULL COMMENT '上级字典ID',
    `status`         varchar(100) DEFAULT NULL COMMENT '字典状态',
    `sort`           int          DEFAULT NULL COMMENT '排序',
    `update_user_id` varchar(32)  DEFAULT NULL COMMENT '更新人',
    `update_time`    datetime(3)  DEFAULT NULL COMMENT '更新时间',
    `create_user_id` varchar(32)  DEFAULT NULL COMMENT '创建人',
    `create_time`    datetime(3)  DEFAULT NULL COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_type` (`type`, `sort`) USING BTREE,
    KEY `idx_code` (`type`, `code`) USING BTREE
) ENGINE = InnoDB COMMENT ='字典-业务数据字典';

CREATE TABLE `dd_business_data_dictionary_type`
(
    `type`           varchar(128) NOT NULL COMMENT '字典类型',
    `name`           varchar(255) DEFAULT NULL COMMENT '字典名称',
    `desc`           varchar(500) DEFAULT NULL COMMENT '字典说明',
    `update_user_id` varchar(32)  DEFAULT NULL COMMENT '更新人',
    `update_time`    datetime(3)  DEFAULT NULL COMMENT '更新时间',
    `create_user_id` varchar(32)  DEFAULT NULL COMMENT '创建人',
    `create_time`    datetime(3)  DEFAULT NULL COMMENT '创建时间',
    PRIMARY KEY (`type`) USING BTREE
) ENGINE = InnoDB COMMENT ='字典类型';

CREATE TABLE `dd_dictionary_across_type_mapper`
(
    `id`         varchar(32)  NOT NULL COMMENT '字典ID',
    `master_id`  varchar(32)  NOT NULL COMMENT '主字典ID',
    `slave_type` varchar(128) NOT NULL COMMENT '从字典类型',
    `slave_id`   varchar(32)  NOT NULL COMMENT '从字典ID',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_type` (`master_id`, `slave_type`) USING BTREE
) ENGINE = InnoDB COMMENT ='跨类别字典关系表';

CREATE TABLE `bds_person`
(
    `id`             varchar(32) NOT NULL COMMENT '人员ID',
    `person_no`      varchar(64)  DEFAULT NULL COMMENT '人员编号',
    `real_name`      varchar(64)  DEFAULT NULL COMMENT '真实姓名',
    `nick_name`      varchar(64)  DEFAULT NULL COMMENT '昵称',
    `id_card_type`   varchar(100) DEFAULT NULL COMMENT '证件类型',
    `id_card`        varchar(255) DEFAULT NULL COMMENT '证件号',
    `gender`         varchar(100) DEFAULT NULL COMMENT '性别',
    `phone_number`   varchar(20)  DEFAULT NULL COMMENT '手机号',
    `email`          varchar(128) DEFAULT NULL COMMENT '邮箱',
    `remark`         varchar(255) DEFAULT NULL COMMENT '备注',
    `create_user_id` varchar(32)  DEFAULT NULL COMMENT '创建人',
    `create_time`    datetime(3)  DEFAULT NULL COMMENT '创建时间',
    `update_user_id` varchar(32)  DEFAULT NULL COMMENT '更新人',
    `update_time`    datetime(3)  DEFAULT NULL COMMENT '更新时间',
    `is_deleted`     tinyint      DEFAULT '0' COMMENT '逻辑删除标识',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB COMMENT ='人员信息表';

CREATE TABLE `bds_user`
(
    `id`              varchar(32) NOT NULL COMMENT '用户ID',
    `user_no`         varchar(64)  DEFAULT NULL COMMENT '用户编号',
    `person_id`       varchar(32)  DEFAULT NULL COMMENT '关联人员ID',
    `user_name`       varchar(64)  DEFAULT NULL COMMENT '用户名',
    `avatar`          varchar(255) DEFAULT NULL COMMENT '头像',
    `status`          varchar(100) DEFAULT NULL COMMENT '状态',
    `last_login_time` datetime(3)  DEFAULT NULL COMMENT '最后登录时间',
    `last_login_ip`   varchar(64)  DEFAULT NULL COMMENT '最后登录IP',
    `create_user_id`  varchar(32)  DEFAULT NULL COMMENT '创建人',
    `create_time`     datetime(3)  DEFAULT NULL COMMENT '创建时间',
    `update_user_id`  varchar(32)  DEFAULT NULL COMMENT '更新人',
    `update_time`     datetime(3)  DEFAULT NULL COMMENT '更新时间',
    `is_deleted`      tinyint      DEFAULT '0' COMMENT '逻辑删除标识',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB COMMENT ='用户表';

CREATE TABLE `bds_account`
(
    `id`             varchar(32) NOT NULL COMMENT '账号ID',
    `user_id`        varchar(32)  DEFAULT NULL COMMENT '关联用户ID',
    `channel`        varchar(32)  DEFAULT NULL COMMENT '注册渠道',
    `status`         varchar(32)  DEFAULT NULL COMMENT '状态',
    `expire_time`    datetime(3)  DEFAULT NULL COMMENT '账号过期时间',
    `lock_time`      datetime(3)  DEFAULT NULL COMMENT '锁定时间',
    `lock_reason`    varchar(255) DEFAULT NULL COMMENT '锁定原因',
    `create_user_id` varchar(32)  DEFAULT NULL COMMENT '创建人',
    `create_time`    datetime(3)  DEFAULT NULL COMMENT '创建时间',
    `update_user_id` varchar(32)  DEFAULT NULL COMMENT '更新人',
    `update_time`    datetime(3)  DEFAULT NULL COMMENT '更新时间',
    `is_deleted`     tinyint      DEFAULT '0' COMMENT '逻辑删除标识',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB COMMENT ='账号信息表';

CREATE TABLE `bds_role`
(
    `id`             varchar(32) NOT NULL COMMENT '角色ID',
    `role_code`      varchar(64)  DEFAULT NULL COMMENT '角色编码',
    `role_name`      varchar(64)  DEFAULT NULL COMMENT '角色名称',
    `role_type`      varchar(32)  DEFAULT NULL COMMENT '角色类型',
    `data_scope`     varchar(32)  DEFAULT NULL COMMENT '数据范围',
    `sort`           int          DEFAULT NULL COMMENT '排序',
    `status`         varchar(32)  DEFAULT NULL COMMENT '状态',
    `description`    varchar(255) DEFAULT NULL COMMENT '描述',
    `create_user_id` varchar(32)  DEFAULT NULL COMMENT '创建人',
    `create_time`    datetime(3)  DEFAULT NULL COMMENT '创建时间',
    `update_user_id` varchar(32)  DEFAULT NULL COMMENT '更新人',
    `update_time`    datetime(3)  DEFAULT NULL COMMENT '更新时间',
    `is_deleted`     tinyint      DEFAULT '0' COMMENT '逻辑删除标识',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB COMMENT ='角色表';

CREATE TABLE `bds_account_role`
(
    `id`          varchar(32) NOT NULL COMMENT '主键',
    `account_id`  varchar(32)  DEFAULT NULL COMMENT '账号ID',
    `role_id`     varchar(32)  DEFAULT NULL COMMENT '角色ID',
    `grant_by`    varchar(32)  DEFAULT NULL COMMENT '授权人',
    `grant_time`  datetime(3)  DEFAULT NULL COMMENT '授权时间',
    `expire_time` datetime(3)  DEFAULT NULL COMMENT '授权过期时间',
    `status`      varchar(100) DEFAULT NULL COMMENT '状态',
    `create_time` datetime(3)  DEFAULT NULL COMMENT '创建时间',
    `update_time` datetime(3)  DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB COMMENT ='账号角色关联表';

CREATE TABLE `bds_user_auth`
(
    `id`             varchar(32) NOT NULL COMMENT '主键',
    `user_id`        varchar(32)  DEFAULT NULL COMMENT '用户ID',
    `auth_type`      varchar(32)  DEFAULT NULL COMMENT '认证类型',
    `auth_key`       varchar(128) DEFAULT NULL COMMENT '认证标识',
    `auth_key_type`  varchar(100) DEFAULT NULL COMMENT '认证标识类型',
    `auth_secret`    varchar(255) DEFAULT NULL COMMENT '认证凭据',
    `last_auth_time` datetime(3)  DEFAULT NULL COMMENT '最后认证时间',
    `last_auth_ip`   varchar(64)  DEFAULT NULL COMMENT '最后认证IP',
    `status`         varchar(100) DEFAULT NULL COMMENT '状态',
    `expire_time`    datetime(3)  DEFAULT NULL COMMENT '凭据过期时间',
    `create_time`    datetime(3)  DEFAULT NULL COMMENT '创建时间',
    `update_time`    datetime(3)  DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB COMMENT ='用户认证信息表';

CREATE TABLE `bds_auth_refresh_tokens`
(
    `id`           varchar(32) NOT NULL COMMENT '主键',
    `token_hash`   varchar(64)  DEFAULT NULL COMMENT 'RefreshToken的SHA-256哈希',
    `session_id`   varchar(36)  DEFAULT NULL COMMENT '所属会话ID',
    `account_id`   varchar(32)  DEFAULT NULL COMMENT '所属账号ID',
    `user_id`      varchar(32)  DEFAULT NULL COMMENT '所属用户 ID',
    `expires_time` datetime(3)  DEFAULT NULL COMMENT '过期时间',
    `used`         tinyint      DEFAULT '0' COMMENT '是否已被轮换使用',
    `used_time`    datetime(3)  DEFAULT NULL COMMENT '被轮换使用的时间',
    `created_time` datetime(3)  DEFAULT NULL COMMENT '创建时间',
    `revoked`      tinyint      DEFAULT NULL COMMENT '是否已撤销',
    `revoked_time` datetime(3)  DEFAULT NULL COMMENT '撤销时间',
    `replaced_by`  varchar(64)  DEFAULT NULL COMMENT '轮换后的新Token哈希，用于追踪Token家族',
    `device_id`    varchar(128) DEFAULT NULL COMMENT '设备标识',
    `user_agent`   varchar(512) DEFAULT NULL COMMENT '客户端 UA',
    `ip_address`   varchar(45)  DEFAULT NULL COMMENT '客户端 IP',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `idx_unique_token_hash` (`token_hash`) USING BTREE,
    KEY `idx_user_id` (`user_id`) USING BTREE,
    KEY `idx_token_hash` (`token_hash`) USING BTREE
) ENGINE = InnoDB COMMENT ='刷新令牌记录表';

CREATE TABLE `bds_user_session`
(
    `sid`              varchar(36) NOT NULL COMMENT '会话ID',
    `user_id`          varchar(32) NOT NULL COMMENT '用户ID',
    `device_id`        varchar(128) DEFAULT NULL COMMENT '设备指纹',
    `device_info`      varchar(255) DEFAULT NULL COMMENT '设备信息',
    `login_ip`         varchar(64)  DEFAULT NULL COMMENT '登录IP',
    `last_active_ip`   varchar(64)  DEFAULT NULL COMMENT '最后活跃IP',
    `status`           varchar(100) DEFAULT '1' COMMENT '会话状态',
    `last_active_time` datetime(3)  DEFAULT NULL COMMENT '最后活跃时间',
    `logout_time`      datetime(3)  DEFAULT NULL COMMENT '登出时间',
    `logout_reason`    varchar(32)  DEFAULT NULL COMMENT '登出原因',
    `created_time`     datetime(3)  DEFAULT CURRENT_TIMESTAMP(3) COMMENT '创建时间',
    `updated_time`     datetime(3)  DEFAULT CURRENT_TIMESTAMP(3) ON UPDATE CURRENT_TIMESTAMP(3) COMMENT '更新时间',
    PRIMARY KEY (`sid`) USING BTREE,
    KEY `idx_user_status` (`user_id`, `status`) USING BTREE
) ENGINE = InnoDB COMMENT ='用户会话表';