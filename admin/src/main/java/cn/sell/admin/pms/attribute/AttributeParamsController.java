package cn.sell.admin.pms.attribute;

import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.mbg.pms.attribute.ProductAttributeParams;
import cn.sell.mbg.pms.attribute.service.AttributeParamsService;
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
 * @ClassName:AttributeCategory
 * @Description: 商品属性值
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/3/23 15:14
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/attribute/params")
@Api(tags = "AttributeController - 商品参数信息")
@ApiResponses({
        @ApiResponse(code = 200, message = "请求正常"),
        @ApiResponse(code = 4001, message = "系统异常")
})
public class AttributeParamsController {

    @Autowired
    private AttributeParamsService attributeValueServiceImpl;

    /**
     * @api {POST} /rest/attribute/params/list 查询
     * @apiVersion 1.0.0
     * @apiGroup 商品参数信息
     * @apiName list
     * @apiDescription 查询属性分类value，支持条件、分页查询，不支持模糊查询
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=3223&pageNum=2852
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} productId 商品id
     * @apiParam (请求体) {Number} productAttributeId 商品属性id
     * @apiParam (请求体) {String} value 手动添加规格或参数的值，参数单值，规格有多个时以逗号隔开
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"productId":3507,"createTime":"9Sf","updateUser":"6ADWR5","createUser":"pZ","updateTime":"l0B","id":6177,"productAttributeId":7849,"value":"n06NVo","version":"p"}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id id
     * @apiSuccess (响应结果) {Number} list.productId 商品id
     * @apiSuccess (响应结果) {Number} list.productAttributeId 商品属性id
     * @apiSuccess (响应结果) {String} list.value 手动添加规格或参数的值，参数单值，规格有多个时以逗号隔开
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":9859,"pages":1478,"pageSize":3697,"list":[{"productId":6069,"createTime":"KfTFxuZfI","updateUser":"zxLa1mEC","createUser":"iTh","updateTime":"LSDRT","id":2220,"productAttributeId":7051,"value":"dsRYtM5rJo","version":"BL558r"}],"pageNum":5869}
     */
    @ApiOperation("商品参数：支持条件、分页、排序查询，不支持模糊查询")
    
    @PostMapping("/list")
    public PageVO<ProductAttributeParams> list(@RequestBody ProductAttributeParams attributeValue,
                                              @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                              @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(attributeValue);
        return attributeValueServiceImpl.selectPage(pageQO);
    }

    /**
     * @api {POST} /rest/attribute/params/list/tree 查询tree
     * @apiVersion 1.0.0
     * @apiGroup 商品参数信息
     * @apiName listToTree
     * @apiDescription 查询属性分类value，支持条件、分页查询，不支持模糊查询。返回tree结构数据
     * @apiSuccess (响应结果) {Array} response
     * @apiSuccess (响应结果) {Number} response.id id
     * @apiSuccess (响应结果) {Number} response.productId 商品id
     * @apiSuccess (响应结果) {Number} response.productAttributeId 商品属性id
     * @apiSuccess (响应结果) {String} response.value 手动添加规格或参数的值，参数单值，规格有多个时以逗号隔开
     * @apiSuccess (响应结果) {String} response.version 版本号
     * @apiSuccess (响应结果) {String} response.createUser 创建人
     * @apiSuccess (响应结果) {String} response.createTime 创建时间
     * @apiSuccess (响应结果) {String} response.updateUser 修改人
     * @apiSuccess (响应结果) {String} response.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * [{"productId":9141,"createTime":"wXRUnSLkY5","updateUser":"C0fjw","createUser":"Zso40tHGg","updateTime":"uag","id":6651,"productAttributeId":8998,"value":"N9n0a5U","version":"YPhBffb"}]
     */
    @ApiOperation("查询属性分类value，返回tree")
    
    @PostMapping("/list/tree")
    public List<ProductAttributeParams> listToTree() {
        List<ProductAttributeParams> productAttributeCategories = attributeValueServiceImpl.selectAll();
        return productAttributeCategories;
    }

    /**
     * @api {POST} /rest/attribute/params/add 新增
     * @apiVersion 1.0.0
     * @apiGroup 商品参数信息
     * @apiName add
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} productId 商品id
     * @apiParam (请求体) {Number} productAttributeId 商品属性id
     * @apiParam (请求体) {String} value 手动添加规格或参数的值，参数单值，规格有多个时以逗号隔开
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"productId":5929,"createTime":"cf9t","updateUser":"9T4U","createUser":"G","updateTime":"r","id":2163,"productAttributeId":453,"value":"1e46MAuTy","version":"Rp"}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 2127
     */
    @ApiOperation("商品参数信息：新增")
    @PostMapping("/add")
    public Long add(@RequestBody ProductAttributeParams attributeValue) throws Exception {
        Assert.notNull(attributeValue.getProductAttributeId(), "productAttributeId is not null [ 分类名称不能为空 ]");
        return attributeValueServiceImpl.insert(attributeValue);
    }

    /**
     * @api {POST} /rest/attribute/params/update 修改
     * @apiVersion 1.0.0
     * @apiGroup 商品参数信息
     * @apiName update
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} productId 商品id
     * @apiParam (请求体) {Number} productAttributeId 商品属性id
     * @apiParam (请求体) {String} value 手动添加规格或参数的值，参数单值，规格有多个时以逗号隔开
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"productId":1698,"createTime":"dYoY67K","updateUser":"0","createUser":"OuPZ","updateTime":"Mm","id":3896,"productAttributeId":6692,"value":"97v7VH7","version":"IaMpX8J4i"}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 3758
     */
    @ApiOperation("商品参数信息：修改")
    @PostMapping("/update")
    public int update(@RequestBody ProductAttributeParams attributeValue) {
        Assert.notNull(attributeValue.getId(), "id is not null [ 主键不能为空 ]");
        return attributeValueServiceImpl.updateByPkSelective(attributeValue.getId(), attributeValue);
    }

    /**
     * @api {POST} /rest/attribute/params/delete/{id} delete
     * @apiVersion 1.0.0
     * @apiGroup 商品参数信息
     * @apiName delete
     * @apiParam (请求参数) {Number} id
     * @apiParamExample 请求参数示例
     * id=9946
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 2562
     */
    @ApiOperation("商品参数信息：删除")
    @GetMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return attributeValueServiceImpl.deleteByPk(id);
    }
}
