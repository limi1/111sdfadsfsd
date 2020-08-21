package cn.sell.mbg.menu.view;

import cn.sell.mbg.menu.UmsMenu;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.util.List;

@Data
public class UmsMenuWithChildrenItem extends UmsMenu {
    private List<UmsMenu> children;
}
