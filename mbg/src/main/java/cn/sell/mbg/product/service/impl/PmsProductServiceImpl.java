package cn.sell.mbg.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.attribute.ProductAttributeParams;
import cn.sell.mbg.attribute.mapper.ProductAttributeParamsMapper;
import cn.sell.mbg.ladder.PmsProductLadder;
import cn.sell.mbg.ladder.mapper.PmsProductLadderMapper;
import cn.sell.mbg.pFullReduction.PmsProductFullReduction;
import cn.sell.mbg.pFullReduction.mapper.PmsPFullReductionMapper;
import cn.sell.mbg.product.PmsProduct;
import cn.sell.mbg.product.mapper.PmsProductMapper;
import cn.sell.mbg.product.service.PmsProductService;
import cn.sell.mbg.product.view.PmsProductParam;
import cn.sell.mbg.sku.PmsSkuStock;
import cn.sell.mbg.sku.mapper.PmsSkuStockMapper;
import cn.sell.mbg.userPrice.PmsUserPrice;
import cn.sell.mbg.userPrice.mapper.PmsUserPriceMapper;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Log4j2
@Service
@Transactional
public class PmsProductServiceImpl
        extends MySqlCrudServiceImpl<PmsProduct, Long>
        implements PmsProductService {

    @Autowired
    private PmsProductLadderMapper pmsProductLadderMapper;

    @Autowired
    private PmsProductMapper pmsProductMapper;

    @Autowired
    private PmsPFullReductionMapper pmsPFullReductionMapper;

    @Autowired
    private ProductAttributeParamsMapper productAttributeParamsMapper;

    @Autowired
    private PmsUserPriceMapper pmsUserPriceMapper;

    @Autowired
    private PmsSkuStockMapper pmsSkuStockMapper;

    @Override
    public PmsProduct create(PmsProductParam productParam) {
        PmsProduct pmsProduct = new PmsProduct();
        //对象拷贝
        BeanUtils.copyProperties(productParam, pmsProduct);
        int rowCount = pmsProductMapper.insert(pmsProduct);

        List<PmsProductLadder> productLadderList = productParam.getProductLadderList();
        if (!CollUtil.isEmpty(productLadderList)) {
            pmsProductLadderMapper.insertList(productLadderList);
        }

        List<PmsProductFullReduction> productFullReductionList = productParam.getProductFullReductionList();
        if (!CollUtil.isEmpty(productFullReductionList)) {
            pmsPFullReductionMapper.insertList(productFullReductionList);
        }

        List<ProductAttributeParams> productAttributeValueList = productParam.getProductAttributeParamsList();
        if (!CollUtil.isEmpty(productAttributeValueList)) {
            productAttributeParamsMapper.insertList(productAttributeValueList);
        }

        List<PmsUserPrice> memberPriceList = productParam.getUserPriceList();
        if (!CollUtil.isEmpty(memberPriceList)) {
            pmsUserPriceMapper.insertList(memberPriceList);
        }

        List<PmsSkuStock> skuStockList = productParam.getSkuStockList();
        if (!CollUtil.isEmpty(skuStockList)) {
            pmsSkuStockMapper.insertList(skuStockList);
        }

        if (rowCount > 0) {
            return pmsProduct;
        }
        return null;
    }

    @Override
    public PmsProductParam getProductById(Long id) {
        PmsProductParam pmsProductParam = new PmsProductParam();

        PmsProduct pmsProduct = pmsProductMapper.selectByPrimaryKey(id);
        //对象拷贝
        BeanUtils.copyProperties(pmsProduct, pmsProductParam);

        PmsProductLadder productLadder = new PmsProductLadder();
        productLadder.setProductId(id);
        List<PmsProductLadder> ladders = pmsProductLadderMapper.select(productLadder);
        pmsProductParam.setProductLadderList(ladders);

        PmsProductFullReduction pmsProductFullReduction = new PmsProductFullReduction();
        pmsProductFullReduction.setProductId(id);
        List<PmsProductFullReduction> pmsProductFullReductions = pmsPFullReductionMapper.select(pmsProductFullReduction);
        pmsProductParam.setProductFullReductionList(pmsProductFullReductions);

        ProductAttributeParams productAttributeParams = new ProductAttributeParams();
        productAttributeParams.setProductId(id);
        List<ProductAttributeParams> select = productAttributeParamsMapper.select(productAttributeParams);
        pmsProductParam.setProductAttributeParamsList(select);

        PmsUserPrice pmsUserPrice = new PmsUserPrice();
        pmsUserPrice.setProductId(id);
        List<PmsUserPrice> pmsUserPrices = pmsUserPriceMapper.select(pmsUserPrice);
        pmsProductParam.setUserPriceList(pmsUserPrices);

        PmsSkuStock pmsSkuStock = new PmsSkuStock();
        pmsSkuStock.setProductId(id);
        List<PmsSkuStock> pmsSkuStocks = pmsSkuStockMapper.select(pmsSkuStock);
        pmsProductParam.setSkuStockList(pmsSkuStocks);

        return pmsProductParam;
    }
}
