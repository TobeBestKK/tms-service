-- ============================================
-- TMS 微服务数据库初始化脚本
-- ============================================

CREATE DATABASE IF NOT EXISTS `tms` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `tms`;

-- -------------------------------------------
-- 基础数据表
-- -------------------------------------------

-- 用户表
CREATE TABLE IF NOT EXISTS `base_user` (
    `id`          int unsigned auto_increment comment '主键ID' primary key,
    `username`    varchar(50)                          not null comment '用户名',
    `password`    varchar(255)                         not null comment '密码（哈希值）',
    `tel`         varchar(20)                          null comment '联系电话',
    `email`       varchar(100)                         null comment '邮箱',
    `create_time` datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user` varchar(50)                          null comment '创建人',
    `modify_time` datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user` varchar(50)                          null comment '修改人',
    `is_delete`   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_username unique (username) comment '用户名唯一索引',
    constraint uk_email unique (email) comment '邮箱唯一索引'
) comment 'TMS用户表';

-- 角色表
CREATE TABLE IF NOT EXISTS `base_role` (
    `id`          int unsigned auto_increment comment '主键ID' primary key,
    `role_name`   varchar(50)                          not null comment '角色名称',
    `create_time` datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user` varchar(50)                          null comment '创建人',
    `modify_time` datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user` varchar(50)                          null comment '修改人',
    `is_delete`   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_role_name unique (role_name) comment '角色名称唯一索引'
) comment 'TMS角色表';

-- 用户角色关联表
CREATE TABLE IF NOT EXISTS `rel_user_role` (
    `id`          int unsigned auto_increment comment '主键ID' primary key,
    `user_id`     int unsigned                         not null comment '用户ID（关联用户表）',
    `role_id`     int unsigned                         not null comment '角色ID（关联角色表）',
    `create_time` datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user` varchar(50)                          null comment '创建人',
    `modify_time` datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user` varchar(50)                          null comment '修改人',
    `is_delete`   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_user_role unique (user_id, role_id) comment '用户-角色唯一组合索引'
) comment 'TMS用户角色关联表';

-- 司机表
CREATE TABLE IF NOT EXISTS `base_driver` (
    `id`                   int unsigned auto_increment comment '主键ID' primary key,
    `user_id`              int unsigned                         not null comment '关联用户ID（关联base_user表的id）',
    `name`                 varchar(50)                          not null comment '司机姓名',
    `sex`                  tinyint unsigned                     null comment '性别（0：未知，1：男，2：女）',
    `tel`                  varchar(20)                          null comment '联系电话',
    `birthday`             date                                 null comment '出生日期',
    `driving_license`      varchar(50)                          null comment '驾驶证号',
    `identification_card`  varchar(18)                          null comment '身份证号',
    `license_plate_number` varchar(20)                          null comment '车牌号',
    `create_time`          datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`          varchar(50)                          null comment '创建人',
    `modify_time`          datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`          varchar(50)                          null comment '修改人',
    `is_delete`            tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
) comment 'TMS司机表';

-- 站点表
CREATE TABLE IF NOT EXISTS `base_site` (
    `id`          int unsigned auto_increment comment '主键ID' primary key,
    `site_code`   varchar(50)                          not null comment '站点编码',
    `site_name`   varchar(100)                         not null comment '站点名称',
    `longitude`   decimal(10, 7)                       null comment '经度（单位：度）',
    `latitude`    decimal(10, 7)                       null comment '纬度（单位：度）',
    `province`    varchar(50)                          null comment '省',
    `city`        varchar(50)                          null comment '市',
    `district`    varchar(50)                          null comment '区/县',
    `address`     varchar(255)                         null comment '详细地址',
    `create_time` datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user` varchar(50)                          null comment '创建人',
    `modify_time` datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user` varchar(50)                          null comment '修改人',
    `is_delete`   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_site_code unique (site_code) comment '站点编码唯一索引'
) comment '站点表';

-- 站点人员关联表
CREATE TABLE IF NOT EXISTS `rel_site_staff` (
    `id`          int unsigned auto_increment comment '主键ID' primary key,
    `user_id`     int unsigned                         not null comment '用户ID（关联base_user表的id）',
    `site_id`     int unsigned                         not null comment '站点ID（关联base_site表的id）',
    `create_time` datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user` varchar(50)                          null comment '创建人',
    `modify_time` datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user` varchar(50)                          null comment '修改人',
    `is_delete`   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_user_site unique (user_id, site_id) comment '用户-站点唯一组合索引（防止重复关联）'
) comment 'TMS站点人员关联表';

