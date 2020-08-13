package cn.sell.mbg.sku.mapper;

import cn.sell.mbg.sku.PmsSkuStock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PmsSkuStockDao {

    int replaceList(@Param("list") List<PmsSkuStock> skuStockList);
}