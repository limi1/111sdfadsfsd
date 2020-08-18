package cn.sell.mbg.order.view;

import cn.sell.mbg.history.OmsOrderOperateHistory;
import cn.sell.mbg.item.OmsOrderItem;
import cn.sell.mbg.order.OmsOrder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * 订单详情信息
 * Created by macro on 2018/10/11.
 */
public class OmsOrderDetail extends OmsOrder {
    @Getter
    @Setter
    private List<OmsOrderItem> orderItemList;
    @Getter
    @Setter
    private List<OmsOrderOperateHistory> historyList;
}
