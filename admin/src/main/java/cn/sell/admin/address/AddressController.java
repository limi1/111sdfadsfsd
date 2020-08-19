package cn.sell.admin.address;

import cn.sell.comm.lock.annotation.EasyLock;
import cn.sell.comm.lock.model.LockType;
import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.address.UmsUserAddress;
import cn.sell.mbg.address.service.UmsUserAddressService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

/**
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Description: 地址信息控制台
 * @Date: 2020/3/21 20:40
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/address")
@Api(tags = "AddressController - 地址管理")
@ApiResponses({
        @ApiResponse(code = 200, message = "请求正常"),
        @ApiResponse(code = 4001, message = "系统异常")
})
public class AddressController {

    @Autowired
    private UmsUserAddressService umsUserAddressServiceImpl;


    /**
     * @api {POST} /rest/address/list list
     * @apiVersion 1.0.0
     * @apiGroup 地址信息
     * @apiName list
     * @apiDescription 地址信息
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=4043&pageNum=5473
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {Number} userId 会员编号
     * @apiParam (请求体) {String} name 收货人名称
     * @apiParam (请求体) {String} phoneNumber 收货人手机号
     * @apiParam (请求体) {Number} defaultStatus 是否为默认
     * @apiParam (请求体) {String} postCode 邮政编码
     * @apiParam (请求体) {String} province 省份/直辖市
     * @apiParam (请求体) {String} city 城市
     * @apiParam (请求体) {String} region 区
     * @apiParam (请求体) {String} detailAddress 详细地址(街道)
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"city":"8uz","updateUser":"dGX0OFA","updateTime":"DPAxv7Rlg","userId":6122,"version":"2q2WYCmWRf","defaultStatus":9794,"phoneNumber":"twO","province":"KO","createTime":"HQ","name":"aunKO","detailAddress":"sw2AMf7Yb","postCode":"HJ1hbgc","createUser":"zakjwtNb","id":6305,"region":"e539I"}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id
     * @apiSuccess (响应结果) {Number} list.userId 会员编号
     * @apiSuccess (响应结果) {String} list.name 收货人名称
     * @apiSuccess (响应结果) {String} list.phoneNumber 收货人手机号
     * @apiSuccess (响应结果) {Number} list.defaultStatus 是否为默认
     * @apiSuccess (响应结果) {String} list.postCode 邮政编码
     * @apiSuccess (响应结果) {String} list.province 省份/直辖市
     * @apiSuccess (响应结果) {String} list.city 城市
     * @apiSuccess (响应结果) {String} list.region 区
     * @apiSuccess (响应结果) {String} list.detailAddress 详细地址(街道)
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":4742,"pages":6217,"pageSize":7607,"list":[{"city":"aBIVY","updateUser":"F5jl24L1","updateTime":"C8tuNq","userId":5166,"version":"HS8vI","defaultStatus":8151,"phoneNumber":"dCU","province":"MK","createTime":"9uJYMqgH3v","name":"20hGCFkL","detailAddress":"uE8g","postCode":"iKCy","createUser":"fkRdQhtpg5","id":5248,"region":"V1u"}],"pageNum":2514}
     */
    @ApiOperation("地址管理：支持条件、分页、排序查询，不支持模糊查询")
    @PostMapping("/list")
    @EasyLock(name = "order", keys = "#id", lockType = LockType.Fair, waitTime = 120, leaseTime = 10)
    public PageVO<UmsUserAddress> list(@RequestBody UmsUserAddress userAddress,
                                       @RequestParam(value = "orderId", defaultValue = "10") String orderId,
                                       @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                       @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(userAddress);
        return umsUserAddressServiceImpl.selectPage(pageQO);
    }


    /**
     * @api {POST} /rest/address/add add
     * @apiVersion 1.0.0
     * @apiGroup 地址信息
     * @apiName add
     * @apiDescription 地址信息
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {Number} userId 会员编号
     * @apiParam (请求体) {String} name 收货人名称
     * @apiParam (请求体) {String} phoneNumber 收货人手机号
     * @apiParam (请求体) {Number} defaultStatus 是否为默认
     * @apiParam (请求体) {String} postCode 邮政编码
     * @apiParam (请求体) {String} province 省份/直辖市
     * @apiParam (请求体) {String} city 城市
     * @apiParam (请求体) {String} region 区
     * @apiParam (请求体) {String} detailAddress 详细地址(街道)
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"city":"iiuQKt2s5","updateUser":"gCj438","updateTime":"Go443","userId":2938,"version":"923s7r","defaultStatus":5610,"phoneNumber":"nssFW","province":"FU37","createTime":"8Adp5Zswu","name":"9N","detailAddress":"C8xicwoHS","postCode":"AX","createUser":"YTHkvu","id":7728,"region":"xq25LwT"}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 8729
     */
    @ApiOperation("地址管理：新增")
    @PostMapping("/add")
    public Long add(@RequestBody UmsUserAddress userAddress) throws Exception {
        Assert.notNull(userAddress.getPhoneNumber(), "phoneNumber is not null [ 手机号不能为空 ]");
        Assert.notNull(userAddress.getName(), "name is not null [ 收货人名称不能为空 ]");
        Assert.notNull(userAddress.getUserId(), "userId is not null [ 会员编号不能为空 ]");
        Assert.notNull(userAddress.getDetailAddress(), "detailAddress is not null [ 详细地址不能为空 ]");
        return umsUserAddressServiceImpl.insert(userAddress);
    }

    /**
     * @api {POST} /rest/address/update update
     * @apiVersion 1.0.0
     * @apiGroup 地址信息
     * @apiName update
     * @apiDescription 地址信息
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {Number} userId 会员编号
     * @apiParam (请求体) {String} name 收货人名称
     * @apiParam (请求体) {String} phoneNumber 收货人手机号
     * @apiParam (请求体) {Number} defaultStatus 是否为默认
     * @apiParam (请求体) {String} postCode 邮政编码
     * @apiParam (请求体) {String} province 省份/直辖市
     * @apiParam (请求体) {String} city 城市
     * @apiParam (请求体) {String} region 区
     * @apiParam (请求体) {String} detailAddress 详细地址(街道)
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"city":"tzMOjj","updateUser":"0wpC","updateTime":"GXQMyrlky","userId":1907,"version":"oCQ5m","defaultStatus":6183,"phoneNumber":"rlMsDEhQOZ","province":"EBQ4hAqJF2","createTime":"yZNy412V1","name":"uxXVF8kJM","detailAddress":"roQLpjami","postCode":"bXfrVMz","createUser":"2Q","id":3974,"region":"0SveQ"}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 4897
     */
    @ApiOperation("地址管理：修改")
    @PostMapping("/update")
    public int update(@RequestBody UmsUserAddress userAddress) {
        Assert.notNull(userAddress.getId(), "id is not null [ 主键不能为空 ]");
        Assert.notNull(userAddress.getPhoneNumber(), "phoneNumber is not null [ 手机号不能为空 ]");
        Assert.notNull(userAddress.getName(), "name is not null [ 收货人名称不能为空 ]");
        Assert.notNull(userAddress.getUserId(), "userId is not null [ 会员编号不能为空 ]");
        Assert.notNull(userAddress.getDetailAddress(), "detailAddress is not null [ 详细地址不能为空 ]");
        return umsUserAddressServiceImpl.updateByPk(userAddress.getId(), userAddress);
    }

    /**
     * @api {GET} /rest/address/delete/{id} delete
     * @apiVersion 1.0.0
     * @apiGroup 地址信息
     * @apiName delete
     * @apiDescription 地址信息
     * @apiParam (请求参数) {Number} id
     * @apiParamExample 请求参数示例
     * id=6065
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 2764
     */
    @ApiOperation("地址管理：删除")
    @GetMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return umsUserAddressServiceImpl.deleteByPk(id);
    }

}
