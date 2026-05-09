package com.lk.tms.common.autoconfig;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "role")
public class RoleProperties {

    private final Driver driver = new Driver();

    public Driver getDriver() {
        return driver;
    }

    public static class Driver {
        private Long roleId = 2L;

        public Long getRoleId() {
            return roleId;
        }

        public void setRoleId(Long roleId) {
            this.roleId = roleId;
        }
    }
}
