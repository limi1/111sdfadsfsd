package cn.xyg.mybaits.test.mapper;

import cn.xyg.comm.base.mapper.MyBaseMapper;
import cn.xyg.mybaits.test.po.Testa;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface testMapper extends MyBaseMapper<Testa> {
}
