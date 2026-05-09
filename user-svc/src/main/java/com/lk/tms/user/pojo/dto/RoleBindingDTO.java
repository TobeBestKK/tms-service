package com.lk.tms.user.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @Author: LK
 * @Package: com.lk.tms.user.pojo.dto
 * @Project: tms
 * @ClassName: RoleBindingDTO
 * @Date: 2026/4/15 17:11
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */
@Data
public class RoleBindingDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260403L;

    private Integer userId;

    private List<Integer> roleIds;
}