-- 仓库表
CREATE TABLE IF NOT EXISTS `base_warehouse` (
    `id`             int unsigned auto_increment comment '主键ID' primary key,
    `warehouse_code` varchar(50)                          not null comment '仓库编码',
    `warehouse_name` varchar(100)                         not null comment '仓库名称',
    `province`       varchar(50)                          null comment '省',
    `city`           varchar(50)                          null comment '市',
    `district`       varchar(50)                          null comment '区/县',
    `address`        varchar(255)                         null comment '详细地址',
    `create_time`    datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`    varchar(50)                          null comment '创建人',
    `modify_time`    datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`    varchar(50)                          null comment '修改人',
    `is_delete`      tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_warehouse_code unique (warehouse_code) comment '仓库编码唯一索引'
) comment '仓库表';

-- 物料表
CREATE TABLE IF NOT EXISTS `base_material` (
    `id`            int unsigned auto_increment comment '主键ID' primary key,
    `erp_id`        varchar(50)                          not null comment 'ERP系统ID',
    `material_code` varchar(50)                          not null comment '物料编码',
    `material_name` varchar(100)                         not null comment '物料名称',
    `unit`          varchar(20)                          null comment '单位',
    `unit_price`    decimal(10, 2)                       null comment '单价',
    `manufacturer`  varchar(100)                         null comment '制造商',
    `weight`        decimal(10, 3)                       null comment '重量（单位：kg）',
    `create_time`   datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`   varchar(50)                          null comment '创建人',
    `modify_time`   datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`   varchar(50)                          null comment '修改人',
    `is_delete`     tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_material_code unique (material_code) comment '物料编码唯一索引',
    constraint idx_erp_id unique (erp_id) comment 'ERP ID普通索引'
) comment '物料表';

-- -------------------------------------------
-- 业务数据表
-- -------------------------------------------

-- 订单表
CREATE TABLE IF NOT EXISTS `tms_order` (
    `id`                int unsigned auto_increment comment '主键ID' primary key,
    `erp_id`            varchar(50)                          null comment 'ERP系统ID',
    `order_code`        varchar(50)                          not null comment '订单编码',
    `customer`          varchar(100)                         null comment '客户名称',
    `order_date`        date                                 null comment '订单日期',
    `order_status`      varchar(20)                          null comment '订单状态',
    `carrier_company`   varchar(100)                         null comment '承运公司',
    `delivery_date`     date                                 null comment '发货日期',
    `warehouse_code`    varchar(50)                          null comment '仓库编码',
    `delivery_province` varchar(50)                          null comment '收货省份',
    `delivery_city`     varchar(50)                          null comment '收货城市',
    `delivery_district` varchar(50)                          null comment '收货区/县',
    `delivery_address`  varchar(255)                         null comment '收货详细地址',
    `delivery_tel`      varchar(20)                          null comment '收货联系电话',
    `quantity`          int                                  null comment '数量',
    `create_time`       datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`       varchar(50)                          null comment '创建人',
    `modify_time`       datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`       varchar(50)                          null comment '修改人',
    `is_delete`         tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_order_code unique (order_code) comment '订单编码唯一索引'
) comment '订单表';

-- 订单明细表
CREATE TABLE IF NOT EXISTS `tms_order_item` (
    `id`            int unsigned auto_increment comment '主键ID' primary key,
    `erp_id`        varchar(50)                          null comment 'ERP系统ID',
    `order_code`    varchar(50)                          not null comment '订单编码',
    `material_code` varchar(50)                          not null comment '物料编码',
    `material_name` varchar(100)                         null comment '物料名称',
    `quantity`      int                                  null comment '数量',
    `unit`          varchar(20)                          null comment '单位',
    `unit_price`    decimal(10, 2)                       null comment '单价',
    `manufacturer`  varchar(100)                         null comment '制造商',
    `create_time`   datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`   varchar(50)                          null comment '创建人',
    `modify_time`   datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`   varchar(50)                          null comment '修改人',
    `is_delete`     tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
) comment '订单明细表';

