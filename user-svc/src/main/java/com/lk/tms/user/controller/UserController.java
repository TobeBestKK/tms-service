package com.lk.tms.user.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.user.pojo.dto.UserBindingDTO;
import com.lk.tms.user.pojo.dto.UserQueryDTO;
import com.lk.tms.user.pojo.dto.UserRegisterDTO;
import com.lk.tms.user.pojo.vo.UserVO;
import com.lk.tms.user.service.UserService;
import com.mybatisflex.core.paginate.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "用户管理")
@RestController
@RequestMapping("/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "分页查询用户", description = "支持按用户名模糊查询")
    @GetMapping("/page")
    public ApiResponse<Page<UserVO>> page(@Valid UserQueryDTO dto) {
        return ApiResponse.ok(userService.page(dto));
    }

    @Operation(summary = "查询用户详情")
    @GetMapping("/{id}")
    public ApiResponse<UserVO> detail(@PathVariable Integer id) {
        return ApiResponse.ok(userService.detail(id));
    }

    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public ApiResponse<Integer> register(@Valid @RequestBody UserRegisterDTO dto) {
        return ApiResponse.ok(userService.register(dto));
    }

    @Operation(summary = "更新用户")
    @PutMapping("/{id}")
    public ApiResponse<Boolean> update(@PathVariable Integer id, @Valid @RequestBody UserRegisterDTO dto) {
        return ApiResponse.ok(userService.updateUser(id, dto));
    }

    @Operation(summary = "删除用户（逻辑删除）")
    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> delete(@PathVariable Integer id) {
        return ApiResponse.ok(userService.deleteUser(id));
    }

    @Operation(summary = "绑定手机号和邮箱")
    @PutMapping("/binding")
    public ApiResponse<Boolean> bindContact(@Valid @RequestBody UserBindingDTO dto) {
        return ApiResponse.ok(userService.bindContact(dto));
    }
}