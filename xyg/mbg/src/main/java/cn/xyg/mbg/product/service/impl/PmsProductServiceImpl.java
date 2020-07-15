package cn.xyg.mbg.product.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.product.PmsProduct;
import cn.xyg.mbg.product.service.PmsProductService;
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
