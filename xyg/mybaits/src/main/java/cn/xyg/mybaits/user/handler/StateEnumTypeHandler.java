package cn.xyg.mybaits.user.handler;

import cn.xyg.comm.enums.ENUM_IS_DELETE;
import org.apache.ibatis.type.EnumOrdinalTypeHandler;

public class StateEnumTypeHandler extends EnumOrdinalTypeHandler<ENUM_IS_DELETE> {
    public StateEnumTypeHandler(Class<ENUM_IS_DELETE> type) {
        super(type);
    }
}
