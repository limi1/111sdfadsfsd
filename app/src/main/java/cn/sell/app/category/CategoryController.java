package cn.sell.app.category;

import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.category.PmsProductCategory;
import cn.sell.mbg.category.service.PmsProductCategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @ClassName:CategoryController
 * @Description: TODO: 商品分类，
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/3/23 11:52
 * @Version: 1.0
 **/
@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/product/category")
@Api(tags = "CategoryController - 商品分类")
@ApiResponses({
        @ApiResponse(code = 200, message = "请求正常"),
        @ApiResponse(code = 4001, message = "系统异常")
})
public class CategoryController {

    @Autowired
    private PmsProductCategoryService productCategoryServiceImpl;

    /**
     * @api {POST} /rest/category/list 查询
     * @apiVersion 1.0.0
     * @apiGroup 商品分类管理
     * @apiName list
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=9154&pageNum=6249
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} parentId 上级分类的编号：0表示一级分类
     * @apiParam (请求体) {String} name 名称
     * @apiParam (请求体) {Number} level 分类级别：0->1级；1->2级
     * @apiParam (请求体) {Number} productCount 商品数量
     * @apiParam (请求体) {String} productUnit 商品单位
     * @apiParam (请求体) {Number} navStatus 是否显示在导航栏：0->不显示；1->显示
     * @apiParam (请求体) {Number} showStatus 显示状态：0->不显示；1->显示
     * @apiParam (请求体) {Number} sort 排序
     * @apiParam (请求体) {String} icon 图标
     * @apiParam (请求体) {String} keywords 关键字
     * @apiParam (请求体) {String} description 描述
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"keywords":"j7u","level":1765,"icon":"7SxSGLD","description":"0K9AsQ","updateUser":"49P","showStatus":8784,"updateTime":"g4a3oj","productUnit":"4ByT","sort":7959,"productCount":1756,"version":"5","parentId":5077,"createTime":"WMK4GZ9sf","name":"SV","createUser":"WRwDjhXNb9","id":9925,"navStatus":2873}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id id
     * @apiSuccess (响应结果) {Number} list.parentId 上级分类的编号：0表示一级分类
     * @apiSuccess (响应结果) {String} list.name 名称
     * @apiSuccess (响应结果) {Number} list.level 分类级别：0->1级；1->2级
     * @apiSuccess (响应结果) {Number} list.productCount 商品数量
     * @apiSuccess (响应结果) {String} list.productUnit 商品单位
     * @apiSuccess (响应结果) {Number} list.navStatus 是否显示在导航栏：0->不显示；1->显示
     * @apiSuccess (响应结果) {Number} list.showStatus 显示状态：0->不显示；1->显示
     * @apiSuccess (响应结果) {Number} list.sort 排序
     * @apiSuccess (响应结果) {String} list.icon 图标
     * @apiSuccess (响应结果) {String} list.keywords 关键字
     * @apiSuccess (响应结果) {String} list.description 描述
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":5384,"pages":2963,"pageSize":7986,"list":[{"keywords":"Z","level":9700,"icon":"I","description":"MKd","updateUser":"dwAPUeSVX","showStatus":397,"updateTime":"hqzOv","productUnit":"s6A4Kspu","sort":9785,"productCount":1674,"version":"xJ3Ox","parentId":4839,"createTime":"EVHqKzIi6","name":"8","createUser":"XEQf5DD","id":9191,"navStatus":8502}],"pageNum":2072}
     */
    @ApiOperation("查询商品分类数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<PmsProductCategory> list(@RequestBody PmsProductCategory productCategory,
                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(productCategory);
        return productCategoryServiceImpl.selectPage(pageQO);
    }

    @ApiOperation("查询商品分类数据：返回tree")
    @PostMapping("/tree")
    public List<PmsProductCategory> toTree() throws Exception {
        return productCategoryServiceImpl.toTree();
    }
}
