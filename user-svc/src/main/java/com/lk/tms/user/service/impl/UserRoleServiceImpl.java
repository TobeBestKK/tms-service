package com.lk.tms.user.service.impl;

import com.lk.tms.user.entity.UserRole;
import com.lk.tms.user.mapper.UserRoleMapper;
import com.lk.tms.user.service.UserRoleService;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * TMS用户角色关联表 服务层实现。
 *
 * @author lk
 * @since 2026-03-19
 */
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements UserRoleService {

}