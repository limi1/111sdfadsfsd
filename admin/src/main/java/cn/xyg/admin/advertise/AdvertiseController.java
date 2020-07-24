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


    /**
     * @api {POST} /rest/advertise/list list
     * @apiVersion 1.0.0
     * @apiGroup 轮播图管理
     * @apiName list
     * @apiDescription 地址信息
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=5421&pageNum=8282
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {String} name 轮播名称
     * @apiParam (请求体) {Number} type 轮播位置：0->PC首页轮播；1->app首页轮播
     * @apiParam (请求体) {String} pic 轮播图，图片地址
     * @apiParam (请求体) {Number} startTime 轮播开始时间
     * @apiParam (请求体) {Number} endTime 轮播结束时间
     * @apiParam (请求体) {Number} status 上下线状态：0->下线；1->上线
     * @apiParam (请求体) {Number} clickCount 点击数
     * @apiParam (请求体) {Number} orderCount 下单数
     * @apiParam (请求体) {String} url 链接地址
     * @apiParam (请求体) {String} note 备注
     * @apiParam (请求体) {Number} sort 排序
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"74nqGc","clickCount":1708,"orderCount":8361,"updateUser":"eybiGSxZ9P","updateTime":"jt","pic":"niz6y","sort":6428,"type":2357,"version":"e","url":"S","createTime":"MI","name":"TVWqWOa","startTime":2063178107084,"createUser":"V51f2","id":7080,"endTime":2509708538950,"status":4780}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id
     * @apiSuccess (响应结果) {String} list.name 轮播名称
     * @apiSuccess (响应结果) {Number} list.type 轮播位置：0->PC首页轮播；1->app首页轮播
     * @apiSuccess (响应结果) {String} list.pic 轮播图，图片地址
     * @apiSuccess (响应结果) {Number} list.startTime 轮播开始时间
     * @apiSuccess (响应结果) {Number} list.endTime 轮播结束时间
     * @apiSuccess (响应结果) {Number} list.status 上下线状态：0->下线；1->上线
     * @apiSuccess (响应结果) {Number} list.clickCount 点击数
     * @apiSuccess (响应结果) {Number} list.orderCount 下单数
     * @apiSuccess (响应结果) {String} list.url 链接地址
     * @apiSuccess (响应结果) {String} list.note 备注
     * @apiSuccess (响应结果) {Number} list.sort 排序
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":6961,"pages":3840,"pageSize":6705,"list":[{"note":"ebHn","clickCount":4507,"orderCount":243,"updateUser":"4","updateTime":"kssOgSvFCt","pic":"zafS","sort":207,"type":4759,"version":"jWfy","url":"NG9wIm4iK","createTime":"h2s4qvC","name":"84M","startTime":247572183164,"createUser":"2Dld7R","id":7430,"endTime":2252812915495,"status":7625}],"pageNum":750}
     */
    @ApiOperation("查询轮播图数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<SmsHomeAdvertise> list(@RequestBody SmsHomeAdvertise homeAdvertise,
                                         @RequestParam(value = "pageSize", defaultValue = "3") Integer pageSize,
                                         @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(homeAdvertise);
        return smsHomeAdvertiseServiceImpl.selectPage(pageQO);
    }

    /**
     * @api {POST} /rest/advertise/homeByList homeByList
     * @apiVersion 1.0.0
     * @apiGroup 轮播图管理
     * @apiName homeByList
     * @apiDescription 地址信息
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=3425&pageNum=1190
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {String} name 轮播名称
     * @apiParam (请求体) {Number} type 轮播位置：0->PC首页轮播；1->app首页轮播
     * @apiParam (请求体) {String} pic 轮播图，图片地址
     * @apiParam (请求体) {Number} startTime 轮播开始时间
     * @apiParam (请求体) {Number} endTime 轮播结束时间
     * @apiParam (请求体) {Number} status 上下线状态：0->下线；1->上线
     * @apiParam (请求体) {Number} clickCount 点击数
     * @apiParam (请求体) {Number} orderCount 下单数
     * @apiParam (请求体) {String} url 链接地址
     * @apiParam (请求体) {String} note 备注
     * @apiParam (请求体) {Number} sort 排序
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"b","clickCount":5022,"orderCount":8360,"updateUser":"WILxCsj","updateTime":"wW4","pic":"trow9ZTF4","sort":9761,"type":7647,"version":"H7d8d","url":"RA","createTime":"4m2q","name":"XPxcf6Hy7h","startTime":3691661729675,"createUser":"L91fr","id":8059,"endTime":4115588208189,"status":4533}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id
     * @apiSuccess (响应结果) {String} list.name 轮播名称
     * @apiSuccess (响应结果) {Number} list.type 轮播位置：0->PC首页轮播；1->app首页轮播
     * @apiSuccess (响应结果) {String} list.pic 轮播图，图片地址
     * @apiSuccess (响应结果) {Number} list.startTime 轮播开始时间
     * @apiSuccess (响应结果) {Number} list.endTime 轮播结束时间
     * @apiSuccess (响应结果) {Number} list.status 上下线状态：0->下线；1->上线
     * @apiSuccess (响应结果) {Number} list.clickCount 点击数
     * @apiSuccess (响应结果) {Number} list.orderCount 下单数
     * @apiSuccess (响应结果) {String} list.url 链接地址
     * @apiSuccess (响应结果) {String} list.note 备注
     * @apiSuccess (响应结果) {Number} list.sort 排序
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":291,"pages":4464,"pageSize":3028,"list":[{"note":"b3CjJJro","clickCount":7847,"orderCount":1070,"updateUser":"fK","updateTime":"yqa","pic":"IVwVRirvF","sort":6892,"type":8479,"version":"Z2BSkAz","url":"ttVT","createTime":"slK","name":"HanCXmegKZ","startTime":1246993358943,"createUser":"7tl6nebmw","id":2392,"endTime":2063311696,"status":9411}],"pageNum":2301}
     */
    @ApiOperation("查询轮播图数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/homeByList")
    public PageVO<SmsHomeAdvertise> homeByList(@RequestBody SmsHomeAdvertise homeAdvertise,
                                         @RequestParam(value = "pageSize", defaultValue = "3") Integer pageSize,
                                         @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        return smsHomeAdvertiseServiceImpl.homeByList(pageQO);
    }

    /**
     * @api {POST} /rest/advertise/add add
     * @apiVersion 1.0.0
     * @apiGroup 轮播图管理
     * @apiName add
     * @apiDescription 地址信息
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {String} name 轮播名称
     * @apiParam (请求体) {Number} type 轮播位置：0->PC首页轮播；1->app首页轮播
     * @apiParam (请求体) {String} pic 轮播图，图片地址
     * @apiParam (请求体) {Number} startTime 轮播开始时间
     * @apiParam (请求体) {Number} endTime 轮播结束时间
     * @apiParam (请求体) {Number} status 上下线状态：0->下线；1->上线
     * @apiParam (请求体) {Number} clickCount 点击数
     * @apiParam (请求体) {Number} orderCount 下单数
     * @apiParam (请求体) {String} url 链接地址
     * @apiParam (请求体) {String} note 备注
     * @apiParam (请求体) {Number} sort 排序
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"p0ewP","clickCount":4015,"orderCount":7147,"updateUser":"LmBTFGY","updateTime":"5RssuzVZXZ","pic":"xFeYv6ZK","sort":9133,"type":7742,"version":"Fnu","url":"E9ew0Wo","createTime":"dqM256bp4M","name":"SrEQVWmBe","startTime":161645319535,"createUser":"SVDWlc","id":6849,"endTime":1417907911207,"status":1499}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 3739
     */
    @ApiOperation("轮播图管理：新增")
    @PostMapping("/add")
    public Long add(@RequestBody SmsHomeAdvertise homeAdvertise) throws Exception {
        Assert.notNull(homeAdvertise.getName(), "name is not null [ 收货人名称不能为空 ]");
        return smsHomeAdvertiseServiceImpl.insert(homeAdvertise);
    }

    /**
     * @api {POST} /rest/advertise/update update
     * @apiVersion 1.0.0
     * @apiGroup 轮播图管理
     * @apiName update
     * @apiDescription 地址信息
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {String} name 轮播名称
     * @apiParam (请求体) {Number} type 轮播位置：0->PC首页轮播；1->app首页轮播
     * @apiParam (请求体) {String} pic 轮播图，图片地址
     * @apiParam (请求体) {Number} startTime 轮播开始时间
     * @apiParam (请求体) {Number} endTime 轮播结束时间
     * @apiParam (请求体) {Number} status 上下线状态：0->下线；1->上线
     * @apiParam (请求体) {Number} clickCount 点击数
     * @apiParam (请求体) {Number} orderCount 下单数
     * @apiParam (请求体) {String} url 链接地址
     * @apiParam (请求体) {String} note 备注
     * @apiParam (请求体) {Number} sort 排序
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"WD","clickCount":1061,"orderCount":6961,"updateUser":"ksBsOv","updateTime":"zx","pic":"1tlTBTT","sort":7865,"type":6662,"version":"G","url":"0AQSi9O","createTime":"5ZsxPZ","name":"NsQ7gEQ","startTime":3201660947483,"createUser":"MxhkHxC","id":5958,"endTime":1865649399668,"status":4006}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 4139
     */
    @ApiOperation("轮播图管理：修改")
    @PostMapping("/update")
    public int update(@RequestBody SmsHomeAdvertise homeAdvertise){
        Assert.notNull(homeAdvertise.getId(), "id is not null [ 主键不能为空 ]");
        Assert.notNull(homeAdvertise.getName(), "name is not null [ 收货人名称不能为空 ]");
        return smsHomeAdvertiseServiceImpl.updateByPk(homeAdvertise.getId(),homeAdvertise);
    }

    /**
     * @api {GET} /rest/advertise/delete/{id} delete
     * @apiVersion 1.0.0
     * @apiGroup 轮播图管理
     * @apiName delete
     * @apiDescription 地址信息
     * @apiParam (请求参数) {Number} id
     * @apiParamExample 请求参数示例
     * id=2281
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 4041
     */
    @ApiOperation("轮播图管理：删除")
    @GetMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return smsHomeAdvertiseServiceImpl.deleteByPk(id);
    }

}
