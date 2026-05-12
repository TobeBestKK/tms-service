package com.lk.tms.user.service;

import com.lk.tms.user.pojo.dto.AddDriverDTO;
import com.lk.tms.user.pojo.dto.DriverPageDTO;
import com.lk.tms.user.pojo.vo.DriverVO;
import com.lk.tms.user.entity.Driver;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;


/**
 * @Author: LK
 * @Package: com.lk.tms.user.service
 * @Project: tms
 * @ClassName: DriverService
 * @Date: 2026/4/15 17:15
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

public interface DriverService extends IService<Driver> {

    void add(AddDriverDTO dto);

    Page<DriverVO> page(DriverPageDTO dto);

    DriverVO detail(Integer id);

    void update(Integer id, AddDriverDTO dto);

    void delete(Integer id);
}
