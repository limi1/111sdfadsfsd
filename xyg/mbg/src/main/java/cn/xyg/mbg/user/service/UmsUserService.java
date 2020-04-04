package cn.xyg.mbg.user.service;

import cn.xyg.comm.base.service.MyBaseService;
import cn.xyg.mbg.user.UmsUser;

public interface UmsUserService extends MyBaseService<UmsUser,Long> {
    UmsUser register(UmsUser umsUser) throws Exception;
    UmsUser updateByPhone(UmsUser umsUser) throws Exception;
}
