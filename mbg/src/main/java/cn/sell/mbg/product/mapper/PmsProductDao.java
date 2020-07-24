package cn.sell.mbg.product.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PmsProductDao {
    int deleteByPrimaryKey(Long id);
}