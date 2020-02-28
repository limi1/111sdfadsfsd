package cn.xyg.mybaits.test.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import lombok.extern.log4j.Log4j2;
import cn.xyg.mybaits.test.po.Testa;
import cn.xyg.mybaits.test.service.TestService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class TestServiceImpl extends MySqlCrudServiceImpl<Testa,String> implements TestService {
}
