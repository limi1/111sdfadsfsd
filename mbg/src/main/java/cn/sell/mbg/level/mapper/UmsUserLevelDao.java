package cn.sell.mbg.level.mapper;

import cn.sell.mbg.level.UmsUserLevel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UmsUserLevelDao {
    int insertSelective(UmsUserLevel record);
}