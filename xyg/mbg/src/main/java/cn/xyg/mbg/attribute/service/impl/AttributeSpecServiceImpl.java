package cn.xyg.mbg.attribute.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.mbg.attribute.ProductAttributeSpec;
import cn.xyg.mbg.attribute.service.AttributeSpecService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Log4j2
@Service
@Transactional
public class AttributeSpecServiceImpl extends MySqlCrudServiceImpl<ProductAttributeSpec, Long> implements AttributeSpecService {
}
