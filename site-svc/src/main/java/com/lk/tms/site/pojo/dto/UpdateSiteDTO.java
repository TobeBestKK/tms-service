package com.lk.tms.site.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 更新站点参数。
 */
@Data
@Schema(name = "UpdateSiteDTO", description = "更新站点参数")
public class UpdateSiteDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260618L;

    @NotBlank(message = "站点编码不能为空")
    @Schema(description = "站点编码", example = "SITE001")
    private String siteCode;

    @NotBlank(message = "站点名称不能为空")
    @Schema(description = "站点名称", example = "深圳南山站")
    private String siteName;

    @Schema(description = "经度", example = "113.9304100")
    private BigDecimal longitude;

    @Schema(description = "纬度", example = "22.5332600")
    private BigDecimal latitude;

    @Schema(description = "省", example = "广东")
    private String province;

    @Schema(description = "市", example = "深圳")
    private String city;

    @Schema(description = "区/县", example = "南山区")
    private String district;

    @Schema(description = "详细地址", example = "科技园1号")
    private String address;
}
