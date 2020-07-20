package cn.xyg.mbg.attribute.mapper;

import cn.xyg.mbg.attribute.ProductAttributeParams;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductAttributeParamsDao {
    int deleteByPrimaryKey(Long id);

    int insert(ProductAttributeParams record);

    int insertSelective(ProductAttributeParams record);

    ProductAttributeParams selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ProductAttributeParams record);

    int updateByPrimaryKey(ProductAttributeParams record);
}