package com.lk.tms.common;

import lombok.Getter;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;

@Getter
public class UserContext {
    private final Integer userId;

    private final String username;

    private final List<Integer> roleIds;

    private UserContext(List<Integer> roleIds, Integer userId, String username) {
        this.roleIds = roleIds;
        this.userId = userId;
        this.username = username;
    }

    private UserContext(Builder builder) {
        this(builder.roleIds, builder.userId, builder.username);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UserContext empty() {
        return new UserContext(null, null, null);
    }


    public static final class Builder {
        private List<Integer> roleIds;
        private Integer userId;
        private String username;

        private Builder() {
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder roleIds(String roleIds) {
            if (StringUtils.hasText(roleIds)) {
                this.roleIds = Arrays.stream(roleIds.split(",")).map(Integer::parseInt).toList();
            }
            return this;
        }

        public Builder userId(Integer userId) {
            this.userId = userId;
            return this;
        }

        public Builder userId(String userId) {
            if (StringUtils.hasText(userId)) {
                this.userId = Integer.parseInt(userId);
            }
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public UserContext build() {
            return new UserContext(this);
        }
    }
}
