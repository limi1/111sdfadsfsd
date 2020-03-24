package cn.xyg.mbg.attribute.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.attribute.ProductAttribute;
import cn.xyg.mbg.attribute.ProductAttributeCategory;
import cn.xyg.mbg.attribute.service.AttributeCategoryService;
import cn.xyg.mbg.attribute.service.AttributeService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class AttributeServiceImpl extends MySqlCrudServiceImpl<ProductAttribute, Long> implements AttributeService {
}
