package cn.xyg.mbg.attribute.mapper;

import cn.xyg.mbg.attribute.ProductAttributeCategory;

public interface ProductAttributeCategoryMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ProductAttributeCategory record);

    int insertSelective(ProductAttributeCategory record);

    ProductAttributeCategory selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ProductAttributeCategory record);

    int updateByPrimaryKey(ProductAttributeCategory record);
}