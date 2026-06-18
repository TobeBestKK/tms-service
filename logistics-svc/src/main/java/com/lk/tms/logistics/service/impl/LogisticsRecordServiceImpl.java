package com.lk.tms.logistics.service.impl;

import com.lk.tms.file.client.FileClient;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.lk.tms.logistics.converter.LogisticsConverter;
import com.lk.tms.logistics.entity.LogisticsRecord;
import com.lk.tms.logistics.mapper.LogisticsRecordMapper;
import com.lk.tms.logistics.pojo.dto.LogisticsPageDTO;
import com.lk.tms.logistics.pojo.dto.LogisticsRecordDTO;
import com.lk.tms.logistics.pojo.vo.LogisticsRecordVO;
import com.lk.tms.logistics.pojo.vo.LogisticsTrackVO;
import com.lk.tms.logistics.service.LogisticsRecordService;
import com.lk.tms.order.client.OrderClient;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

/**
 * TMS物流操作记录表 服务层实现。
 *
 * @author lk
 * @since 2026-05-14
 */
@Service
public class LogisticsRecordServiceImpl extends ServiceImpl<LogisticsRecordMapper, LogisticsRecord> implements LogisticsRecordService {
    @DubboReference
    private OrderClient orderClient;

    @DubboReference
    private FileClient fileClient;

    @Override
    @GlobalTransactional
    public void accept(LogisticsRecordDTO dto) {
        // 新增一条物流记录
        LogisticsRecord entity = LogisticsConverter.INSTANCE.dtoToEntity(dto);
        save(entity);
        // 修改订单的状态
        orderClient.updateOrderStatus(dto.getOrderId(), "运输中");
        // 保存文件
        fileClient.saveFiles(dto.getFileIds(), LogisticsRecord.class.getSimpleName(), String.valueOf(entity.getId()));
    }

    @Override
    public LogisticsTrackVO track(Integer orderId) {
        Objects.requireNonNull(orderId, "订单ID不能为空");

        // 查询订单基本信息
        OrderClient.OrderBasicInfo orderInfo = orderClient.getOrderBasicInfo(orderId);
        if (orderInfo == null) {
            throw new IllegalArgumentException("订单不存在");
        }

        // 查询该订单的所有物流记录（按时间倒序）
        QueryWrapper wrapper = QueryWrapper.create()
                .where("order_id = ?", orderId)
                .and("is_delete = ?", Boolean.FALSE)
                .orderBy("id desc");
        List<LogisticsRecord> records = list(wrapper);

        // 转换为VO
        List<LogisticsRecordVO> recordVOs = records.stream().map(this::toRecordVO).toList();

        // 组装轨迹VO
        LogisticsTrackVO trackVO = new LogisticsTrackVO();
        trackVO.setOrderId(orderInfo.getId());
        trackVO.setOrderCode(orderInfo.getOrderCode());
        trackVO.setCustomer(orderInfo.getCustomer());
        trackVO.setOrderStatus(orderInfo.getOrderStatus());
        trackVO.setCarrierCompany(orderInfo.getCarrierCompany());
        trackVO.setDeliveryDate(orderInfo.getDeliveryDate());
        trackVO.setDeliveryProvince(orderInfo.getDeliveryProvince());
        trackVO.setDeliveryCity(orderInfo.getDeliveryCity());
        trackVO.setDeliveryDistrict(orderInfo.getDeliveryDistrict());
        trackVO.setDeliveryAddress(orderInfo.getDeliveryAddress());
        trackVO.setRecords(recordVOs);
        return trackVO;
    }

    @Override
    public Page<LogisticsRecordVO> page(LogisticsPageDTO dto) {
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
                .where("is_delete = ?", Boolean.FALSE);

        if (dto != null) {
            if (dto.getOrderId() != null) {
                wrapper.and("order_id = ?", dto.getOrderId());
            }
            if (dto.getOperationType() != null) {
                wrapper.and("operation_type = ?", dto.getOperationType());
            }
            if (StringUtils.hasText(dto.getOperatorUsername())) {
                wrapper.and("operator_username like ?", "%" + dto.getOperatorUsername().trim() + "%");
            }
        }

        wrapper.orderBy("id desc");

        return pageAs(Page.of(pageNumber, pageSize), wrapper, LogisticsRecordVO.class);
    }

    @Override
    public LogisticsRecordVO detail(Integer id) {
        Objects.requireNonNull(id, "记录ID不能为空");
        LogisticsRecord record = getById(id);
        if (record == null || Boolean.TRUE.equals(record.getIsDelete())) {
            throw new IllegalArgumentException("物流记录不存在");
        }
        return toRecordVO(record);
    }

    private LogisticsRecordVO toRecordVO(LogisticsRecord record) {
        LogisticsRecordVO vo = new LogisticsRecordVO();
        vo.setId(record.getId());
        vo.setOrderId(record.getOrderId());
        vo.setOperatorUsername(record.getOperatorUsername());
        vo.setOperatorName(record.getOperatorName());
        vo.setRoleName(record.getRoleName());
        vo.setOperationType(record.getOperationType());
        vo.setOperationTypeName(record.getOperationTypeName());
        vo.setProvince(record.getProvince());
        vo.setCity(record.getCity());
        vo.setDistrict(record.getDistrict());
        vo.setAddress(record.getAddress());
        vo.setCreateTime(record.getCreateTime());
        return vo;
    }
}