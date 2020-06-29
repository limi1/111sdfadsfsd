package cn.xyg.mbg.admin.service;

import cn.xyg.comm.base.service.MyBaseService;
import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.mbg.admin.UmsAdmin;
import cn.xyg.mbg.advertise.SmsHomeAdvertise;

public interface UmsAdminService extends MyBaseService<UmsAdmin,Long> {
    UmsAdmin getAdminByUsername(String username);
}
