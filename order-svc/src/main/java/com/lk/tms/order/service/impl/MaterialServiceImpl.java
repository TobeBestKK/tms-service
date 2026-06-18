package com.lk.tms.order.service.impl;

import com.lk.tms.order.entity.Material;
import com.lk.tms.order.mapper.MaterialMapper;
import com.lk.tms.order.service.MaterialService;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class MaterialServiceImpl extends ServiceImpl<MaterialMapper, Material> implements MaterialService {
}
