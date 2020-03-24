package cn.xyg.admin.category;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.category.PmsProductCategory;
import cn.xyg.mbg.category.service.PmsProductCategoryService;
import cn.xyg.mbg.dict.SysDict;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

/**
 * @ClassName:CategoryController
 * @Description: TODO: 商品分类
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/3/23 11:52
 * @Version: 1.0
 **/
@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/category")
@Api(tags = "CategoryController", description = "商品分类管理")
public class CategoryController {

    @Autowired
    private PmsProductCategoryService productCategoryServiceImpl;

    @ApiOperation("查询商品分类数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<PmsProductCategory> list(@RequestBody PmsProductCategory productCategory,
                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {

        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(productCategory);
        return productCategoryServiceImpl.selectPage(pageQO);
    }

    @ApiOperation("商品分类数据：新增")
    @PostMapping("/add")
    public Long add(@RequestBody PmsProductCategory productCategory) throws Exception {
        Assert.notNull(productCategory.getName(), "name is not null [ 分类名称不能为空 ]");
        return productCategoryServiceImpl.insert(productCategory);
    }

    @ApiOperation("商品分类数据：修改")
    @PostMapping("/update")
    public int update(@RequestBody PmsProductCategory productCategory) throws Exception {
        Assert.notNull(productCategory.getId(), "id is not null [ 主键不能为空 ]");
        return productCategoryServiceImpl.updateByPkSelective(productCategory.getId(),productCategory);
    }

    @ApiOperation("商品分类数据：删除")
    @PostMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) throws Exception {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return productCategoryServiceImpl.deleteByPk(id);
    }
}
