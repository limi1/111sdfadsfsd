package cn.xyg.mbg.advertise.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.util.DateUtil;
import cn.xyg.mbg.advertise.SmsHomeAdvertise;
import cn.xyg.mbg.advertise.service.SmsHomeAdvertiseService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Condition;

import java.util.Date;

@Log4j2
@Service
@Transactional
public class SmsHomeAdvertiseServiceImpl extends MySqlCrudServiceImpl<SmsHomeAdvertise, Long> implements SmsHomeAdvertiseService {
    @Override
    public PageVO<SmsHomeAdvertise> homeByList(PageQO pageQO) {
        String dateStr = DateUtil.getDateStr(DateUtil.getNowDate());
        Condition condition = new Condition(SmsHomeAdvertise.class);
        condition.createCriteria()
                .andEqualTo("status", '1')
                .andGreaterThan("endTime", dateStr)
                .andLessThan("startTime", dateStr);
        condition.orderBy("sort");
        pageQO.setCondition(pageQO);
        return super.selectPage(pageQO);
    }
}
