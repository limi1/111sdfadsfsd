package cn.sell.app;

import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.address.UmsUserAddress;
import io.swagger.annotations.Api;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName:TestController
 * @Description: TODO:
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/8/6 15:38
 * @Version: 1.0
 **/
@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/test")
@Api(tags = "TestController", description = "地址管理")
public class TestController {
    @Autowired
    private TestService testService;

    @PostMapping("/test")
    public PageVO<UmsUserAddress> list(){
        UmsUserAddress umsUserAddress = new UmsUserAddress();
        return testService.list(umsUserAddress,1,10);
    }
}
