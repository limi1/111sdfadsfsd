package cn.xyg.mybaits.user;

import cn.xyg.comm.enums.ENUM_IS_DELETE;
import cn.xyg.comm.model.po.BasePO;
import cn.xyg.mybaits.user.handler.StateEnumTypeHandler;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import tk.mybatis.mapper.annotation.ColumnType;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.util.Date;

@Data
public class UmsUser extends BasePO<Long> {

    @Id
    @GeneratedValue(generator = "JDBC")
    private Long id;

    private Long memberLevelId;

    @ApiModelProperty(value = "用户名")
    private String username;

    @ApiModelProperty(value = "密码")
    private String password;

    @ApiModelProperty(value = "昵称")
    private String nickname;

    @ApiModelProperty(value = "手机号码")
    private String phone;

    @ColumnType(typeHandler = StateEnumTypeHandler.class)
    @ApiModelProperty(value = "帐号启用状态:0->启用；1->禁用")
    private ENUM_IS_DELETE status;

    @ApiModelProperty(value = "注册时间")
    private String createTime;

    @ApiModelProperty(value = "头像")
    private String icon;

    @ApiModelProperty(value = "性别：0->未知；1->男；2->女")
    private Integer gender;

    @ApiModelProperty(value = "生日")
    private Date birthday;

    @ApiModelProperty(value = "所做城市")
    private String city;

    @ApiModelProperty(value = "职业")
    private String job;

    @ApiModelProperty(value = "个性签名")
    private String personalizedSignature;

    @ApiModelProperty(value = "用户来源")
    private Integer sourceType;

    @ApiModelProperty(value = "积分")
    private Integer integration;

    @ApiModelProperty(value = "成长值")
    private Integer growth;

    @ApiModelProperty(value = "剩余抽奖次数")
    private Integer luckeyCount;

    @ApiModelProperty(value = "历史积分数量")
    private Integer historyIntegration;

    @ApiModelProperty(value = "websockt在线状态，0：离线，1：在线")
    private Integer onLineStatus;

    @ApiModelProperty(value = "收货地址")
    private String receiverDetailAddress;

    private static final long serialVersionUID = 1L;
}