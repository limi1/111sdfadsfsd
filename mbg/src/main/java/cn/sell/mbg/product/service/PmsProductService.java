package cn.sell.mbg.product.service;

import cn.sell.comm.base.service.MyBaseService;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.mbg.product.PmsProduct;
import cn.sell.mbg.product.view.PmsProductParam;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

public interface PmsProductService extends MyBaseService<PmsProduct, Long> {
    /**
     * 创建商品信息
     *
     * @param productParam
     * @return
     */
    PmsProduct create(PmsProductParam productParam);

    boolean updateProduct(PmsProductParam productParam);

    boolean deleteProduct(Long id);
}
