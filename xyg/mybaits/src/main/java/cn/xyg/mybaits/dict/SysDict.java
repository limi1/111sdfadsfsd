package cn.xyg.mybaits.dict;

import cn.xyg.comm.enums.ENUM_IS_DELETE;
import cn.xyg.comm.model.po.BasePO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import tk.mybatis.mapper.annotation.ColumnType;

import javax.persistence.Id;

@Data
public class SysDict extends BasePO<Long> {
    @Id
    private Long id;

    @ApiModelProperty(value = "字典类型")
    private String codeType;

    @ApiModelProperty(value = "字典名称")
    private String codeName;

    @ApiModelProperty(value = "字典值")
    private String codeValue;

    @ApiModelProperty(value = "字典描述")
    private String codeDesc;

    @ColumnType
    @ApiModelProperty(value = "是否删除")
    private ENUM_IS_DELETE isDelete;

}
