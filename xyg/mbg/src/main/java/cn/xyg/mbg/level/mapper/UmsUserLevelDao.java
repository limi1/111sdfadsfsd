package cn.xyg.mbg.level.mapper;

import cn.xyg.mbg.level.UmsUserLevel;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UmsUserLevelDao {
    int insertSelective(UmsUserLevel record);
}