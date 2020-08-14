package cn.sell.mbg.product.service;

import cn.sell.comm.base.service.MyBaseService;
import cn.sell.mbg.product.PmsProduct;
import cn.sell.mbg.product.view.PmsProductParam;

public interface PmsProductService extends MyBaseService<PmsProduct, Long> {
    /**
     * 创建商品信息
     *
     * @param productParam
     * @return
     */
    PmsProduct create(PmsProductParam productParam);

    boolean updateProduct(PmsProductParam productParam);
    PmsProductParam getProductById(Long id);
    boolean deleteProduct(Long id);
}
