package com.lk.tms.user.service;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;
import com.lk.tms.user.entity.User;
import com.lk.tms.user.pojo.dto.LoginDTO;
import com.lk.tms.user.pojo.dto.UserBindingDTO;
import com.lk.tms.user.pojo.dto.UserQueryDTO;
import com.lk.tms.user.pojo.dto.UserRegisterDTO;
import com.lk.tms.user.pojo.vo.UserVO;

public interface UserService extends IService<User> {

    Page<UserVO> page(UserQueryDTO dto);

    Integer register(UserRegisterDTO dto);

    void bind(UserBindingDTO dto);

    String login(LoginDTO dto);
}
