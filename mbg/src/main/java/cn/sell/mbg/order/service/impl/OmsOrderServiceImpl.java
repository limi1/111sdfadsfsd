package cn.sell.mbg.order.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.order.OmsOrder;
import cn.sell.mbg.order.service.OmsOrderService;
import cn.sell.mbg.order.view.OmsOrderDetail;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class OmsOrderServiceImpl
        extends MySqlCrudServiceImpl<OmsOrder, Long>
        implements OmsOrderService {

    @Override
    public OmsOrderDetail getOrderById(Long orderId) {
        OmsOrderDetail omsOrderDetail = new OmsOrderDetail();
        OmsOrder omsOrder = super.selectByPk(orderId);
        BeanUtils.copyProperties(omsOrder, omsOrderDetail);

        return omsOrderDetail;
    }

    @Override
    public int close(OmsOrder order) {
        order.setStatus(4);
        return super.updateByPkSelective(order.getId(),order);
    }
}
