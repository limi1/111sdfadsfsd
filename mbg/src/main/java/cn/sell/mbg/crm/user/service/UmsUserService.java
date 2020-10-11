package cn.sell.mbg.crm.user.service;

import cn.sell.comm.base.service.MyBaseService;
import cn.sell.mbg.crm.user.UmsUser;

public interface UmsUserService extends MyBaseService<UmsUser,Long> {
    UmsUser register(UmsUser umsUser) throws Exception;
    UmsUser updateByPhone(UmsUser umsUser) throws Exception;
}
