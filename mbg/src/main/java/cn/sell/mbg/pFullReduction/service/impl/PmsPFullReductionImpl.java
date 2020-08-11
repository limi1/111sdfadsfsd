package cn.sell.mbg.pFullReduction.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.pFullReduction.PmsProductFullReduction;
import cn.sell.mbg.pFullReduction.service.PmsPFullReductionService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class PmsPFullReductionImpl
        extends MySqlCrudServiceImpl<PmsProductFullReduction, Long>
        implements PmsPFullReductionService {
}
