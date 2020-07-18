package cn.xyg.mbg.category.service.impl;

import cn.xyg.comm.base.MySqlCrudServiceImpl;
import cn.xyg.comm.model.bo.TreeNode;
import cn.xyg.mbg.category.PmsProductCategory;
import cn.xyg.mbg.category.service.PmsProductCategoryService;
import cn.xyg.mbg.category.vo.Node;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Log4j2
@Service
@Transactional
public class PmsProductCategoryServiceImpl
        extends MySqlCrudServiceImpl<PmsProductCategory, Long>
        implements PmsProductCategoryService {


    @Override
    public void toTree() {
        List<PmsProductCategory> pmsProductCategories = super.selectAll();
        ArrayList<Node> nodes = new ArrayList<>();
        pmsProductCategories.stream().forEach((category) -> {
            if ("0".equals(category.getParentId())) {
                Node node = new Node();
                node.setContext(category);
                node.setChildrenNode(new ArrayList<>());
                nodes.add(node);
            }else{

            }
        });
    }

}
