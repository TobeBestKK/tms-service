package com.lk.tms.user.service;

import com.lk.tms.user.entity.User;
import com.lk.tms.user.pojo.dto.UserBindingDTO;
import com.lk.tms.user.pojo.dto.UserQueryDTO;
import com.lk.tms.user.pojo.dto.UserRegisterDTO;
import com.lk.tms.user.pojo.vo.UserVO;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;

public interface UserService extends IService<User> {

    Page<UserVO> page(UserQueryDTO dto);

    Integer register(UserRegisterDTO dto);

    UserVO detail(Integer id);

    boolean updateUser(Integer id, UserRegisterDTO dto);

    boolean deleteUser(Integer id);

    boolean bindContact(UserBindingDTO dto);
}