package cn.sell.mbg.sys.admin.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.exceptions.DataNotFoundException;
import cn.sell.comm.util.DateUtil;
import cn.sell.mbg.sys.admin.UmsAdmin;
import cn.sell.mbg.sys.admin.service.UmsAdminService;
import cn.sell.mbg.sys.adminlog.UmsAdminLoginLog;
import cn.sell.mbg.sys.adminlog.mapper.UmsAdminLoginLogMapper;
import cn.sell.mbg.sys.adminlog.service.UmsAdminLoginLogService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;

@Log4j2
@Service
@Transactional
public class UmsAdminServiceImpl extends MySqlCrudServiceImpl<UmsAdmin, Long> implements UmsAdminService {
    @Autowired
    UmsAdminLoginLogService loginLogServiceImpl;
    @Autowired
    UmsAdminLoginLogMapper loginLogMapper;

    @Override
    public UmsAdmin getAdminByUsername(String username) {
        UmsAdmin admin = new UmsAdmin();
        admin.setUsername(username);
        admin.setStatus(1);
        List<UmsAdmin> umsAdmins = super.selectByEntity(admin);
        if (null == umsAdmins) {
            return umsAdmins.get(0);
        }
        return null;
    }

    @Override
    public UmsAdmin login(UmsAdmin umsAdmin, HttpServletRequest request) {
        PageQO pageQO = new PageQO(1, 10);
        UmsAdmin admin = new UmsAdmin();
        admin.setUsername(umsAdmin.getUsername());
        admin.setPassword(umsAdmin.getPassword());
        admin.setStatus(1);
        pageQO.setCondition(admin);
        PageVO<UmsAdmin> umsAdminPageVO = super.selectPage(pageQO);
        List<UmsAdmin> list = umsAdminPageVO.getList();
//        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//        token = jwtTokenUtil.generateToken(userDetails);
        if (null != list && list.size() == 1) {
            UmsAdmin userAdmin = list.get(0);

            UmsAdminLoginLog umsAdminLoginLog = new UmsAdminLoginLog();
            umsAdminLoginLog.setIp(request.getRemoteAddr());
            umsAdminLoginLog.setAdminId(userAdmin.getId());
            umsAdminLoginLog.setCreateTime(DateUtil.formatDateTime(new Date(), DateUtil.DATETIME_DEFAULT_FORMAT));
            loginLogMapper.insert(umsAdminLoginLog);

            userAdmin.setLoginTime(DateUtil.formatDateTime(new Date(), DateUtil.DATETIME_DEFAULT_FORMAT));
            super.saveOrUpdate(userAdmin);
            return userAdmin;
        } else {
            throw new DataNotFoundException();
        }
    }
}
