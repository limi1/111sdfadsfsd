package cn.xyg.mbg.category.vo;

import cn.xyg.mbg.category.PmsProductCategory;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

/**
 * @ClassName:Node
 * @Description: TODO:
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/7/17 14:50
 * @Version: 1.0
 **/
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Node {
    public PmsProductCategory context;
    public List<Node> childrenNode;
}
