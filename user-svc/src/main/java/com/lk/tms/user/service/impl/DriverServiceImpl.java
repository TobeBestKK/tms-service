package com.lk.tms.user.service.impl;

import com.lk.tms.common.autoconfig.RoleProperties;
import com.lk.tms.user.converter.DriverConverter;
import com.lk.tms.user.entity.Driver;
import com.lk.tms.user.entity.UserRole;
import com.lk.tms.user.mapper.DriverMapper;
import com.lk.tms.user.pojo.dto.AddDriverDTO;
import com.lk.tms.user.pojo.dto.DriverPageDTO;
import com.lk.tms.user.pojo.vo.DriverVO;
import com.lk.tms.user.service.DriverService;
import com.lk.tms.user.service.UserRoleService;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/**
 * @Author: LK
 * @Package: com.lk.tms.user.service.impl
 * @Project: tms
 * @ClassName: DriverServiceImpl
 * @Date: 2026/4/15 17:15
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@Service
public class DriverServiceImpl extends ServiceImpl<DriverMapper, Driver> implements DriverService {
    private final UserRoleService userRoleService;
    private final RoleProperties roleProperties;

    public DriverServiceImpl(UserRoleService userRoleService, RoleProperties roleProperties) {
        this.userRoleService = userRoleService;
        this.roleProperties = roleProperties;
    }

    @Override
    @Transactional
    public void add(AddDriverDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("新增司机参数不能为空");
        }
        if (dto.getUserId() == null || dto.getUserId() <= 0) {
            throw new IllegalArgumentException("用户ID不合法");
        }
        if (!StringUtils.hasText(dto.getName())) {
            throw new IllegalArgumentException("司机姓名不能为空");
        }

        Driver driver = DriverConverter.INSTANCE.fromDTO(dto);
        save(driver);
        Long userId = dto.getUserId().longValue();
        UserRole userRole = new UserRole(userId, roleProperties.getDriver().getRoleId());
        userRoleService.save(userRole);
    }

    @Override
    public Page<DriverVO> page(DriverPageDTO dto) {
        int pageNumber = dto == null ? 1 : dto.getPageNumber();
        int pageSize = dto == null ? 10 : dto.getPageSize();
        if (pageNumber <= 0) {
            pageNumber = 1;
        }
        if (pageSize <= 0) {
            pageSize = 10;
        } else if (pageSize > 200) {
            pageSize = 200;
        }

        QueryWrapper wrapper = QueryWrapper.create()
                .select("d.id, d.user_id, d.name, d.sex, d.birthday, d.driving_license, d.identification_card, d.license_plate_number, u.email as email, u.tel as tel, u.username as username")
                .from("base_driver d")
                .leftJoin("base_user u").on("d.user_id = u.id");

        if (dto != null && StringUtils.hasText(dto.getDrivingLicense())) {
            wrapper.and("d.driving_license like ?", "%" + dto.getDrivingLicense().trim() + "%");
        }

        return pageAs(Page.of(pageNumber, pageSize), wrapper, DriverVO.class);
    }
}