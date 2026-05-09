package com.lk.tms.user.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户实体，对应表 base_user。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("base_user")
public class User implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260314L;

    /**
     * 主键，自增。
     */
    @Id(keyType = KeyType.Auto)
    private Integer id;

    /**
     * 用户名（业务上应唯一）。
     */
    private String username;

    /**
     * 用户密码（存储加密后的密文）。
     */
    private String password;

    /**
     * 联系电话。
     */
    private String tel;

    /**
     * 邮箱。
     */
    private String email;

    /**
     * 创建时间。
     */
    private LocalDateTime createTime;

    /**
     * 创建人。
     */
    private String createUser;

    /**
     * 修改时间。
     */
    private LocalDateTime modifyTime;

    /**
     * 修改人。
     */
    private String modifyUser;

    /**
     * 逻辑删除标记：
     * false=未删除，true=已删除。
     */
    @Column(value = "is_delete", isLogicDelete = true)
    @Builder.Default
    private Boolean isDelete = Boolean.FALSE;
}