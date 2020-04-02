package cn.xyg.admin.sku;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.product.PmsProduct;
import cn.xyg.mbg.product.service.PmsProductService;
import cn.xyg.mbg.sku.PmsSkuStock;
import cn.xyg.mbg.sku.service.PmsSkuStockService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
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

    @ApiOperation("查询字典表数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<PmsSkuStock> list(@RequestBody PmsSkuStock skuStock,
                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(skuStock);
        return skuStockServiceImpl.selectPage(pageQO);
    }

    @ApiOperation("字典表数据：新增")
    @PostMapping("/add")
    public Long add(@RequestBody PmsSkuStock skuStock) throws Exception {
//        Assert.notNull(skuStock.get(), "code is not null [ 字典编码不能为空 ]");
        return skuStockServiceImpl.insert(skuStock);
    }

    @ApiOperation("字典表数据：修改")
    @PostMapping("/update")
    public int update(@RequestBody PmsSkuStock skuStock) throws Exception {
//        Assert.notNull(sysDict.getId(), "id is not null [ 主键不能为空 ]");
        return skuStockServiceImpl.updateByPkSelective(skuStock.getId(),skuStock);
    }
}
