package cn.sell.admin.pms.attribute;

import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.pms.attribute.ProductAttributeSpec;
import cn.sell.mbg.pms.attribute.service.AttributeSpecService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName:AttributeCategory
 * @Description: 商品规格
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/3/23 15:14
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/attribute/spec")
@Api(tags = "attributeController - 商品规格")
@ApiResponses({
        @ApiResponse(code = 200, message = "请求正常"),
        @ApiResponse(code = 4001, message = "系统异常")
})
public class AttributeSpecController {

    @Autowired
    private AttributeSpecService attributeSpecServiceImpl;

    /**
     * @api {POST} /rest/attribute/list 查询属性数据
     * @apiVersion 1.0.0
     * @apiGroup 商品属性管理
     * @apiName list
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum;
     * @apiParamExample 请求参数示例
     * pageSize=4990&pageNum=4296
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} productAttributeCategoryId 商品属性分类id
     * @apiParam (请求体) {String} name 名称
     * @apiParam (请求体) {Number} selectType 属性选择类型：0->唯一；1->单选；2->多选；对应属性和参数意义不同；
     * @apiParam (请求体) {Number} inputType 属性录入方式：0->手工录入；1->从列表中选取
     * @apiParam (请求体) {String} inputList 可选值列表，以逗号隔开；
     * @apiParam (请求体) {Number} sort 排序字段：最高的可以单独上传图片;
     * @apiParam (请求体) {Number} filterType 分类筛选样式：1->普通；1->颜色
     * @apiParam (请求体) {Number} searchType 检索类型；0->不需要进行检索；1->关键字检索；2->范围检索
     * @apiParam (请求体) {Number} relatedStatus 相同属性产品是否关联；0->不关联；1->关联
     * @apiParam (请求体) {Number} handAddStatus 是否支持手动新增；0->不支持；1->支持
     * @apiParam (请求体) {Number} type 属性的类型；0->规格；1->参数
     * @apiParam (请求体) {String} version
     * @apiParam (请求体) {String} createUser
     * @apiParam (请求体) {String} createTime
     * @apiParam (请求体) {String} updateUser
     * @apiParam (请求体) {String} updateTime
     * @apiParamExample 请求体示例
     * {"relatedStatus":7162,"productAttributeCategoryId":4974,"searchType":9852,"updateUser":"rwx4zd","updateTime":"sto","sort":197,"type":7162,"version":"e9","inputList":"XfRzDv7","handAddStatus":950,"createTime":"QilxRjIXl","name":"MZ0ApIVIC2","selectType":5193,"inputType":1110,"createUser":"kbkqoJV","id":3208,"filterType":9683}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id id
     * @apiSuccess (响应结果) {Number} list.productAttributeCategoryId 商品属性分类id
     * @apiSuccess (响应结果) {String} list.name 名称
     * @apiSuccess (响应结果) {Number} list.selectType 属性选择类型：0->唯一；1->单选；2->多选；对应属性和参数意义不同；
     * @apiSuccess (响应结果) {Number} list.inputType 属性录入方式：0->手工录入；1->从列表中选取
     * @apiSuccess (响应结果) {String} list.inputList 可选值列表，以逗号隔开
     * @apiSuccess (响应结果) {Number} list.sort 排序字段：最高的可以单独上传图片
     * @apiSuccess (响应结果) {Number} list.filterType 分类筛选样式：1->普通；1->颜色
     * @apiSuccess (响应结果) {Number} list.searchType 检索类型；0->不需要进行检索；1->关键字检索；2->范围检索
     * @apiSuccess (响应结果) {Number} list.relatedStatus 相同属性产品是否关联；0->不关联；1->关联
     * @apiSuccess (响应结果) {Number} list.handAddStatus 是否支持手动新增；0->不支持；1->支持
     * @apiSuccess (响应结果) {Number} list.type 属性的类型；0->规格；1->参数
     * @apiSuccess (响应结果) {String} list.version
     * @apiSuccess (响应结果) {String} list.createUser
     * @apiSuccess (响应结果) {String} list.createTime
     * @apiSuccess (响应结果) {String} list.updateUser
     * @apiSuccess (响应结果) {String} list.updateTime
     * @apiSuccessExample 响应结果示例
     * {"total":9023,"pages":186,"pageSize":4614,"list":[{"relatedStatus":3344,"productAttributeCategoryId":1606,"searchType":9692,"updateUser":"t","updateTime":"msvaYAVFc","sort":2109,"type":1814,"version":"8IB4L","inputList":"byYQEv","handAddStatus":3567,"createTime":"0ghk","name":"6CrYV8","selectType":7811,"inputType":7647,"createUser":"U7y","id":8198,"filterType":4836}],"pageNum":7334}
     */
    @ApiOperation("查询商品规格：支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<ProductAttributeSpec> list(@RequestBody ProductAttributeSpec attributeSpec,
                                             @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                             @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(attributeSpec);
        return attributeSpecServiceImpl.selectPage(pageQO);
    }


