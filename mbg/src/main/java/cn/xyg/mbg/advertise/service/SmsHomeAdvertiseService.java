package cn.xyg.mbg.advertise.service;

import cn.xyg.comm.base.service.MyBaseService;
import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.mbg.advertise.SmsHomeAdvertise;
import cn.xyg.mbg.category.PmsProductCategory;

public interface SmsHomeAdvertiseService extends MyBaseService<SmsHomeAdvertise,Long> {
    PageVO<SmsHomeAdvertise> homeByList(PageQO pageQO);
}
