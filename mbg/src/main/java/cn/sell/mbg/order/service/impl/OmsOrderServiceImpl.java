package cn.sell.mbg.order.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.order.OmsOrder;
import cn.sell.mbg.order.service.OmsOrderService;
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
