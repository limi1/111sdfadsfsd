package cn.sell.mbg.relation.service;

import cn.sell.comm.base.service.MyBaseService;
import cn.sell.mbg.menu.UmsMenu;
import cn.sell.mbg.menu.view.UmsMenuList;
import cn.sell.mbg.relation.UmsRoleMenuRelation;

import java.util.List;

public interface UmsRoleMenuRelationService extends MyBaseService<UmsRoleMenuRelation, Long> {

    List<UmsMenu> getCheckedMenu(Long roleId);

    Long saveOrUpdateChecked(Long roleId, String menuIds);

    int deleteByRoleId(Long roleId);
}
