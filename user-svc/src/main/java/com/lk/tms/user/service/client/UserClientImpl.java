package com.lk.tms.user.service.client;

import com.lk.tms.user.client.UserClient;
import com.lk.tms.user.entity.User;
import com.lk.tms.user.mapper.UserMapper;
import com.mybatisflex.core.query.QueryWrapper;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 用户客户端实现，提供用户相关的 Dubbo 服务。
 */
@DubboService
public class UserClientImpl implements UserClient {
    private final UserMapper userMapper;

    public UserClientImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public UserBasicInfo getUserByUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username must not be null or blank");
        }
        QueryWrapper wrapper = QueryWrapper.create()
                .from(User.class)
                .where("username = ?", username)
                .and("is_delete = ?", false);
        User user = userMapper.selectOneByQuery(wrapper);
        if (user == null) {
            return null;
        }

        UserBasicInfo info = new UserBasicInfo();
        info.setId(user.getId());
        info.setUsername(user.getUsername());
        info.setTel(user.getTel());
        info.setEmail(user.getEmail());
        return info;
    }
}
