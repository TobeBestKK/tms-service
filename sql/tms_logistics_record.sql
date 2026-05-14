-- TMS物流操作记录表
CREATE TABLE `tms_logistics_record` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_id` int DEFAULT NULL COMMENT '订单ID（关联订单表）',
  `operator_username` varchar(50) DEFAULT NULL COMMENT '操作人用户名',
  `operator_name` varchar(50) DEFAULT NULL COMMENT '操作人姓名',
  `role_id` bigint DEFAULT NULL COMMENT '角色ID',
  `role_name` varchar(50) DEFAULT NULL COMMENT '角色名称',
  `operation_type` int DEFAULT NULL COMMENT '操作类型',
  `operation_type_name` varchar(50) DEFAULT NULL COMMENT '操作类型名称',
  `longitude` decimal(10,7) DEFAULT NULL COMMENT '经度（单位：度）',
  `latitude` decimal(10,7) DEFAULT NULL COMMENT '纬度（单位：度）',
  `province` varchar(50) DEFAULT NULL COMMENT '省',
  `city` varchar(50) DEFAULT NULL COMMENT '市',
  `district` varchar(50) DEFAULT NULL COMMENT '区/县',
  `address` varchar(255) DEFAULT NULL COMMENT '详细地址',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user` varchar(50) DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) DEFAULT NULL COMMENT '更新人',
  `is_delete` tinyint(1) DEFAULT '0' COMMENT '逻辑删除标志（0: 未删除, 1: 已删除）',
  PRIMARY KEY (`id`),
  KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='TMS物流操作记录表';