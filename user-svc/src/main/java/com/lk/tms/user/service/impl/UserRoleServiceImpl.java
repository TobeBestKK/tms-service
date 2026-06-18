package com.lk.tms.user.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.lk.tms.user.entity.UserRole;
import com.lk.tms.user.entity.table.UserRoleTableDef;
import com.lk.tms.user.mapper.UserRoleMapper;
import com.lk.tms.user.pojo.dto.RoleBindingDTO;
import com.lk.tms.user.service.UserRoleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements UserRoleService {

    @Override
    public List<UserRole> listByUserId(Integer userId) {
        return list(QueryWrapper.create().and(UserRoleTableDef.USER_ROLE.USER_ID.eq(userId)));
    }

    @Override
    public List<Integer> idsByUserId(Integer userId) {
        return listByUserId(userId).stream().map(e -> e.getRoleId().intValue()).toList();
    }

    @Override
    public void bind(RoleBindingDTO dto) {
        List<UserRole> list = dto.getRoleIds().stream()
                .map(e -> new UserRole(dto.getUserId().longValue(), e.longValue()))
                .toList();
        saveBatch(list);
    }
}
