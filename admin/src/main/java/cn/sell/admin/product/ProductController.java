package cn.sell.admin.product;

import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.product.PmsProduct;
import cn.sell.mbg.product.service.PmsProductService;
import cn.sell.mbg.product.view.PmsProductParam;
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
 * @Description: TODO: 商品管理
 * @Date: 2020/3/23 9:39
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/product")
@Api(tags = "ProductController - 商品管理")
@ApiResponses({
        @ApiResponse(code = 200, message = "请求正常"),
        @ApiResponse(code = 4001, message = "系统异常")
})
public class ProductController {
    @Autowired
    private PmsProductService productService;

    /**
     * @api {POST} /rest/product/list list
     * @apiVersion 1.0.0
     * @apiGroup 商品管理
     * @apiName 查询
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=9294&pageNum=718
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} brandId 品牌id
     * @apiParam (请求体) {Number} productCategoryId 品牌分类id
     * @apiParam (请求体) {Number} feightTemplateId 运费模版id
     * @apiParam (请求体) {Number} productAttributeCategoryId 品牌属性分类id
     * @apiParam (请求体) {String} name 商品名称
     * @apiParam (请求体) {String} pic 图片
     * @apiParam (请求体) {String} productSn 货号
     * @apiParam (请求体) {Number} publishStatus 上架状态：0->下架；1->上架
     * @apiParam (请求体) {Number} newStatus 新品状态:0->不是新品；1->新品
     * @apiParam (请求体) {Number} recommandStatus 推荐状态；0->不推荐；1->推荐
     * @apiParam (请求体) {Number} verifyStatus 审核状态：0->未审核；1->审核通过
     * @apiParam (请求体) {Number} sort 排序
     * @apiParam (请求体) {Number} sale 销量
     * @apiParam (请求体) {Number} price 价格
     * @apiParam (请求体) {Number} promotionPrice 促销价格
     * @apiParam (请求体) {Number} giftGrowth 赠送的成长值
     * @apiParam (请求体) {Number} giftPoint 赠送的积分
     * @apiParam (请求体) {Number} usePointLimit 限制使用的积分数
     * @apiParam (请求体) {String} subTitle 副标题
     * @apiParam (请求体) {String} description 商品描述
     * @apiParam (请求体) {Number} originalPrice 市场价
     * @apiParam (请求体) {Number} stock 库存
     * @apiParam (请求体) {Number} lowStock 库存预警值
     * @apiParam (请求体) {String} unit 单位
     * @apiParam (请求体) {Number} weight 商品重量，默认为克
     * @apiParam (请求体) {Number} previewStatus 是否为预告商品：0->不是；1->是
     * @apiParam (请求体) {String} serviceIds 以逗号分割的产品服务：1->无忧退货；2->快速退款；3->免费包邮
     * @apiParam (请求体) {String} keywords 关键字
     * @apiParam (请求体) {String} note 备注
     * @apiParam (请求体) {String} albumPics 画册图片，连产品图片限制为5张，以逗号分割
     * @apiParam (请求体) {String} detailTitle 详情标题
     * @apiParam (请求体) {String} detailDesc 详情描述
     * @apiParam (请求体) {String} detailHtml 产品详情网页内容
     * @apiParam (请求体) {String} detailMobileHtml 移动端网页详情
     * @apiParam (请求体) {Number} promotionStartTime 促销开始时间
     * @apiParam (请求体) {Number} promotionEndTime 促销结束时间
     * @apiParam (请求体) {Number} promotionPerLimit 活动限购数量
     * @apiParam (请求体) {Number} promotionType 促销类型：0->没有促销使用原价;1->使用促销价；2->使用会员价；3->使用阶梯价格；4->使用满减价格；5->限时购
     * @apiParam (请求体) {String} productCategoryName 产品分类名称
     * @apiParam (请求体) {String} brandName 品牌名称
     * @apiParam (请求体) {Number} deleteStatus 删除状态：0->未删除；1->已删除
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"q2xG1","newStatus":8766,"originalPrice":4833.404713585017,"keywords":"p3Ssa","promotionPrice":2753.7586842531705,"productCategoryName":"OocBT0j","feightTemplateId":5019,"description":"o2dc2","lowStock":8652,"pic":"BqloQipbM6","productCategoryId":1982,"recommandStatus":1269,"verifyStatus":9323,"subTitle":"e9pAP","price":1510.6463901445532,"usePointLimit":1582,"deleteStatus":3733,"id":6390,"giftGrowth":9855,"stock":7210,"publishStatus":2420,"promotionType":3841,"brandName":"BNLmim","productSn":"FBVW","albumPics":"DQlu","productAttributeCategoryId":2168,"promotionStartTime":1679274141000,"weight":5001.000711894837,"detailTitle":"yWgurFG","updateUser":"pjh","detailHtml":"O47RwHGfl","updateTime":"fPHOwcdtc","sort":7398,"giftPoint":2075,"version":"K0D","promotionPerLimit":9502,"detailDesc":"Ky","sale":6968,"unit":"rqK2","serviceIds":"r3Mcn","detailMobileHtml":"IH","createTime":"QiVFsiDCb","brandId":1774,"name":"aUr6zE8pag","previewStatus":8388,"createUser":"TpiRG2Ww","promotionEndTime":226164435400}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id id
     * @apiSuccess (响应结果) {Number} list.brandId 品牌id
     * @apiSuccess (响应结果) {Number} list.productCategoryId 品牌分类id
     * @apiSuccess (响应结果) {Number} list.feightTemplateId 运费模版id
     * @apiSuccess (响应结果) {Number} list.productAttributeCategoryId 品牌属性分类id
     * @apiSuccess (响应结果) {String} list.name 商品名称
     * @apiSuccess (响应结果) {String} list.pic 图片
     * @apiSuccess (响应结果) {String} list.productSn 货号
     * @apiSuccess (响应结果) {Number} list.publishStatus 上架状态：0->下架；1->上架
     * @apiSuccess (响应结果) {Number} list.newStatus 新品状态:0->不是新品；1->新品
     * @apiSuccess (响应结果) {Number} list.recommandStatus 推荐状态；0->不推荐；1->推荐
     * @apiSuccess (响应结果) {Number} list.verifyStatus 审核状态：0->未审核；1->审核通过
     * @apiSuccess (响应结果) {Number} list.sort 排序
     * @apiSuccess (响应结果) {Number} list.sale 销量
     * @apiSuccess (响应结果) {Number} list.price 价格
     * @apiSuccess (响应结果) {Number} list.promotionPrice 促销价格
     * @apiSuccess (响应结果) {Number} list.giftGrowth 赠送的成长值
     * @apiSuccess (响应结果) {Number} list.giftPoint 赠送的积分
     * @apiSuccess (响应结果) {Number} list.usePointLimit 限制使用的积分数
     * @apiSuccess (响应结果) {String} list.subTitle 副标题
     * @apiSuccess (响应结果) {String} list.description 商品描述
     * @apiSuccess (响应结果) {Number} list.originalPrice 市场价
     * @apiSuccess (响应结果) {Number} list.stock 库存
     * @apiSuccess (响应结果) {Number} list.lowStock 库存预警值
     * @apiSuccess (响应结果) {String} list.unit 单位
     * @apiSuccess (响应结果) {Number} list.weight 商品重量，默认为克
     * @apiSuccess (响应结果) {Number} list.previewStatus 是否为预告商品：0->不是；1->是
     * @apiSuccess (响应结果) {String} list.serviceIds 以逗号分割的产品服务：1->无忧退货；2->快速退款；3->免费包邮
     * @apiSuccess (响应结果) {String} list.keywords 关键字
     * @apiSuccess (响应结果) {String} list.note 备注
     * @apiSuccess (响应结果) {String} list.albumPics 画册图片，连产品图片限制为5张，以逗号分割
     * @apiSuccess (响应结果) {String} list.detailTitle 详情标题
     * @apiSuccess (响应结果) {String} list.detailDesc 详情描述
     * @apiSuccess (响应结果) {String} list.detailHtml 产品详情网页内容
     * @apiSuccess (响应结果) {String} list.detailMobileHtml 移动端网页详情
     * @apiSuccess (响应结果) {Number} list.promotionStartTime 促销开始时间
     * @apiSuccess (响应结果) {Number} list.promotionEndTime 促销结束时间
     * @apiSuccess (响应结果) {Number} list.promotionPerLimit 活动限购数量
     * @apiSuccess (响应结果) {Number} list.promotionType 促销类型：0->没有促销使用原价;1->使用促销价；2->使用会员价；3->使用阶梯价格；4->使用满减价格；5->限时购
     * @apiSuccess (响应结果) {String} list.productCategoryName 产品分类名称
     * @apiSuccess (响应结果) {String} list.brandName 品牌名称
     * @apiSuccess (响应结果) {Number} list.deleteStatus 删除状态：0->未删除；1->已删除
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":6675,"pages":2562,"pageSize":57,"list":[{"note":"8StDvbPQuS","newStatus":2691,"originalPrice":1125.314375336548,"keywords":"VI62Hq","promotionPrice":8208.9435249092,"productCategoryName":"OOp","feightTemplateId":7979,"description":"pAW420qzj","lowStock":9693,"pic":"vm","productCategoryId":8076,"recommandStatus":5276,"verifyStatus":2720,"subTitle":"xnhfEKZx","price":5871.142428200869,"usePointLimit":798,"deleteStatus":9402,"id":3361,"giftGrowth":1419,"stock":8683,"publishStatus":3423,"promotionType":7142,"brandName":"yT","productSn":"L4PdAI","albumPics":"pgMLlofY","productAttributeCategoryId":548,"promotionStartTime":713433669960,"weight":4750.01873044824,"detailTitle":"BgEiP","updateUser":"Lu8Qa","detailHtml":"5a","updateTime":"ZNLOlBf","sort":2313,"giftPoint":3120,"version":"IjF4IaWr0","promotionPerLimit":9145,"detailDesc":"61Uv2sR","sale":2922,"unit":"S","serviceIds":"ih0","detailMobileHtml":"K","createTime":"UP","brandId":2338,"name":"1AFJQ4","previewStatus":7924,"createUser":"ZLp","promotionEndTime":620145863815}],"pageNum":1417}
     */
    @ApiOperation("查询商品表数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<PmsProduct> list(@RequestBody PmsProduct product,
                                   @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                   @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        product.getDeleteStatus();
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(product);
        pageQO.setOrderBy("create_time DESC, sort ASC");
        return productService.selectPage(pageQO);
    }

