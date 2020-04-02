package cn.xyg.admin.attribute;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.attribute.ProductAttributeCategory;
import cn.xyg.mbg.attribute.service.AttributeCategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Stream;

/**
 * @ClassName:AttributeCategory
 * @Description: TODO: 商品属性分类
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/3/23 15:14
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/attribute/category")
@Api(tags = "AttributeController", description = "属性分类管理")
public class AttributeCategoryController {

    @Autowired
    private AttributeCategoryService attributeCategoryServiceImpl;

    /**
     * @api {POST} /rest/attribute/category/list list
     * @apiVersion 1.0.0
     * @apiGroup AttributeCategoryController
     * @apiName list
     * @apiDescription 查询
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=7966&pageNum=6769
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {String} name
     * @apiParam (请求体) {Number} attributeCount
     * @apiParam (请求体) {Number} paramCount
     * @apiParam (请求体) {String} version
     * @apiParam (请求体) {String} createUser
     * @apiParam (请求体) {String} createTime
     * @apiParam (请求体) {String} updateUser
     * @apiParam (请求体) {String} updateTime
     * @apiParamExample 请求体示例
     * {"paramCount":3133,"createTime":"uX4kz","name":"EIzTT4epF","attributeCount":7291,"updateUser":"14ntA8","createUser":"DOkD0oZnq9","updateTime":"HxoQAf","id":8614,"version":"X"}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id
     * @apiSuccess (响应结果) {String} list.name
     * @apiSuccess (响应结果) {Number} list.attributeCount
     * @apiSuccess (响应结果) {Number} list.paramCount
     * @apiSuccess (响应结果) {String} list.version
     * @apiSuccess (响应结果) {String} list.createUser
     * @apiSuccess (响应结果) {String} list.createTime
     * @apiSuccess (响应结果) {String} list.updateUser
     * @apiSuccess (响应结果) {String} list.updateTime
     * @apiSuccessExample 响应结果示例
     * {"total":6983,"pages":9135,"pageSize":8402,"list":[{"paramCount":8874,"createTime":"H1","name":"ekw9vzWXpM","attributeCount":7762,"updateUser":"bfF","createUser":"Gj8J","updateTime":"yZXHt","id":6167,"version":"dMo8rPh"}],"pageNum":5591}
     */
    @ApiOperation("查询属性分类数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<ProductAttributeCategory> list(@RequestBody ProductAttributeCategory attributeCategory,
                                           @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                           @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(attributeCategory);
        return attributeCategoryServiceImpl.selectPage(pageQO);
    }

    @ApiOperation("查询属性分类数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list/tree")
    public List<ProductAttributeCategory> listToTree() {
        List<ProductAttributeCategory> productAttributeCategories = attributeCategoryServiceImpl.selectAll();
        Stream<ProductAttributeCategory> stream = productAttributeCategories.stream();
        return productAttributeCategories;
    }

    @ApiOperation("属性分类数据：新增")
    @PostMapping("/add")
    public Long add(@RequestBody ProductAttributeCategory attributeCategory) throws Exception {
        Assert.notNull(attributeCategory.getName(), "name is not null [ 分类名称不能为空 ]");
        return attributeCategoryServiceImpl.insert(attributeCategory);
    }

    @ApiOperation("属性分类数据：修改")
    @PostMapping("/update")
    public int update(@RequestBody ProductAttributeCategory attributeCategory) {
        Assert.notNull(attributeCategory.getId(), "id is not null [ 主键不能为空 ]");
        return attributeCategoryServiceImpl.updateByPkSelective(attributeCategory.getId(),attributeCategory);
    }

    @ApiOperation("属性分类数据：删除")
    @PostMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return attributeCategoryServiceImpl.deleteByPk(id);
    }
}
