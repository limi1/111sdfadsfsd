package cn.sell.mbg.product.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.product.PmsProduct;
import cn.sell.mbg.product.service.PmsProductService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class PmsProductServiceImpl
        extends MySqlCrudServiceImpl<PmsProduct, Long>
        implements PmsProductService {
}
