package cn.xyg.mbg.sku.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.sku.PmsSkuStock;
import cn.xyg.mbg.sku.service.PmsSkuStockService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class PmsSkuStockServiceImpl
        extends MySqlCrudServiceImpl<PmsSkuStock, Long>
        implements PmsSkuStockService {
}
