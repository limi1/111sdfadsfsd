package cn.sell.mbg.admin.mapper;

import cn.sell.mbg.admin.UmsAdmin;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UmsAdminDao  {
    int deleteByPrimaryKey(Long id);

    int insert(UmsAdmin record);

    int insertSelective(UmsAdmin record);

    UmsAdmin selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UmsAdmin record);

    int updateByPrimaryKey(UmsAdmin record);
}