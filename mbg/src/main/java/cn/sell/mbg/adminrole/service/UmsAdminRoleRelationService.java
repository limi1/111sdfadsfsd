package cn.sell.mbg.adminrole.service;

import cn.sell.comm.base.service.MyBaseService;
import cn.sell.mbg.admin.UmsAdmin;
import cn.sell.mbg.adminrole.UmsAdminRoleRelation;

import java.util.List;

public interface UmsAdminRoleRelationService extends MyBaseService<UmsAdminRoleRelation, Long> {

    List<UmsAdmin> getCheckedRole(Long adminId);

    Long saveOrUpdateChecked(Long adminId, String roleIds);

    int deleteByAdminId(Long adminId);
}
