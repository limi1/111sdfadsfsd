package cn.sell.mbg.attribute.service.impl;

import cn.sell.comm.base.MySqlCrudServiceImpl;
import cn.sell.mbg.attribute.ProductAttributeParams;
import cn.sell.mbg.attribute.service.AttributeParamsService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class AttributeParamsServiceImpl extends MySqlCrudServiceImpl<ProductAttributeParams, Long> implements AttributeParamsService {
}
