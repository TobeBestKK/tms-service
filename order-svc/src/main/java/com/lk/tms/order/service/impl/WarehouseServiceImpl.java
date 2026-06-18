package com.lk.tms.order.service.impl;

import com.lk.tms.order.entity.Warehouse;
import com.lk.tms.order.mapper.WarehouseMapper;
import com.lk.tms.order.service.WarehouseService;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class WarehouseServiceImpl extends ServiceImpl<WarehouseMapper, Warehouse> implements WarehouseService {
}
