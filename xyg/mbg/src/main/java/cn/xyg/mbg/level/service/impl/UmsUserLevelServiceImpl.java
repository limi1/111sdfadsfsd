package cn.xyg.mbg.level.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.level.UmsUserLevel;
import cn.xyg.mbg.level.service.UmsUserLevelService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class UmsUserLevelServiceImpl
        extends MySqlCrudServiceImpl<UmsUserLevel, Long>
        implements UmsUserLevelService {
}
