package cn.xyg.admin.sku;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.sku.PmsSkuStock;
import cn.xyg.mbg.sku.service.PmsSkuStockService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
  *@Author: Limi
  *@Contact : qq(2393839633),Email(13924223985@163.com)
  *@Description: TODO: 字典管理
  *@Date: 2020/3/23 9:39
  *@Version: 1.0
  **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/sku")
@Api(tags = "SkuStockController", description = "字典管理（后期不在需要）")
public class SkuStockController {
    @Autowired
    private PmsSkuStockService skuStockServiceImpl;

    /**
     * @api {POST} /rest/sku/list 查询
     * @apiVersion 1.0.0
     * @apiGroup Sku管理
     * @apiName list
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=5582&pageNum=4908
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} productId 商品id
     * @apiParam (请求体) {String} skuCode sku编码
     * @apiParam (请求体) {Number} price 价格
     * @apiParam (请求体) {Number} stock 库存
     * @apiParam (请求体) {Number} lowStock 预警库存
     * @apiParam (请求体) {String} sp1 规格属性1
     * @apiParam (请求体) {String} sp2 规格属性2
     * @apiParam (请求体) {String} sp3 规格属性3
     * @apiParam (请求体) {String} pic 展示图片
     * @apiParam (请求体) {Number} sale 销量
     * @apiParam (请求体) {Number} promotionPrice 单品促销价格
     * @apiParam (请求体) {Number} lockStock 锁定库存
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"lockStock":2031,"productId":8656,"promotionPrice":4883.184322997861,"lowStock":43,"updateUser":"DaH7vQQr3H","updateTime":"vcms7o2","pic":"3zaQVpc","version":"YlP","sale":9666,"sp2":"cEP8XZaegc","sp1":"m","createTime":"UB","price":2911.8941699533875,"sp3":"o6","createUser":"ZiwsZussc","id":1400,"stock":3378,"skuCode":"NhI0TltX8"}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id id
     * @apiSuccess (响应结果) {Number} list.productId 商品id
     * @apiSuccess (响应结果) {String} list.skuCode sku编码
     * @apiSuccess (响应结果) {Number} list.price 价格
     * @apiSuccess (响应结果) {Number} list.stock 库存
     * @apiSuccess (响应结果) {Number} list.lowStock 预警库存
     * @apiSuccess (响应结果) {String} list.sp1 规格属性1
     * @apiSuccess (响应结果) {String} list.sp2 规格属性2
     * @apiSuccess (响应结果) {String} list.sp3 规格属性3
     * @apiSuccess (响应结果) {String} list.pic 展示图片
     * @apiSuccess (响应结果) {Number} list.sale 销量
     * @apiSuccess (响应结果) {Number} list.promotionPrice 单品促销价格
     * @apiSuccess (响应结果) {Number} list.lockStock 锁定库存
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":5444,"pages":3445,"pageSize":7630,"list":[{"lockStock":785,"productId":753,"promotionPrice":4766.73195456524,"lowStock":3821,"updateUser":"GmgaR1cm","updateTime":"AJys","pic":"ACK5hN","version":"DGx","sale":1009,"sp2":"IYAAPii","sp1":"G","createTime":"wsG8Tsile","price":496.1382073508913,"sp3":"BVyHU","createUser":"0Gd2B7M","id":5253,"stock":9566,"skuCode":"SY2q7f"}],"pageNum":3446}
     */
    @ApiOperation("查询字典表数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<PmsSkuStock> list(@RequestBody PmsSkuStock skuStock,
                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(skuStock);
        return skuStockServiceImpl.selectPage(pageQO);
    }

    /**
     * @api {POST} /rest/sku/add 新增
     * @apiVersion 1.0.0
     * @apiGroup Sku管理
     * @apiName add
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} productId 商品id
     * @apiParam (请求体) {String} skuCode sku编码
     * @apiParam (请求体) {Number} price 价格
     * @apiParam (请求体) {Number} stock 库存
     * @apiParam (请求体) {Number} lowStock 预警库存
     * @apiParam (请求体) {String} sp1 规格属性1
     * @apiParam (请求体) {String} sp2 规格属性2
     * @apiParam (请求体) {String} sp3 规格属性3
     * @apiParam (请求体) {String} pic 展示图片
     * @apiParam (请求体) {Number} sale 销量
     * @apiParam (请求体) {Number} promotionPrice 单品促销价格
     * @apiParam (请求体) {Number} lockStock 锁定库存
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"lockStock":2593,"productId":312,"promotionPrice":9341.598351317793,"lowStock":437,"updateUser":"Flj","updateTime":"5eQEl6K9q","pic":"2NoJ5","version":"lT2a","sale":3068,"sp2":"sCVwC0P","sp1":"ZAQJ4bwz","createTime":"hs80","price":6231.357386191584,"sp3":"t","createUser":"o0YEbQ","id":8083,"stock":6366,"skuCode":"t"}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 8496
     */
    @ApiOperation("字典表数据：新增")
    @PostMapping("/add")
    public Long add(@RequestBody PmsSkuStock skuStock) throws Exception {
//        Assert.notNull(skuStock.get(), "code is not null [ 字典编码不能为空 ]");
        return skuStockServiceImpl.insert(skuStock);
    }

    /**
     * @api {POST} /rest/sku/update 修改
     * @apiVersion 1.0.0
     * @apiGroup Sku管理
     * @apiName update
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} productId 商品id
     * @apiParam (请求体) {String} skuCode sku编码
     * @apiParam (请求体) {Number} price 价格
     * @apiParam (请求体) {Number} stock 库存
     * @apiParam (请求体) {Number} lowStock 预警库存
     * @apiParam (请求体) {String} sp1 规格属性1
     * @apiParam (请求体) {String} sp2 规格属性2
     * @apiParam (请求体) {String} sp3 规格属性3
     * @apiParam (请求体) {String} pic 展示图片
     * @apiParam (请求体) {Number} sale 销量
     * @apiParam (请求体) {Number} promotionPrice 单品促销价格
     * @apiParam (请求体) {Number} lockStock 锁定库存
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"lockStock":1406,"productId":3012,"promotionPrice":8437.948741976454,"lowStock":7104,"updateUser":"OgsMmVg","updateTime":"oqhh","pic":"0EEnxmI","version":"xg","sale":153,"sp2":"Go","sp1":"TrjNC","createTime":"nbrI","price":7395.242444065941,"sp3":"Dg","createUser":"BTHvl1sc9","id":2313,"stock":6838,"skuCode":"sKTe68MS5"}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 9837
     */
    @ApiOperation("字典表数据：修改")
    @PostMapping("/update")
    public int update(@RequestBody PmsSkuStock skuStock) throws Exception {
//        Assert.notNull(sysDict.getId(), "id is not null [ 主键不能为空 ]");
        return skuStockServiceImpl.updateByPkSelective(skuStock.getId(),skuStock);
    }
}
