package cn.xyg.mbg.product.mapper;

import cn.xyg.comm.base.mapper.MyBaseMapper;
import cn.xyg.mbg.product.PmsProduct;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PmsProductDao {
    int deleteByPrimaryKey(Long id);
}