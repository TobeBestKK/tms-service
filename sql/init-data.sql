-- ============================================
-- TMS 微服务初始数据脚本
-- ============================================

USE `tms`;

-- 初始化角色
INSERT INTO `base_role` (`id`, `role_name`, `create_user`) VALUES
(1, '管理员', 'system'),
(2, '司机', 'system')
ON DUPLICATE KEY UPDATE `role_name` = VALUES(`role_name`);

-- 初始化管理员账号（密码: admin123，BCrypt 加密）
INSERT INTO `base_user` (`id`, `username`, `password`, `tel`, `email`, `create_user`) VALUES
(1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '13800000000', 'admin@tms.com', 'system')
ON DUPLICATE KEY UPDATE `username` = VALUES(`username`);

-- 管理员绑定角色
INSERT INTO `rel_user_role` (`user_id`, `role_id`, `create_user`) VALUES
(1, 1, 'system')
ON DUPLICATE KEY UPDATE `user_id` = VALUES(`user_id`);

-- 初始化仓库
INSERT INTO `base_warehouse` (`id`, `warehouse_code`, `warehouse_name`, `province`, `city`, `district`, `address`, `create_user`) VALUES
(1, 'WH001', '深圳主仓库', '广东', '深圳', '南山区', '科技园1号', 'system'),
(2, 'WH002', '广州分仓库', '广东', '广州', '天河区', '天河路385号', 'system')
ON DUPLICATE KEY UPDATE `warehouse_name` = VALUES(`warehouse_name`);
