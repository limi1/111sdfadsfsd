package cn.sell.mbg.role.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.role.UmsRole;
import cn.sell.mbg.role.mapper.UmsRoleMapper;
import cn.sell.mbg.role.service.UmsRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UmsRoleServiceImpl extends MySqlCrudServiceImpl<UmsRole ,Long>implements UmsRoleService {
    @Autowired
    private UmsRoleMapper umsRoleMapper;
}
