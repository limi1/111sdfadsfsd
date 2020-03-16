package cn.xyg.mybaits.user.service.Impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.comm.enums.ENUM_IS_DELETE;
import cn.xyg.mybaits.user.UmsUser;
import cn.xyg.mybaits.user.service.UmsUserService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Condition;

import java.util.List;

@Log4j2
@Service
@Transactional
public class UmsUserServiceImpl extends MySqlCrudServiceImpl<UmsUser, Long> implements UmsUserService {

    public UmsUser register(UmsUser umsUser) throws Exception {
        Condition condition = new Condition(UmsUser.class);
        condition.createCriteria().andEqualTo("phone", umsUser.getPhone());

        UmsUser user = new UmsUser();
        user.setPhone(umsUser.getPhone());
        List<UmsUser> umsUsers = super.selectByCondition(condition);
        if (umsUsers.size() != 0) {
            throw new Exception("手机号已经注册，请勿重新注册");
        }
        umsUser.setStatus(umsUser.getStatus() == null ? ENUM_IS_DELETE.NORMAL : umsUser.getStatus());
        umsUser.setId(super.insert(umsUser));
        return umsUser;
    }

    @Override
    public UmsUser update(UmsUser umsUser) throws Exception {
        Condition condition = new Condition(UmsUser.class);
        condition.createCriteria().andEqualTo("phone", umsUser.getPhone());
        UmsUser user = new UmsUser();
        user.setPhone(umsUser.getPhone());
        log.info(umsUser.getPhone());
        List<UmsUser> umsUsers = super.selectByCondition(condition);
        if (umsUsers.size() != 0) {
            user.setId(umsUsers.get(0).getId());
            user.setPassword(umsUser.getPassword());
            super.updateByPkSelective(umsUsers.get(0).getId(), user);
            return user;
        } else {
            throw new Exception("手机号尚未注册，请您注册账号！！");
        }
    }
}
