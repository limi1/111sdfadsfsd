package cn.sell.admin.sms;

import cn.sell.comm.lock.annotation.EasyLock;
import cn.sell.comm.lock.model.LockType;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.sms.service.IDysmsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName:SmsController
 * @Description: 发送短信
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/8/20 22:05
 * @Version: 1.0
 **/
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/sms")
@Api(tags = "SmsController - 发送短信")
@ApiResponses({
        @ApiResponse(code = 200, message = "请求正常"),
        @ApiResponse(code = 4001, message = "系统异常")
})
public class SmsController {

    @Autowired
    private IDysmsService idysmsServiceImpl;

    @ApiOperation("发送登录验证码")
    @GetMapping("/login")
    @EasyLock(name = "sms", keys = "#phone", lockType = LockType.Fair, waitTime = 120, leaseTime = 10)
    public String sendLoginYes(
            @RequestParam(value = "phone") String phone,
            @RequestParam(value = "smsType") String smsType) throws Exception {
        String sendSms = idysmsServiceImpl.sendSms(phone, smsType);
        return sendSms;
    }
}
