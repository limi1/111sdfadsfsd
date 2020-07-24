package cn.sell.mbg.admin.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.admin.UmsAdmin;
import cn.sell.mbg.admin.service.UmsAdminService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Log4j2
@Service
@Transactional
public class UmsAdminServiceImpl extends MySqlCrudServiceImpl<UmsAdmin, Long> implements UmsAdminService {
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
}
