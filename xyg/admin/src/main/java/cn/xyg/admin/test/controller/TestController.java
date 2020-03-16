package cn.xyg.admin.test.controller;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.mybaits.test.po.Testa;
import cn.xyg.mybaits.test.service.TestService;
import cn.xyg.comm.result.annotation.ResponseResult;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Log4j2
@Transactional
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/test")
public class TestController {

    @Autowired
    private TestService testService;

    @RequestMapping("/plug")
    public PageVO<Testa> pagePlug() throws Exception {
        Testa testa = new Testa();
        testa.setName("asdfad");
        testa.setId("1232");
        PageQO pageQO = new PageQO(1, 3);
        pageQO.setCondition(testa);
        PageVO<Testa> page = testService.selectPage(pageQO);
        return page;
    }

    @RequestMapping("/test")
    public PageInfo<Object> page() throws Exception {
        Testa testa = new Testa();
        testa.setName("asdfad");
        testa.setId("1232");
        Page<Object> objects = PageHelper.startPage(1, 5);
//        testService.selectByCondition(testa);
        testService.selectAll();
        log.info("objects.toString():{}",objects.toString());
        log.info("objects.toPageInfo():{}",objects.toPageInfo());
        log.info("objects.getResult():{}",objects.getResult());
        log.info("objects.getTotal():{}",objects.getTotal());
        log.info("objects.getPages():{}",objects.getPages());
        log.info("objects.getCountColumn():{}",objects.getCountColumn());
        log.info("objects.getPageSizeZero():{}",objects.getPageSizeZero());
        log.info("objects.getEndRow():{}",objects.getEndRow());
        log.info("objects.getReasonable():{}",objects.getReasonable());
        return objects.toPageInfo();
    }

    @RequestMapping("/insert")
    public void insert() throws Exception {
        Testa testa = new Testa();
        testa.setName("asdfad");
        String insert = testService.insert(testa);
        log.info("insert:id:{}",insert);
    }
}
