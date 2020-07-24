package cn.sell.mbg.sku.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.sku.PmsSkuStock;
import cn.sell.mbg.sku.service.PmsSkuStockService;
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
