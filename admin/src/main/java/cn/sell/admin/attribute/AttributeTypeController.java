package cn.sell.admin.attribute;

import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.attribute.ProductAttributeType;
import cn.sell.mbg.attribute.service.AttributeTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Stream;

/**
 * @ClassName:AttributeCategory
 * @Description: 商品属性分类
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/3/23 15:14
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/attribute/type")
@Api(tags = "AttributeController - 商品类型管理")
@ApiResponses({
        @ApiResponse(code = 200, message = "请求正常"),
        @ApiResponse(code = 4001, message = "系统异常")
})
public class AttributeTypeController {

    @Autowired
    private AttributeTypeService attributeTypeServiceImpl;

    /**
     * @api {POST} /rest/attribute/category/list list
     * @apiVersion 1.0.0
     * @apiGroup 属性分类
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
    @ApiOperation("类型管理，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<ProductAttributeType> list(@RequestBody ProductAttributeType attributeType,
                                           @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                           @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(attributeType);
        return attributeTypeServiceImpl.selectPage(pageQO);
    }


    /**
     * @api {POST} /rest/attribute/category/list/tree listToTree
     * @apiVersion 1.0.0
     * @apiGroup 属性分类
     * @apiName listToTree
     * @apiDescription 查询返回tree结构
     * @apiSuccess (响应结果) {Array} response
     * @apiSuccess (响应结果) {Number} response.id id
     * @apiSuccess (响应结果) {String} response.name 名称
     * @apiSuccess (响应结果) {Number} response.attributeCount 属性数量
     * @apiSuccess (响应结果) {Number} response.paramCount 参数数量
     * @apiSuccess (响应结果) {String} response.version 版本号
     * @apiSuccess (响应结果) {String} response.createUser 创建人
     * @apiSuccess (响应结果) {String} response.createTime 创建时间
     * @apiSuccess (响应结果) {String} response.updateUser 修改人
     * @apiSuccess (响应结果) {String} response.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * [{"paramCount":9491,"createTime":"ymF","name":"U6JV","attributeCount":6523,"updateUser":"rdTLy3e5","createUser":"BJ1AjV9","updateTime":"AbQcjO","id":6825,"version":"Pcl81"}]
     */
    @ApiOperation("类型管理：查询所有返回tree")
    @PostMapping("/list/tree")
    public List<ProductAttributeType> listToTree() {
        List<ProductAttributeType> productAttributeCategories = attributeTypeServiceImpl.selectAll();
        return productAttributeCategories;
    }

    /**
     * @api {POST} /rest/attribute/category/add add
     * @apiVersion 1.0.0
     * @apiGroup 属性分类
     * @apiName add
     * @apiDescription 属性分类：新增
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {String} name 名称
     * @apiParam (请求体) {Number} attributeCount 属性数量
     * @apiParam (请求体) {Number} paramCount 参数数量
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"paramCount":9046,"createTime":"aJfM","name":"4WYgk","attributeCount":8739,"updateUser":"ZkJg","createUser":"rB7I1cmUW","updateTime":"A6G0","id":484,"version":"Yn5L6ic"}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 6176
     */
    @ApiOperation("类型管理：新增")
    @PostMapping("/add")
    public Long add(@RequestBody ProductAttributeType attributeCategory) throws Exception {
        Assert.notNull(attributeCategory.getName(), "name is not null [ 分类名称不能为空 ]");
        return attributeTypeServiceImpl.insert(attributeCategory);
    }

    /**
     * @api {POST} /rest/attribute/category/update update
     * @apiVersion 1.0.0
     * @apiGroup 属性分类
     * @apiName update
     * @apiDescription 属性分类：修改
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {String} name 名称
     * @apiParam (请求体) {Number} attributeCount 属性数量
     * @apiParam (请求体) {Number} paramCount 参数数量
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"paramCount":178,"createTime":"6","name":"5pgfTw","attributeCount":9334,"updateUser":"r3V","createUser":"64","updateTime":"SPXUggxQZ7","id":1487,"version":"81jLkIc5vG"}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 4326
     */
    @ApiOperation("类型管理：修改")
    @PostMapping("/update")
    public int update(@RequestBody ProductAttributeType attributeCategory) {
        Assert.notNull(attributeCategory.getId(), "id is not null [ 主键不能为空 ]");
        return attributeTypeServiceImpl.updateByPkSelective(attributeCategory.getId(),attributeCategory);
    }

    /**
     * @api {POST} /rest/attribute/category/delete/{id} delete
     * @apiVersion 1.0.0
     * @apiGroup 属性分类
     * @apiName delete
     * @apiDescription 属性分类：删除
     * @apiParam (请求参数) {Number} id
     * @apiParamExample 请求参数示例
     * id=5110
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 3407
     */
    @ApiOperation("类型管理：删除")
    @GetMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return attributeTypeServiceImpl.deleteByPk(id);
    }
}
