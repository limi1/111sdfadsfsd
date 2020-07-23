package cn.xyg.admin.setting;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.level.UmsUserLevel;
import cn.xyg.mbg.setting.OmsOrderSetting;
import cn.xyg.mbg.setting.service.OmsOrderSettingService;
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
    @PostMapping("/list")
    public PageVO<OmsOrderSetting> list(@RequestBody OmsOrderSetting orderSetting,
                                     @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                     @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(orderSetting);
        return settingServiceImpl.selectPage(pageQO);
    }
}
