package cn.sell.mbg.menu.mapper;

import cn.sell.comm.base.mapper.MyBaseMapper;
import cn.sell.mbg.menu.UmsMenu;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface UmsMenuDao {
    int deleteByPrimaryKey(Long id);

    int insert(UmsMenu record);

    int insertSelective(UmsMenu record);

    UmsMenu selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UmsMenu record);

    int updateByPrimaryKey(UmsMenu record);

    List<UmsMenu> selectByParentId(Long parentId);
}