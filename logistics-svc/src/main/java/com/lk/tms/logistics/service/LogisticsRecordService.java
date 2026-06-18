package com.lk.tms.logistics.service;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;
import com.lk.tms.logistics.entity.LogisticsRecord;
import com.lk.tms.logistics.pojo.dto.LogisticsPageDTO;
import com.lk.tms.logistics.pojo.dto.LogisticsRecordDTO;
import com.lk.tms.logistics.pojo.vo.LogisticsRecordVO;
import com.lk.tms.logistics.pojo.vo.LogisticsTrackVO;

/**
 * TMS物流操作记录表 服务层。
 *
 * @author lk
 * @since 2026-05-14
 */
public interface LogisticsRecordService extends IService<LogisticsRecord> {

    /**
     * 接收物流操作记录。
     *
     * @param dto 物流记录信息
     */
    void accept(LogisticsRecordDTO dto);

    /**
     * 按订单ID查询物流轨迹（按时间倒序）。
     *
     * @param orderId 订单ID
     * @return 物流轨迹信息
     */
    LogisticsTrackVO track(Integer orderId);

    /**
     * 分页查询物流记录。
     *
     * @param dto 查询参数
     * @return 分页结果
     */
    Page<LogisticsRecordVO> page(LogisticsPageDTO dto);

    /**
     * 查询物流记录详情。
     *
     * @param id 记录ID
     * @return 记录详情
     */
    LogisticsRecordVO detail(Integer id);
}