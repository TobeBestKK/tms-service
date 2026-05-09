package com.lk.tms.user.service.impl;

import com.lk.tms.user.entity.User;
import com.lk.tms.user.mapper.UserMapper;
import com.lk.tms.user.pojo.dto.UserBindingDTO;
import com.lk.tms.user.pojo.dto.UserQueryDTO;
import com.lk.tms.user.pojo.dto.UserRegisterDTO;
import com.lk.tms.user.pojo.vo.UserVO;
import com.lk.tms.user.service.UserService;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Page<UserVO> page(UserQueryDTO dto) {
        int pageNumber = 1;
        int pageSize = 10;

        QueryWrapper queryWrapper = QueryWrapper.create()
                .where("is_delete = ?", Boolean.FALSE);

        if (dto != null) {
            if (dto.getPageNumber() > 0) {
                pageNumber = dto.getPageNumber();
            }
            if (dto.getPageSize() > 0) {
                pageSize = dto.getPageSize();
            }
            if (StringUtils.hasText(dto.getUsername())) {
                queryWrapper.and("username like ?", "%" + dto.getUsername().trim() + "%");
            }
        }

        return mapper.paginateAs(Page.of(pageNumber, pageSize), queryWrapper, UserVO.class);
    }

    @Override
    public Integer register(UserRegisterDTO dto) {
        Objects.requireNonNull(dto, "注册参数不能为空");

        String username = normalizeUsername(dto.getUsername());
        String password = requirePassword(dto.getPassword());
        ensureUsernameUnique(username, null);

        LocalDateTime now = LocalDateTime.now();
        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .createTime(now)
                .modifyTime(now)
                .createUser(username)
                .modifyUser(username)
                .isDelete(Boolean.FALSE)
                .build();

        boolean saved = this.save(user);
        if (!saved || user.getId() == null) {
            throw new IllegalStateException("注册失败");
        }

        return user.getId();
    }

    @Override
    public UserVO detail(Integer id) {
        User user = mustGetActiveUser(id);

        return toVO(user);
    }

    @Override
    public boolean updateUser(Integer id, UserRegisterDTO dto) {
        Objects.requireNonNull(dto, "更新参数不能为空");

        User existed = mustGetActiveUser(id);
        String username = normalizeUsername(dto.getUsername());
        String password = requirePassword(dto.getPassword());

        if (!username.equals(existed.getUsername())) {
            ensureUsernameUnique(username, id);
        }

        User update = new User();
        update.setId(id);
        update.setUsername(username);
        update.setPassword(passwordEncoder.encode(password));
        update.setModifyTime(LocalDateTime.now());
        update.setModifyUser(username);

        return this.updateById(update);
    }

    @Override
    public boolean deleteUser(Integer id) {
        validateUserId(id);
        mustGetActiveUser(id);

        return this.removeById(id);
    }

    @Override
    public boolean bindContact(UserBindingDTO dto) {
        Objects.requireNonNull(dto, "绑定参数不能为空");

        Integer userId = dto.getUserId();
        validateUserId(userId);

        String tel = dto.getTel() == null ? null : dto.getTel().trim();
        String email = dto.getEmail() == null ? null : dto.getEmail().trim();

        User existed = mustGetActiveUser(userId);

        long telCount = this.count(QueryWrapper.create()
                .where("tel = ?", tel)
                .and("is_delete = ?", Boolean.FALSE)
                .and("id <> ?", userId));
        if (telCount > 0) {
            throw new IllegalArgumentException("手机号已被绑定");
        }

        long emailCount = this.count(QueryWrapper.create()
                .where("email = ?", email)
                .and("is_delete = ?", Boolean.FALSE)
                .and("id <> ?", userId));
        if (emailCount > 0) {
            throw new IllegalArgumentException("邮箱已被绑定");
        }

        User update = new User();
        update.setId(userId);
        update.setTel(tel);
        update.setEmail(email);
        update.setModifyTime(LocalDateTime.now());
        update.setModifyUser(existed.getUsername());

        return this.updateById(update);
    }

    private UserVO toVO(User user) {
        UserVO vo = new UserVO();
        vo.setUsername(user.getUsername());
        vo.setPassword(user.getPassword());
        vo.setTel(user.getTel());
        vo.setEmail(user.getEmail());
        return vo;
    }

    private void validateUserId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("用户ID不合法");
        }
    }

    private User mustGetActiveUser(Integer id) {
        validateUserId(id);
        User user = this.getById(id);
        if (user == null || Boolean.TRUE.equals(user.getIsDelete())) {
            throw new IllegalArgumentException("用户不存在");
        }
        return user;
    }

    private String normalizeUsername(String rawUsername) {
        String username = rawUsername == null ? null : rawUsername.trim();
        if (!StringUtils.hasText(username)) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        return username;
    }

    private String requirePassword(String password) {
        if (!StringUtils.hasText(password)) {
            throw new IllegalArgumentException("密码不能为空");
        }
        return password;
    }

    private void ensureUsernameUnique(String username, Integer excludeId) {
        QueryWrapper query = QueryWrapper.create()
                .where("username = ?", username)
                .and("is_delete = ?", Boolean.FALSE);

        if (excludeId != null) {
            query.and("id <> ?", excludeId);
        }

        long count = this.count(query);
        if (count > 0) {
            throw new IllegalArgumentException("用户名已存在");
        }
    }
}