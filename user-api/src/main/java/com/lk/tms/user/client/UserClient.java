package com.lk.tms.user.client;

import java.io.Serializable;

/**
 * 用户客户端接口，用于跨服务调用用户管理功能。
 */
public interface UserClient {

    /**
     * 根据用户名获取用户基本信息。
     *
     * @param username 用户名
     * @return 用户基本信息
     */
    UserBasicInfo getUserByUsername(String username);

    /**
     * 用户基本信息（轻量级VO，用于跨服务传输）。
     */
    class UserBasicInfo implements Serializable {
        private static final long serialVersionUID = 20260618L;

        private Integer id;
        private String username;
        private String tel;
        private String email;

        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getTel() { return tel; }
        public void setTel(String tel) { this.tel = tel; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }
}