    /**
     * @api {POST} /rest/attribute/add add
     * @apiVersion 1.0.0
     * @apiGroup 商品属性管理
     * @apiName add
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} productAttributeCategoryId 商品属性分类id
     * @apiParam (请求体) {String} name 名称
     * @apiParam (请求体) {Number} selectType 属性选择类型：0->唯一；1->单选；2->多选；对应属性和参数意义不同；
     * @apiParam (请求体) {Number} inputType 属性录入方式：0->手工录入；1->从列表中选取
     * @apiParam (请求体) {String} inputList 可选值列表，以逗号隔开
     * @apiParam (请求体) {Number} sort 排序字段：最高的可以单独上传图片
     * @apiParam (请求体) {Number} filterType 分类筛选样式：1->普通；1->颜色
     * @apiParam (请求体) {Number} searchType 检索类型；0->不需要进行检索；1->关键字检索；2->范围检索
     * @apiParam (请求体) {Number} relatedStatus 相同属性产品是否关联；0->不关联；1->关联
     * @apiParam (请求体) {Number} handAddStatus 是否支持手动新增；0->不支持；1->支持
     * @apiParam (请求体) {Number} type 属性的类型；0->规格；1->参数
     * @apiParam (请求体) {String} version
     * @apiParam (请求体) {String} createUser
     * @apiParam (请求体) {String} createTime
     * @apiParam (请求体) {String} updateUser
     * @apiParam (请求体) {String} updateTime
     * @apiParamExample 请求体示例
     * {"relatedStatus":8147,"productAttributeCategoryId":418,"searchType":3474,"updateUser":"TFF","updateTime":"AnYxZT","sort":2662,"type":812,"version":"fmQ","inputList":"hft","handAddStatus":6082,"createTime":"rPE","name":"5jVNo","selectType":8173,"inputType":6297,"createUser":"ae785AsUQX","id":4202,"filterType":7633}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 3198
     */
    @ApiOperation("商品规格：新增")
    @PostMapping("/add")
    public Long add(@RequestBody ProductAttributeSpec attributeSpec) throws Exception {
        Assert.notNull(attributeSpec.getName(), "name is not null [ 名称不能为空 ]");
        return attributeSpecServiceImpl.create(attributeSpec);
    }



    @ApiOperation("商品规格：修改")
    @PostMapping("/update")
    public int update(@RequestBody ProductAttributeSpec attributeSpec) {
        Assert.notNull(attributeSpec.getId(), "id is not null [ 主键不能为空 ]");
        return attributeSpecServiceImpl.updateByPkSelective(attributeSpec.getId(),attributeSpec);
    }

    /**
     * @api {POST} /rest/attribute/delete/{id} delete
     * @apiVersion 1.0.0
     * @apiGroup 商品属性管理
     * @apiName delete
     * @apiDescription 商品属性管理：删除
     * @apiParam (请求参数) {Number} id
     * @apiParamExample 请求参数示例
     * id=9101
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 9779
     */
    @ApiOperation("商品规格：删除")
    @GetMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return attributeSpecServiceImpl.deleteByPk(id);
    }
}
