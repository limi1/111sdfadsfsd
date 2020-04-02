package cn.xyg.admin.test;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.mbg.test.po.Testa;
import cn.xyg.mbg.test.service.TestService;
import cn.xyg.comm.result.annotation.ResponseResult;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.ky.gb.client.Client;
import com.ky.gb.domain.Result;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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


    /**
     * @api  /rest/test/asdf  测试接口一号
     * @apiName 测试接口一号
     * @apiGroup 测试组
     * @apiDescription 测试接口一号描述
     *
     * @apiParam {String} [firstname]  Optional Firstname of the User.
     * @apiParam {String} country="DE" Mandatory with default value "DE".
     * @apiParam (Login 列表) {String} [userName] 用户名
     * @apiParam (Login 列表) {String} password 用户名
     * @apiParam (test 列表) {String} userName 用户名
     * @apiParam (test 列表) {String} password 用户名
     * @apiParamExample {json} request-example
     *{
     *  "userName": "Eve"
     *}
     *
     * @apiSuccess {String} userName 用户名
     * @apiSuccessExample [{type}] [title]
     *                    example
     */
    @RequestMapping("/asdf")
    public void asdf(){
        Client client = new Client();
        Result upload = client.upload("C:\\Users\\13924\\Desktop\\user\\UmsUser.java");
        log.info("上传成功：{}",upload.toString());

    }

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
