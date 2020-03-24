package cn.xyg.mbg.test.mapper;

import cn.xyg.comm.base.mapper.MyBaseMapper;
import cn.xyg.mbg.test.po.Testa;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface testMapper extends MyBaseMapper<Testa> {
}
