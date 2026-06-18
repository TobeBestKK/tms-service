package com.lk.tms.user.service;

import com.mybatisflex.core.service.IService;
import com.lk.tms.user.entity.UserRole;
import com.lk.tms.user.pojo.dto.RoleBindingDTO;

import java.util.List;

public interface UserRoleService extends IService<UserRole> {

    List<UserRole> listByUserId(Integer userId);

    List<Integer> idsByUserId(Integer userId);

    void bind(RoleBindingDTO dto);
}
