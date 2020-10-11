package cn.sell.mbg.order.view;

import cn.sell.mbg.history.OmsOrderOperateHistory;
import cn.sell.mbg.item.OmsOrderItem;
import cn.sell.mbg.order.OmsOrder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * 订单详情信息
 * Created by macro on 2018/10/11.
 */
@Data
public class OmsOrderDetail extends OmsOrder {

    private List<OmsOrderItem> orderItemList;

    private List<OmsOrderOperateHistory> historyList;
}
