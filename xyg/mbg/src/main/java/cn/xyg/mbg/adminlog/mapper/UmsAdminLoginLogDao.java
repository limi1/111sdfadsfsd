package cn.xyg.mbg.adminlog.mapper;

import cn.xyg.comm.base.mapper.MyBaseMapper;
import cn.xyg.mbg.adminlog.UmsAdminLoginLog;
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