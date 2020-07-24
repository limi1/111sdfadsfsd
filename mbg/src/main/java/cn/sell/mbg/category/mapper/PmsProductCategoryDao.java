package cn.sell.mbg.category.mapper;

import cn.sell.mbg.category.PmsProductCategory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PmsProductCategoryDao {
    List<PmsProductCategory> listWithChildren();
}
