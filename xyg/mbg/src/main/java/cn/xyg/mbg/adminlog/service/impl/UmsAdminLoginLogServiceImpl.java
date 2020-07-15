package cn.xyg.mbg.adminlog.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.admin.UmsAdmin;
import cn.xyg.mbg.adminlog.UmsAdminLoginLog;
import cn.xyg.mbg.adminlog.service.UmsAdminLoginLogService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Log4j2
@Service
@Transactional
public class UmsAdminLoginLogServiceImpl extends MySqlCrudServiceImpl<UmsAdminLoginLog, Long> implements UmsAdminLoginLogService {
}
