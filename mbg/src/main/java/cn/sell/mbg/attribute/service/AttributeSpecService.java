package cn.sell.mbg.attribute.service;

import cn.sell.comm.base.service.MyBaseService;
import cn.sell.mbg.attribute.ProductAttributeSpec;

public interface AttributeSpecService extends MyBaseService<ProductAttributeSpec,Long> {
    Long create(ProductAttributeSpec attributeSpec);
}
