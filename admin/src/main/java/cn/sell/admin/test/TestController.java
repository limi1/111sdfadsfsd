package cn.sell.admin.test;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.mbg.test.po.Testa;
import cn.sell.mbg.test.service.TestService;
import cn.sell.comm.result.annotation.ResponseResult;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
  *@Author: Limi
  *@Contact : qq(2393839633),Email(13924223985@163.com)
  *@Description: TODO: 例子
  *@Date: 2020/3/23 9:40
  *@Version: 1.0
  **/

@Log4j2
@Transactional
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/test")
public class TestController {


    @Autowired
    private TestService testService;

    @GetMapping("/excel")
    public void asdf() throws Exception {
        ExcelReader reader = ExcelUtil.getReader("C:\\Users\\13924\\Desktop\\成本.xlsx");
        List<List<Object>> readAll = reader.read();
        List<Object> headOne = null;
        List<Object> headTwo = null;
        for(int i = 0;i<readAll.size();i++){
            List<Object> lists = readAll.get(i);
            log.info(lists.toString());
            if(i == 0){
                headOne = lists;
            }
            if(i == 1){
                headTwo = lists;
            }
        }
    }

    @GetMapping("/plug")
    public PageVO<Testa> pagePlug() throws Exception {
        Testa testa = new Testa();
        testa.setName("asdfad");
        testa.setId("1232");
        PageQO pageQO = new PageQO(1, 3);
        pageQO.setCondition(testa);
        PageVO<Testa> page = testService.selectPage(pageQO);
        return page;
    }

    @GetMapping("/test")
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

    @GetMapping("/insert")
    public void insert() throws Exception {
        Testa testa = new Testa();
        testa.setName("asdfad");
        String insert = testService.insert(testa);
        log.info("insert:id:{}",insert);
    }
}
