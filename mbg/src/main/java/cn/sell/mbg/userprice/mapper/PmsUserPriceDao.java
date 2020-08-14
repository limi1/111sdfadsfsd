package cn.sell.mbg.userprice.mapper;

import cn.sell.mbg.userprice.PmsUserPrice;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PmsUserPriceDao {
    int deleteByPrimaryKey(Long id);

    int insert(PmsUserPrice record);

    int insertSelective(PmsUserPrice record);

    PmsUserPrice selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PmsUserPrice record);

    int updateByPrimaryKey(PmsUserPrice record);
}