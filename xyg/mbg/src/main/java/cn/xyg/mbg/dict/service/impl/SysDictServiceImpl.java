package cn.xyg.mbg.dict.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.dict.SysDict;
import cn.xyg.mbg.dict.service.SysDictService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.mybatis.mapper.entity.Condition;

import java.util.List;

@Log4j2
@Service
@Transactional
public class SysDictServiceImpl
        extends MySqlCrudServiceImpl<SysDict, Long>
        implements SysDictService {

//    @Override
//    public List<SysDict> getListByCode(String code) {
//        Condition condition = new Condition(SysDict.class);
//        condition.createCriteria().andEqualTo("dict_code", code);
//        return super.selectByCondition(condition);
//    }
}
