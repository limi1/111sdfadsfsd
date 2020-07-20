package cn.xyg.mbg.category.mapper;

import cn.xyg.mbg.category.PmsProductCategory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PmsProductCategoryDao {
    List<PmsProductCategory> listWithChildren();
}
