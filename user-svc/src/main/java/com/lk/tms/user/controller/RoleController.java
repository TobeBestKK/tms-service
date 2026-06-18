package com.lk.tms.user.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.common.UserContext;
import com.lk.tms.common.UserContextHolder;
import com.lk.tms.user.config.RoleProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/v1/role")
public class RoleController {
    private final RoleProperties roleProperties;

    public RoleController(RoleProperties roleProperties) {
        this.roleProperties = roleProperties;
    }

    @GetMapping
    public ApiResponse<List<RoleProperties.RoleData>> list() {
        UserContext context = UserContextHolder.get();
        log.info("userId:{}, username:{}, roleIds:{}", context.getUserId(), context.getUsername(), context.getRoleIds());
        return ApiResponse.ok(List.of(roleProperties.getAdmin(), roleProperties.getDriver()));
    }
}
