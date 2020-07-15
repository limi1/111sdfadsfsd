package cn.xyg.mbg.category.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.category.PmsProductCategory;
import cn.xyg.mbg.category.service.PmsProductCategoryService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class PmsProductCategoryServiceImpl
        extends MySqlCrudServiceImpl<PmsProductCategory, Long>
        implements PmsProductCategoryService {
}
