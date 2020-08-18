package cn.sell.mbg.relation.mapper;

import cn.sell.mbg.relation.UmsRoleMenuRelation;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UmsRoleMenuRelationDao {
    int deleteByPrimaryKey(Long id);

    int insert(UmsRoleMenuRelation record);

    int insertSelective(UmsRoleMenuRelation record);

    UmsRoleMenuRelation selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UmsRoleMenuRelation record);

    int updateByPrimaryKey(UmsRoleMenuRelation record);
}