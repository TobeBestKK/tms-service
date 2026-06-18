package com.lk.tms.order.service;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;
import com.lk.tms.order.entity.ReturnOrder;
import com.lk.tms.order.pojo.dto.CreateReturnOrderDTO;
import com.lk.tms.order.pojo.dto.OrderPageDTO;
import com.lk.tms.order.pojo.vo.ReturnOrderDetailVO;

/**
 * TMS退货单表 服务层。
 */
public interface ReturnOrderService extends IService<ReturnOrder> {

    /**
     * 创建退货单。
     *
     * @param dto 退货单信息
     */
    void create(CreateReturnOrderDTO dto);

    /**
     * 分页查询退货单。
     *
     * @param dto 查询参数
     * @return 分页结果
     */
    Page<ReturnOrderDetailVO> page(OrderPageDTO dto);

    /**
     * 查询退货单详情。
     *
     * @param id 退货单ID
     * @return 退货单详情
     */
    ReturnOrderDetailVO detail(Integer id);

    /**
     * 更新退货单状态。
     *
     * @param id     退货单ID
     * @param status 新状态
     */
    void updateStatus(Integer id, String status);
}
