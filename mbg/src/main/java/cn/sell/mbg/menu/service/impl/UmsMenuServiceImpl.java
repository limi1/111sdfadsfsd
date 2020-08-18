package cn.sell.mbg.menu.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.menu.UmsMenu;
import cn.sell.mbg.menu.mapper.UmsMenuMapper;
import cn.sell.mbg.menu.service.UmsMenuService;
import cn.sell.mbg.menu.view.UmsMenuList;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Log4j2
@Service
@Transactional
public class UmsMenuServiceImpl extends MySqlCrudServiceImpl<UmsMenu, Long> implements UmsMenuService {

    @Autowired
    private UmsMenuMapper umsMenuMapper;
    public UmsMenuList getMenu(){
        UmsMenuList umsMenuList=new UmsMenuList();
        UmsMenu umsMenu = new UmsMenu();
        umsMenu.setParentId(0l);
        List<UmsMenu> umsMenus = umsMenuMapper.selectByExample(umsMenu);
        for (UmsMenu menu : umsMenus) {
            BeanUtils.copyProperties(menu,umsMenuList);
            List<UmsMenu> umsMenuList1 = umsMenuMapper.selectByExample(menu.getId());
            umsMenuList.setChildren(umsMenuList1);
        }
        return umsMenuList;
    }
}
