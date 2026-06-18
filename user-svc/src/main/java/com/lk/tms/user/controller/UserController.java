package com.lk.tms.user.controller;

import com.mybatisflex.core.paginate.Page;
import com.xxl.job.core.handler.annotation.XxlJob;
import com.lk.tms.common.ApiResponse;
import com.lk.tms.user.entity.UserRole;
import com.lk.tms.user.pojo.dto.*;
import com.lk.tms.user.pojo.vo.UserVO;
import com.lk.tms.user.service.UserRoleService;
import com.lk.tms.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequestMapping("/v1/user")
@RestController
@Tag(name = "用户相关接口")
public class UserController {
    private final UserService userService;
    private final UserRoleService userRoleService;

    public UserController(UserService userService, UserRoleService userRoleService) {
        this.userService = userService;
        this.userRoleService = userRoleService;
    }

    @PostMapping("/page")
    @Operation(summary = "分页查询接口")
    public ApiResponse<Page<UserVO>> page(@RequestBody UserQueryDTO dto) {
        return ApiResponse.ok(userService.page(dto));
    }

    @PostMapping("/register")
    @Operation(summary = "注册接口")
    public ApiResponse<Integer> register(@RequestBody UserRegisterDTO dto) {
        return ApiResponse.ok(userService.register(dto));
    }

    @DeleteMapping
    @Operation(summary = "删除用户信息")
    public ApiResponse<Void> delete(@RequestParam("id") Integer id) {
        userService.removeById(id);
        return ApiResponse.ok();
    }

    @PutMapping("/binding")
    @Operation(summary = "绑定手机号和邮箱号")
    public ApiResponse<Void> bind(@Valid @RequestBody UserBindingDTO dto) {
        userService.bind(dto);
        return ApiResponse.ok();
    }

    @PostMapping("/role")
    @Operation(summary = "绑定账号角色")
    public ApiResponse<Void> bindRole(@RequestBody RoleBindingDTO dto) {
        userRoleService.bind(dto);
        return ApiResponse.ok();
    }

    @PostMapping("/login")
    public ApiResponse<String> login(@RequestBody LoginDTO dto) {
        return ApiResponse.ok(userService.login(dto));
    }

    @XxlJob("saveUserRole")
    public void saveUserRole() {
        UserRole userRole = new UserRole();
        userRole.setRoleId(1L);
        userRole.setUserId(1L);
        userRoleService.save(userRole);
        log.info("新增了一条记录");
    }
}
