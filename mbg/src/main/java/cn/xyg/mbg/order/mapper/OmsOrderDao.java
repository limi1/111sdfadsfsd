package cn.xyg.mbg.order.mapper;

import cn.xyg.comm.base.mapper.MyBaseMapper;
import cn.xyg.mbg.order.OmsOrder;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OmsOrderDao {
    int deleteByPrimaryKey(Long id);

    int insert(OmsOrder record);

    int insertSelective(OmsOrder record);

    OmsOrder selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(OmsOrder record);

    int updateByPrimaryKey(OmsOrder record);
}