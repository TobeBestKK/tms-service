package com.lk.tms.site.pojo.dto;

import com.lk.tms.common.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 站点分页查询参数。
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(name = "SitePageDTO", description = "站点分页查询参数")
public class SitePageDTO extends PageQuery {

    @Serial
    private static final long serialVersionUID = 20260618L;

    @Schema(description = "站点编码")
    private String siteCode;

    @Schema(description = "站点名称")
    private String siteName;

    @Schema(description = "省份")
    private String province;
}
