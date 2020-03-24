package cn.xyg.admin.attribute;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.attribute.ProductAttribute;
import cn.xyg.mbg.attribute.service.AttributeService;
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
 * @Description: TODO: 商品属性
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/3/23 15:14
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/attribute")
@Api(tags = "attributeController", description = "属性管理")
public class AttributeController {

    @Autowired
    private AttributeService attributeServiceImpl;

    @ApiOperation("查询属性数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<ProductAttribute> list(@RequestBody ProductAttribute attributeCategory,
                                           @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                           @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(attributeCategory);
        return attributeServiceImpl.selectPage(pageQO);
    }

    @ApiOperation("属性数据：新增")
    @PostMapping("/add")
    public Long add(@RequestBody ProductAttribute attributeCategory) throws Exception {
        Assert.notNull(attributeCategory.getName(), "name is not null [ 名称不能为空 ]");
        return attributeServiceImpl.insert(attributeCategory);
    }

    @ApiOperation("属性数据：修改")
    @PostMapping("/update")
    public int update(@RequestBody ProductAttribute attributeCategory) {
        Assert.notNull(attributeCategory.getId(), "id is not null [ 主键不能为空 ]");
        return attributeServiceImpl.updateByPkSelective(attributeCategory.getId(),attributeCategory);
    }

    @ApiOperation("属性数据：删除")
    @PostMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return attributeServiceImpl.deleteByPk(id);
    }
}
