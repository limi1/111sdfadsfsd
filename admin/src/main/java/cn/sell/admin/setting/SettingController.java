package cn.sell.admin.setting;

import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.setting.OmsOrderSetting;
import cn.sell.mbg.setting.service.OmsOrderSettingService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName:SettingController
 * @Description: TODO:
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/7/21 22:44
 * @Version: 1.0
 **/
@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/order/setting")
@Api(tags = "SettingController", description = "订单设置")
public class SettingController {

    @Autowired
    private OmsOrderSettingService settingServiceImpl;

    @ApiOperation("等级管理：查询")
    @GetMapping("/get/{id}")
    public OmsOrderSetting list(@PathVariable("id") Long Id) {
        return settingServiceImpl.selectByPk(Id);
    }

    @ApiOperation("等级管理：查询")
    @PostMapping("/update")
    public int list(@RequestBody OmsOrderSetting orderSetting) {
        return settingServiceImpl.updateByPkSelective(orderSetting.getId(),orderSetting);
    }
}
