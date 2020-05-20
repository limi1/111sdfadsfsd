package cn.xyg.admin.advertise;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.address.UmsUserAddress;
import cn.xyg.mbg.address.service.UmsUserAddressService;
import cn.xyg.mbg.advertise.SmsHomeAdvertise;
import cn.xyg.mbg.advertise.service.SmsHomeAdvertiseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

/**
  *@Author: Limi
  *@Contact : qq(2393839633),Email(13924223985@163.com)
  *@Description: TODO: 轮播图管理控制台
  *@Date: 2020/3/21 20:40
  *@Version: 1.0
  **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/advertise")
@Api(tags = "AdvertiseController", description = "轮播图管理")
public class AdvertiseController {

    @Autowired
    private SmsHomeAdvertiseService smsHomeAdvertiseServiceImpl;


    @ApiOperation("查询轮播图数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<SmsHomeAdvertise> list(@RequestBody SmsHomeAdvertise homeAdvertise,
                                         @RequestParam(value = "pageSize", defaultValue = "3") Integer pageSize,
                                         @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(homeAdvertise);
        return smsHomeAdvertiseServiceImpl.selectPage(pageQO);
    }

    @ApiOperation("查询轮播图数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/homeByList")
    public PageVO<SmsHomeAdvertise> homeByList(@RequestBody SmsHomeAdvertise homeAdvertise,
                                         @RequestParam(value = "pageSize", defaultValue = "3") Integer pageSize,
                                         @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        return smsHomeAdvertiseServiceImpl.homeByList(pageQO);
    }

    @ApiOperation("轮播图管理：新增")
    @PostMapping("/add")
    public Long add(@RequestBody SmsHomeAdvertise homeAdvertise) throws Exception {
        Assert.notNull(homeAdvertise.getName(), "name is not null [ 收货人名称不能为空 ]");
        return smsHomeAdvertiseServiceImpl.insert(homeAdvertise);
    }

    @ApiOperation("轮播图管理：修改")
    @PostMapping("/update")
    public int update(@RequestBody SmsHomeAdvertise homeAdvertise){
        Assert.notNull(homeAdvertise.getId(), "id is not null [ 主键不能为空 ]");
        Assert.notNull(homeAdvertise.getName(), "name is not null [ 收货人名称不能为空 ]");
        return smsHomeAdvertiseServiceImpl.updateByPk(homeAdvertise.getId(),homeAdvertise);
    }

    @ApiOperation("轮播图管理：删除")
    @GetMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return smsHomeAdvertiseServiceImpl.deleteByPk(id);
    }

}
