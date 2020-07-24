package cn.xyg.mbg.setting.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.setting.OmsOrderSetting;
import cn.xyg.mbg.setting.service.OmsOrderSettingService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class OmsOrderSettingServiceImpl
        extends MySqlCrudServiceImpl<OmsOrderSetting, Long>
        implements OmsOrderSettingService {
}
