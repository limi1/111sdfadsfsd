package cn.xyg.mbg.brand.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.brand.PmsBrand;
import cn.xyg.mbg.brand.service.PmsBrandService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class PmsBrandServiceImpl
        extends MySqlCrudServiceImpl<PmsBrand, Long>
        implements PmsBrandService {
}
