package com.lk.tms.auth;

import com.lk.tms.user.entity.User;
import com.lk.tms.user.service.UserService;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TmsUserDetailService implements UserDetailsService {

    private final UserService userService;

    public TmsUserDetailService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where("username = ?", username)
                .and("is_delete = ?", Boolean.FALSE);

        List<User> users = userService.list(queryWrapper);

        if (users == null || users.isEmpty()) {
            throw new UsernameNotFoundException("账号不存在");
        }

        User user = users.get(0);

        return TmsUserDetails.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roleIds(List.of())
                .build();
    }
}
