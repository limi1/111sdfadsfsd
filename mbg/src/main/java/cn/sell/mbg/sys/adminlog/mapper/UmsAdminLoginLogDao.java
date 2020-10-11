package cn.sell.mbg.sys.adminlog.mapper;

import cn.sell.mbg.sys.adminlog.UmsAdminLoginLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UmsAdminLoginLogDao {
    int deleteByPrimaryKey(Long id);

    int insert(UmsAdminLoginLog record);

    int insertSelective(UmsAdminLoginLog record);

    UmsAdminLoginLog selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UmsAdminLoginLog record);

    int updateByPrimaryKey(UmsAdminLoginLog record);
}