package com.lk.tms.user.entity;

import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import com.mybatisflex.annotation.Table;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * TMS用户角色关联表 实体类。
 *
 * @author lk
 * @since 2026-03-19
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "rel_user_role", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class UserRole extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260314L;

    /**
     * 用户ID（关联用户表）
     */
    private Long userId;

    /**
     * 角色ID（关联角色表）
     */
    private Long roleId;

}