package com.lk.tms.user.pojo.dto;

import com.lk.tms.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * @Author: LK
 * @Package: com.lk.tms.user.pojo.dto
 * @Project: tms
 * @ClassName: DriverPageDTO
 * @Date: 2026/4/14 22:39
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@EqualsAndHashCode(callSuper = true)
@Data
public class DriverPageDTO extends PageQuery {
    @Serial
    private static final long serialVersionUID = 20260409L;

    private String drivingLicense;
}