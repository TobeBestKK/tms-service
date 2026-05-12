package com.lk.tms.user.service.impl;

import com.lk.tms.common.autoconfig.RoleProperties;
import com.lk.tms.user.converter.DriverConverter;
import com.lk.tms.user.entity.Driver;
import com.lk.tms.user.entity.User;
import com.lk.tms.user.entity.UserRole;
import com.lk.tms.user.mapper.DriverMapper;
import com.lk.tms.user.mapper.UserMapper;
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

import java.util.Objects;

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
    private final UserMapper userMapper;

    public DriverServiceImpl(UserRoleService userRoleService, RoleProperties roleProperties, UserMapper userMapper) {
        this.userRoleService = userRoleService;
        this.roleProperties = roleProperties;
        this.userMapper = userMapper;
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

    @Override
    public DriverVO detail(Integer id) {
        Objects.requireNonNull(id, "司机ID不能为空");
        Driver driver = getById(id);
        if (driver == null || Boolean.TRUE.equals(driver.getIsDelete())) {
            throw new IllegalArgumentException("司机不存在");
        }

        DriverVO vo = new DriverVO();
        vo.setId(driver.getId());
        vo.setUserId(driver.getUserId());
        vo.setName(driver.getName());
        vo.setSex(driver.getSex());
        vo.setBirthday(driver.getBirthday());
        vo.setDrivingLicense(driver.getDrivingLicense());
        vo.setIdentificationCard(driver.getIdentificationCard());
        vo.setLicensePlateNumber(driver.getLicensePlateNumber());

        if (driver.getUserId() != null) {
            User user = userMapper.selectOneById(driver.getUserId());
            if (user != null) {
                vo.setUsername(user.getUsername());
                vo.setTel(user.getTel());
                vo.setEmail(user.getEmail());
            }
        }

        return vo;
    }

    @Override
    @Transactional
    public void update(Integer id, AddDriverDTO dto) {
        Objects.requireNonNull(id, "司机ID不能为空");
        Objects.requireNonNull(dto, "更新参数不能为空");

        Driver existed = getById(id);
        if (existed == null || Boolean.TRUE.equals(existed.getIsDelete())) {
            throw new IllegalArgumentException("司机不存在");
        }

        Driver driver = DriverConverter.INSTANCE.fromDTO(dto);
        driver.setId(id);
        updateById(driver);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Objects.requireNonNull(id, "司机ID不能为空");

        Driver driver = getById(id);
        if (driver == null || Boolean.TRUE.equals(driver.getIsDelete())) {
            throw new IllegalArgumentException("司机不存在");
        }

        removeById(id);

        if (driver.getUserId() != null) {
            QueryWrapper wrapper = QueryWrapper.create()
                    .where("user_id = ?", driver.getUserId())
                    .and("role_id = ?", roleProperties.getDriver().getRoleId());
            userRoleService.remove(wrapper);
        }
    }
}