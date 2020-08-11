package cn.sell.mbg.product.service.impl;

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
        PmsProduct pmsProduct = this.assemblePmaProduct(productParam);
        int rowCount = pmsProductMapper.insert(pmsProduct);

        List<PmsProductLadder> productLadderList = productParam.getProductLadderList();
        pmsProductLadderMapper.insertList(productLadderList);

        List<PmsProductFullReduction> productFullReductionList = productParam.getProductFullReductionList();
        pmsPFullReductionMapper.insertList(productFullReductionList);

        List<ProductAttributeParams> productAttributeValueList = productParam.getProductAttributeValueList();
        productAttributeParamsMapper.insertList(productAttributeValueList);

        List<PmsUserPrice> memberPriceList = productParam.getMemberPriceList();
        pmsUserPriceMapper.insertList(memberPriceList);

        List<PmsSkuStock> skuStockList = productParam.getSkuStockList();
        pmsSkuStockMapper.insertList(skuStockList);

        if (rowCount > 0) {
            return pmsProduct;
        }
        return null;
    }

    public PmsProduct assemblePmaProduct(PmsProductParam productParam) {
        PmsProduct pmsProduct = new PmsProduct();
        //对象拷贝
        BeanUtils.copyProperties(productParam, pmsProduct);
        log.info(pmsProduct.toString());
//        pmsProduct.setAlbumPics(productParam.getAlbumPics());
//        pmsProduct.setBrandId(productParam.getBrandId());
//        pmsProduct.setBrandName(productParam.getBrandName());
//        pmsProduct.setDeleteStatus(productParam.getDeleteStatus());
//        pmsProduct.setDescription(productParam.getDescription());
//        pmsProduct.setDetailDesc(productParam.getDetailDesc());
//        pmsProduct.setAlbumPics(productParam.getAlbumPics());
//        pmsProduct.setDetailHtml(productParam.getDetailHtml());
//        pmsProduct.setDetailTitle(productParam.getDetailTitle());
//        pmsProduct.setDetailMobileHtml(productParam.getDetailMobileHtml());
//        pmsProduct.setFeightTemplateId(productParam.getFeightTemplateId());
//        pmsProduct.setGiftGrowth(productParam.getGiftGrowth());
//        pmsProduct.setGiftPoint(productParam.getGiftPoint());
//        pmsProduct.setId(productParam.getId());
//        pmsProduct.setKeywords(productParam.getKeywords());
//        pmsProduct.setVersion(productParam.getVersion());
//        pmsProduct.setUpdateUser(productParam.getUpdateUser());
//        pmsProduct.setUpdateTime(productParam.getUpdateTime());
//        pmsProduct.setCreateUser(productParam.getCreateUser());
//        pmsProduct.setWeight(productParam.getWeight());
//        pmsProduct.setVerifyStatus(productParam.getVerifyStatus());
//        pmsProduct.setUsePointLimit(productParam.getUsePointLimit());
//        pmsProduct.setUnit(productParam.getUnit());
//        pmsProduct.setSubTitle(productParam.getSubTitle());
//        pmsProduct.setStock(productParam.getStock());
//        pmsProduct.setSort(productParam.getSort());
//        pmsProduct.setServiceIds(productParam.getServiceIds());
//        pmsProduct.setRecommandStatus(productParam.getRecommandStatus());
//        pmsProduct.setPublishStatus(productParam.getPublishStatus());
//        pmsProduct.setPromotionType(productParam.getPromotionType());
//        pmsProduct.setPromotionStartTime(productParam.getPromotionStartTime());
//        pmsProduct.setPromotionPerLimit(productParam.getPromotionPerLimit());
//        pmsProduct.setPromotionEndTime(productParam.getPromotionEndTime());
//        pmsProduct.setProductSn(productParam.getProductSn());
//        pmsProduct.setProductCategoryName(productParam.getProductCategoryName());
//        pmsProduct.setProductCategoryId(productParam.getProductCategoryId());
//        pmsProduct.setProductAttributeCategoryId(productParam.getProductAttributeCategoryId());
//        pmsProduct.setPrice(productParam.getPrice());
//        pmsProduct.setOriginalPrice(productParam.getOriginalPrice());
//        pmsProduct.setPromotionPrice(productParam.getPromotionPrice());
//        pmsProduct.setPreviewStatus(productParam.getPreviewStatus());
//        pmsProduct.setPic(pmsProduct.getPic());
        return pmsProduct;
    }

}
