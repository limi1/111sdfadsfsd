package cn.xyg.mbg.category.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.category.PmsProductCategory;
import cn.xyg.mbg.category.mapper.PmsProductCategoryDao;
import cn.xyg.mbg.category.mapper.PmsProductCategoryMapper;
import cn.xyg.mbg.category.service.PmsProductCategoryService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Log4j2
@Service
@Transactional
public class PmsProductCategoryServiceImpl
        extends MySqlCrudServiceImpl<PmsProductCategory, Long>
        implements PmsProductCategoryService {

    @Autowired
    PmsProductCategoryDao pmsProductCategoryDao;
    @Autowired
    PmsProductCategoryMapper pmsProductCategoryMapper;

    @Override
    public List<PmsProductCategory> toTree() {
        return pmsProductCategoryDao.listWithChildren();
    }

}
