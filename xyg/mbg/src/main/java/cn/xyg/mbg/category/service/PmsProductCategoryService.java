package cn.xyg.mbg.category.service;

import cn.xyg.comm.base.service.MyBaseService;
import cn.xyg.mbg.category.PmsProductCategory;

import java.util.List;

public interface PmsProductCategoryService extends MyBaseService<PmsProductCategory,Long> {
    List<PmsProductCategory> toTree();
}