    @ApiOperation("商品表数据:获取商品")
    @GetMapping("/get/{id}")
    public PmsProductParam getProductById(@PathVariable("id") Long id) throws Exception {
        return productService.getProductById(id);
    }

    @ApiOperation("商品表数据:添加商品")
    @PostMapping("/create")
    public PmsProduct create(@RequestBody PmsProductParam pmsProductParam) throws Exception {
        return productService.create(pmsProductParam);
    }

    /**
     * @api {POST} /rest/product/add 新增
     * @apiVersion 1.0.0
     * @apiGroup 商品管理
     * @apiName add
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} brandId 品牌id
     * @apiParam (请求体) {Number} productCategoryId 品牌分类id
     * @apiParam (请求体) {Number} feightTemplateId 运费模版id
     * @apiParam (请求体) {Number} productAttributeCategoryId 品牌属性分类id
     * @apiParam (请求体) {String} name 商品名称
     * @apiParam (请求体) {String} pic 图片
     * @apiParam (请求体) {String} productSn 货号
     * @apiParam (请求体) {Number} publishStatus 上架状态：0->下架；1->上架
     * @apiParam (请求体) {Number} newStatus 新品状态:0->不是新品；1->新品
     * @apiParam (请求体) {Number} recommandStatus 推荐状态；0->不推荐；1->推荐
     * @apiParam (请求体) {Number} verifyStatus 审核状态：0->未审核；1->审核通过
     * @apiParam (请求体) {Number} sort 排序
     * @apiParam (请求体) {Number} sale 销量
     * @apiParam (请求体) {Number} price 价格
     * @apiParam (请求体) {Number} promotionPrice 促销价格
     * @apiParam (请求体) {Number} giftGrowth 赠送的成长值
     * @apiParam (请求体) {Number} giftPoint 赠送的积分
     * @apiParam (请求体) {Number} usePointLimit 限制使用的积分数
     * @apiParam (请求体) {String} subTitle 副标题
     * @apiParam (请求体) {String} description 商品描述
     * @apiParam (请求体) {Number} originalPrice 市场价
     * @apiParam (请求体) {Number} stock 库存
     * @apiParam (请求体) {Number} lowStock 库存预警值
     * @apiParam (请求体) {String} unit 单位
     * @apiParam (请求体) {Number} weight 商品重量，默认为克
     * @apiParam (请求体) {Number} previewStatus 是否为预告商品：0->不是；1->是
     * @apiParam (请求体) {String} serviceIds 以逗号分割的产品服务：1->无忧退货；2->快速退款；3->免费包邮
     * @apiParam (请求体) {String} keywords 关键字
     * @apiParam (请求体) {String} note 备注
     * @apiParam (请求体) {String} albumPics 画册图片，连产品图片限制为5张，以逗号分割
     * @apiParam (请求体) {String} detailTitle 详情标题
     * @apiParam (请求体) {String} detailDesc 详情描述
     * @apiParam (请求体) {String} detailHtml 产品详情网页内容
     * @apiParam (请求体) {String} detailMobileHtml 移动端网页详情
     * @apiParam (请求体) {Number} promotionStartTime 促销开始时间
     * @apiParam (请求体) {Number} promotionEndTime 促销结束时间
     * @apiParam (请求体) {Number} promotionPerLimit 活动限购数量
     * @apiParam (请求体) {Number} promotionType 促销类型：0->没有促销使用原价;1->使用促销价；2->使用会员价；3->使用阶梯价格；4->使用满减价格；5->限时购
     * @apiParam (请求体) {String} productCategoryName 产品分类名称
     * @apiParam (请求体) {String} brandName 品牌名称
     * @apiParam (请求体) {Number} deleteStatus 删除状态：0->未删除；1->已删除
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"gtef","newStatus":6155,"originalPrice":4746.462483576931,"keywords":"VX","promotionPrice":5468.874948972637,"productCategoryName":"KGifULe7","feightTemplateId":9164,"description":"WV7hm1","lowStock":5047,"pic":"JGEkkE","productCategoryId":2965,"recommandStatus":8216,"verifyStatus":9212,"subTitle":"PnunU1R","price":4930.573080492335,"usePointLimit":41,"deleteStatus":8221,"id":7847,"giftGrowth":7520,"stock":9236,"publishStatus":191,"promotionType":1064,"brandName":"NccGchxq","productSn":"WSBcrKs","albumPics":"rEegAAhSo","productAttributeCategoryId":4825,"promotionStartTime":3470809214767,"weight":6271.012884715087,"detailTitle":"ffZ85yzteg","updateUser":"XfMjJ4T9","detailHtml":"NQcbyl43JM","updateTime":"S2","sort":5619,"giftPoint":5173,"version":"MMx7rcUk7","promotionPerLimit":7276,"detailDesc":"wCj","sale":5139,"unit":"Gi","serviceIds":"yFT","detailMobileHtml":"WC253","createTime":"FLtQYa","brandId":7002,"name":"9eT8G7fy","previewStatus":4494,"createUser":"FpKx7xM6","promotionEndTime":2641102692229}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 8241
     * @return
     */
//    @ApiOperation("商品表数据：新增")
//    @PostMapping("/add")
//    public Long add(@RequestBody PmsProduct product) throws Exception {
//        Assert.notNull(product.getName(), "name is not null [ 商品编码不能为空 ]");
//        return productService.insert(product);
//    }