-- 退货单表
CREATE TABLE IF NOT EXISTS `tms_return_order` (
    `id`                  bigint unsigned auto_increment comment '主键ID' primary key,
    `return_order_code`   varchar(50)                          not null comment '退货单编码',
    `original_order_id`   bigint unsigned                      null comment '原始订单ID（关联tms_order表的id）',
    `original_order_code` varchar(50)                          not null comment '原始订单编码',
    `return_source`       varchar(50)                          null comment '退货来源',
    `return_reason_type`  varchar(50)                          null comment '退货原因类型',
    `return_reason`       varchar(255)                         null comment '退货详细原因',
    `return_status`       varchar(20)                          null comment '退货单状态',
    `delivery_province`   varchar(50)                          null comment '收货省份',
    `delivery_city`       varchar(50)                          null comment '收货城市',
    `delivery_district`   varchar(50)                          null comment '收货区/县',
    `delivery_address`    varchar(255)                         null comment '收货详细地址',
    `quantity`            decimal(10, 2)                       null comment '退货数量',
    `create_time`         datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`         varchar(50)                          null comment '创建人',
    `modify_time`         datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`         varchar(50)                          null comment '修改人',
    `is_delete`           tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_return_order_code unique (return_order_code) comment '退货单编码唯一索引'
) comment 'TMS退货单表';

-- 退货单明细表
CREATE TABLE IF NOT EXISTS `tms_return_order_item` (
    `id`                   int unsigned auto_increment comment '主键ID' primary key,
    `return_order_id`      int unsigned                         not null comment '退货单ID（关联tms_return_order表的id）',
    `return_order_item_id` int unsigned                         null comment '原始订单明细ID',
    `material_code`        varchar(50)                          not null comment '物料编码',
    `material_name`        varchar(100)                         null comment '物料名称',
    `quantity`             decimal(10, 2)                       null comment '原始数量',
    `return_quantity`      decimal(10, 2)                       null comment '退货数量',
    `unit`                 varchar(20)                          null comment '单位',
    `unit_price`           decimal(10, 2)                       null comment '单价',
    `manufacturer`         varchar(100)                         null comment '制造商',
    `create_time`          datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`          varchar(50)                          null comment '创建人',
    `modify_time`          datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`          varchar(50)                          null comment '修改人',
    `is_delete`            tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
) comment 'TMS退货单明细表';

-- 物流操作记录表
CREATE TABLE IF NOT EXISTS `tms_logistics_record` (
    `id`                  int unsigned auto_increment comment '主键ID' primary key,
    `order_id`            int unsigned                         not null comment '订单ID（关联订单表）',
    `operator_username`   varchar(50)                          not null comment '操作人用户名',
    `operator_name`       varchar(50)                          not null comment '操作人姓名',
    `role_id`             int unsigned                         null comment '角色ID',
    `role_name`           varchar(50)                          null comment '角色名称',
    `operation_type`      tinyint(1)                           not null comment '操作类型',
    `operation_type_name` varchar(50)                          not null comment '操作类型名称',
    `longitude`           decimal(10, 7)                       null comment '经度（单位：度）',
    `latitude`            decimal(10, 7)                       null comment '纬度（单位：度）',
    `province`            varchar(50)                          null comment '省',
    `city`                varchar(50)                          null comment '市',
    `district`            varchar(50)                          null comment '区/县',
    `address`             varchar(255)                         null comment '详细地址',
    `create_time`         datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`         varchar(50)                          null comment '创建人',
    `modify_time`         datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`         varchar(50)                          null comment '修改人',
    `is_delete`           tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
) comment 'TMS物流操作记录表';

-- 司机配送订单分配表
CREATE TABLE IF NOT EXISTS `rel_driver_assigned_order` (
    `id`              int unsigned auto_increment comment '主键ID' primary key,
    `driver_id`       int unsigned                         not null comment '司机ID（关联司机表）',
    `order_number`    varchar(50)                          not null comment '订单号',
    `delivery_status` varchar(20)                          null comment '配送状态',
    `create_time`     datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`     varchar(50)                          null comment '创建人',
    `modify_time`     datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`     varchar(50)                          null comment '修改人',
    `is_delete`       tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
) comment 'TMS司机配送订单分配表';

-- 文件管理表
CREATE TABLE IF NOT EXISTS `base_file` (
    `id`                 int unsigned auto_increment comment '主键ID' primary key,
    `original_file_name` varchar(255)                         not null comment '原始文件名',
    `storage_file_name`  varchar(100)                         not null comment '存储文件名',
    `module_name`        varchar(50)                          null comment '模块名称',
    `module_primary_key` varchar(50)                          null comment '模块主键',
    `storage_prefix`     varchar(20)                          not null comment '存储前缀',
    `file_size`          int                                  not null comment '文件大小（字节）',
    `content_type`       varchar(50)                          not null comment '内容类型',
    `create_time`        datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    `create_user`        varchar(50)                          null comment '创建人',
    `modify_time`        datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    `modify_user`        varchar(50)                          null comment '修改人',
    `is_delete`          tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
) comment '文件管理表';
