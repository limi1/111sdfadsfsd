package cn.xyg.mbg.category.service;

import cn.xyg.comm.base.service.MyBaseService;
import cn.xyg.mbg.category.PmsProductCategory;
import cn.xyg.mbg.dict.SysDict;

import java.util.List;

public interface PmsProductCategoryService extends MyBaseService<PmsProductCategory,Long> {
    void toTree();
}
