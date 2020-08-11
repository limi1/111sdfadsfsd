package cn.sell.mbg.admin.service;

import cn.sell.comm.base.service.MyBaseService;
import cn.sell.mbg.admin.UmsAdmin;

import javax.servlet.http.HttpServletRequest;

public interface UmsAdminService extends MyBaseService<UmsAdmin,Long> {
    UmsAdmin getAdminByUsername(String username);

    UmsAdmin login(UmsAdmin umsAdmin, HttpServletRequest request);
}
