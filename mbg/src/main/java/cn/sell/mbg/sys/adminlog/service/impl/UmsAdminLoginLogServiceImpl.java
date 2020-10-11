package cn.sell.mbg.sys.adminlog.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.sys.adminlog.UmsAdminLoginLog;
import cn.sell.mbg.sys.adminlog.service.UmsAdminLoginLogService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class UmsAdminLoginLogServiceImpl extends MySqlCrudServiceImpl<UmsAdminLoginLog, Long> implements UmsAdminLoginLogService {
}