    @ApiOperation("商品表数据：只修改商品表数据")
    @PostMapping("/update")
    public int update(@RequestBody PmsProduct product) {
        Assert.notNull(product.getId(), "id is not null [ 主键不能为空 ]");
        return productService.updateByPkSelective(product.getId(),product);
    }


    /**
     * @api {POST} /rest/product/update 修改
     * @apiVersion 1.0.0
     * @apiGroup 商品管理
     * @apiName update
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} brandId 品牌id
     * @apiParam (请求体) {Number} productCategoryId 品牌分类id
     * @apiParam (请求体) {Number} feightTemplateId 运费模版id
     * @apiParam (请求体) {Number} productAttributeCategoryId 品牌属性分类id
     * @apiParam (请求体) {String} name 商品名称
     * @apiParam (请求体) {String} pic 图片
     * @apiParam (请求体) {String} productSn 货号
     * @apiParam (请求体) {Number} publishStatus 上架状态：0->下架；1->上架
     * @apiParam (请求体) {Number} newStatus 新品状态:0->不是新品；1->新品
     * @apiParam (请求体) {Number} recommandStatus 推荐状态；0->不推荐；1->推荐
     * @apiParam (请求体) {Number} verifyStatus 审核状态：0->未审核；1->审核通过
     * @apiParam (请求体) {Number} sort 排序
     * @apiParam (请求体) {Number} sale 销量
     * @apiParam (请求体) {Number} price 价格
     * @apiParam (请求体) {Number} promotionPrice 促销价格
     * @apiParam (请求体) {Number} giftGrowth 赠送的成长值
     * @apiParam (请求体) {Number} giftPoint 赠送的积分
     * @apiParam (请求体) {Number} usePointLimit 限制使用的积分数
     * @apiParam (请求体) {String} subTitle 副标题
     * @apiParam (请求体) {String} description 商品描述
     * @apiParam (请求体) {Number} originalPrice 市场价
     * @apiParam (请求体) {Number} stock 库存
     * @apiParam (请求体) {Number} lowStock 库存预警值
     * @apiParam (请求体) {String} unit 单位
     * @apiParam (请求体) {Number} weight 商品重量，默认为克
     * @apiParam (请求体) {Number} previewStatus 是否为预告商品：0->不是；1->是
     * @apiParam (请求体) {String} serviceIds 以逗号分割的产品服务：1->无忧退货；2->快速退款；3->免费包邮
     * @apiParam (请求体) {String} keywords 关键字
     * @apiParam (请求体) {String} note 备注
     * @apiParam (请求体) {String} albumPics 画册图片，连产品图片限制为5张，以逗号分割
     * @apiParam (请求体) {String} detailTitle 详情标题
     * @apiParam (请求体) {String} detailDesc 详情描述
     * @apiParam (请求体) {String} detailHtml 产品详情网页内容
     * @apiParam (请求体) {String} detailMobileHtml 移动端网页详情
     * @apiParam (请求体) {Number} promotionStartTime 促销开始时间
     * @apiParam (请求体) {Number} promotionEndTime 促销结束时间
     * @apiParam (请求体) {Number} promotionPerLimit 活动限购数量
     * @apiParam (请求体) {Number} promotionType 促销类型：0->没有促销使用原价;1->使用促销价；2->使用会员价；3->使用阶梯价格；4->使用满减价格；5->限时购
     * @apiParam (请求体) {String} productCategoryName 产品分类名称
     * @apiParam (请求体) {String} brandName 品牌名称
     * @apiParam (请求体) {Number} deleteStatus 删除状态：0->未删除；1->已删除
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"o9xCiu0cI","newStatus":8452,"originalPrice":5046.2155012817075,"keywords":"HWig","promotionPrice":6289.582114495689,"productCategoryName":"EDt3","feightTemplateId":7069,"description":"5Rh4SP4","lowStock":9436,"pic":"F","productCategoryId":7658,"recommandStatus":4682,"verifyStatus":6681,"subTitle":"h","price":9067.205936306367,"usePointLimit":6010,"deleteStatus":7020,"id":7180,"giftGrowth":5416,"stock":6827,"publishStatus":8781,"promotionType":5301,"brandName":"0e","productSn":"mlrOxAqz","albumPics":"AnAhtcKy6k","productAttributeCategoryId":6621,"promotionStartTime":1819942751205,"weight":788.6988147132756,"detailTitle":"IXBLcK3K","updateUser":"wbZ","detailHtml":"vTbH","updateTime":"kCMmGwTOY","sort":9525,"giftPoint":7369,"version":"9ufMz9QC","promotionPerLimit":8793,"detailDesc":"iu","sale":219,"unit":"NLIp","serviceIds":"senKv","detailMobileHtml":"7Cyh","createTime":"TujD6cqX","brandId":1897,"name":"np6","previewStatus":3193,"createUser":"PjZVytRh","promotionEndTime":3001992393368}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 6617
     */
    @ApiOperation("商品表数据：修改所有关联数据")
    @PostMapping("/update/{id}")
    public boolean update(@PathVariable("id") Long id,@RequestBody PmsProductParam pmsProductParam) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return productService.updateProduct(pmsProductParam);
    }

    @ApiOperation("商品表数据：根据商品id删除商品")
    @PostMapping("/delete/{id}")
    public boolean delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return productService.deleteProduct(id);
    }

    @ApiOperation("商品表数据：逻辑删除")
    @PostMapping("/deleteStatus")
    public int deleteStatus(Long id,Integer deleteStatus)  {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        PmsProduct pmsProduct = new PmsProduct();
        pmsProduct.setId(id);
        pmsProduct.setDeleteStatus(deleteStatus);
        return productService.updateByPkSelective(id,pmsProduct);
    }

}
