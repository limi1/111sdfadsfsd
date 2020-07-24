package cn.xyg.mbg.order.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.order.OmsOrder;
import cn.xyg.mbg.order.service.OmsOrderService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class OmsOrderServiceImpl
        extends MySqlCrudServiceImpl<OmsOrder, Long>
        implements OmsOrderService {
}
