package cn.xyg.admin.attribute;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.attribute.ProductAttributeCategory;
import cn.xyg.mbg.attribute.ProductAttributeValue;
import cn.xyg.mbg.attribute.service.AttributeCategoryService;
import cn.xyg.mbg.attribute.service.AttributeValueService;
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
 * @Description: TODO: 商品属性值
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/3/23 15:14
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/attribute/value")
@Api(tags = "AttributeController", description = "属性值管理")
public class AttributeValueController {

    @Autowired
    private AttributeValueService attributeValueServiceImpl;

    @ApiOperation("查询属性分类数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<ProductAttributeValue> list(@RequestBody ProductAttributeValue attributeValue,
                                           @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                           @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(attributeValue);
        return attributeValueServiceImpl.selectPage(pageQO);
    }

    @ApiOperation("查询属性分类数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list/tree")
    public List<ProductAttributeValue> listToTree() {
        List<ProductAttributeValue> productAttributeCategories = attributeValueServiceImpl.selectAll();
        return productAttributeCategories;
    }

    @ApiOperation("属性分类数据：新增")
    @PostMapping("/add")
    public Long add(@RequestBody ProductAttributeValue attributeValue) throws Exception {
        Assert.notNull(attributeValue.getProductAttributeId(), "productAttributeId is not null [ 分类名称不能为空 ]");
        return attributeValueServiceImpl.insert(attributeValue);
    }

    @ApiOperation("属性分类数据：修改")
    @PostMapping("/update")
    public int update(@RequestBody ProductAttributeValue attributeValue) {
        Assert.notNull(attributeValue.getId(), "id is not null [ 主键不能为空 ]");
        return attributeValueServiceImpl.updateByPkSelective(attributeValue.getId(),attributeValue);
    }

    @ApiOperation("属性分类数据：删除")
    @PostMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return attributeValueServiceImpl.deleteByPk(id);
    }
}
