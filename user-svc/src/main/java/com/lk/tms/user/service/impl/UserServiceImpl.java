package com.lk.tms.user.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.lk.tms.user.entity.User;
import com.lk.tms.user.mapper.UserMapper;
import com.lk.tms.user.pojo.dto.LoginDTO;
import com.lk.tms.user.pojo.dto.UserBindingDTO;
import com.lk.tms.user.pojo.dto.UserQueryDTO;
import com.lk.tms.user.pojo.dto.UserRegisterDTO;
import com.lk.tms.user.pojo.vo.UserVO;
import com.lk.tms.user.service.UserRoleService;
import com.lk.tms.user.service.UserService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static com.lk.tms.user.entity.table.UserTableDef.USER;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    private static final long EXPIRATION = 24 * 60 * 60 * 60 * 1000L;
    private static final SecretKey KEY = Keys.hmacShaKeyFor("2PyFrP6LhbysD267ycBeqFQVMH8K2EvS".getBytes(StandardCharsets.UTF_8));

    private final PasswordEncoder passwordEncoder;
    private final UserRoleService userRoleService;

    public UserServiceImpl(PasswordEncoder passwordEncoder, UserRoleService userRoleService) {
        this.passwordEncoder = passwordEncoder;
        this.userRoleService = userRoleService;
    }

    @Override
    public Page<UserVO> page(UserQueryDTO dto) {
        QueryWrapper wrapper = new QueryWrapper();
        wrapper.and(USER.USERNAME.like(dto.getUsername(), StringUtils::hasText));
        return mapper.paginateAs(Page.of(dto.getPageNumber(), dto.getPageSize()), wrapper, UserVO.class);
    }

    @Override
    public Integer register(UserRegisterDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        save(user);
        return user.getId();
    }

    @Override
    public void bind(UserBindingDTO dto) {
        User user = getById(dto.getUserId());
        Assert.notNull(user, "用户ID不存在");
        user.setTel(dto.getTel());
        user.setEmail(dto.getEmail());
        List<User> exists = list(QueryWrapper.create().and(USER.TEL.eq(dto.getTel()).or(USER.EMAIL.eq(dto.getEmail()))));
        Assert.state(CollectionUtils.isEmpty(exists), "手机号或邮箱号已被绑定");
        updateById(user);
    }

    @Override
    public String login(LoginDTO dto) {
        List<User> users = list(QueryWrapper.create().and(USER.USERNAME.eq(dto.getUsername())));
        Assert.notEmpty(users, "账号或密码错误");
        User user = users.get(0);
        Assert.isTrue(passwordEncoder.matches(dto.getPassword(), user.getPassword()), "账号或密码错误");
        List<Integer> roleIds = userRoleService.idsByUserId(user.getId());
        return Jwts.builder()
                .signWith(KEY)
                .subject(user.getUsername())
                .claim("id", user.getId())
                .claim("roleIdList", roleIdString(roleIds))
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .compact();
    }

    private String roleIdString(List<Integer> roleIds) {
        if (CollectionUtils.isEmpty(roleIds)) {
            return "";
        }
        return roleIds.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }
}
