package cn.xyg.mybaits.user.service;

import cn.xyg.comm.base.service.MyBaseService;
import cn.xyg.mybaits.user.UmsUser;

public interface UmsUserService extends MyBaseService<UmsUser,Long> {
    UmsUser register(UmsUser umsUser) throws Exception;
    UmsUser update(UmsUser umsUser) throws Exception;
}
