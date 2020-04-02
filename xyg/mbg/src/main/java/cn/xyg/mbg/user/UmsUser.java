package cn.xyg.mbg.user;

import cn.xyg.comm.model.po.BasePO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.util.Date;

@Data
public class UmsUser extends BasePO<Long> {

    /**
     * id
     */
    @Id
    @GeneratedValue(generator = "JDBC")
    private Long id;

    /**
     *
     */
    private Long memberLevelId;

    /**
     * 用户名
     */
    @ApiModelProperty(value = "用户名")
    private String username;

    /**
     * 密码
     */
    @ApiModelProperty(value = "密码")
    private String password;

    /**
     * 昵称
     */
    @ApiModelProperty(value = "昵称")
    private String nickname;

    /**
     * 手机号码
     */
    @ApiModelProperty(value = "手机号码")
    private String phone;

    /**
     * 帐号启用状态:0->启用；1->禁用
     */
    @ApiModelProperty(value = "帐号启用状态:0->启用；1->禁用")
    private Integer status;

    /**
     * 注册时间
     */
    @ApiModelProperty(value = "注册时间")
    private String createTime;

    /**
     * 头像
     */
    @ApiModelProperty(value = "头像")
    private String icon;

    /**
     * 性别：0->未知；1->男；2->女
     */
    @ApiModelProperty(value = "性别：0->未知；1->男；2->女")
    private Integer gender;

    /**
     * 生日
     */
    @ApiModelProperty(value = "生日")
    private Date birthday;

    /**
     * 所做城市
     */
    @ApiModelProperty(value = "所做城市")
    private String city;

    /**
     * 职业
     */
    @ApiModelProperty(value = "职业")
    private String job;

    /**
     * 个性签名
     */
    @ApiModelProperty(value = "个性签名")
    private String personalizedSignature;

    /**
     * 用户来源
     */
    @ApiModelProperty(value = "用户来源")
    private Integer sourceType;

    /**
     * 积分
     */
    @ApiModelProperty(value = "积分")
    private Integer integration;

    /**
     * 成长值
     */
    @ApiModelProperty(value = "成长值")
    private Integer growth;

    /**
     * 剩余抽奖次数
     */
    @ApiModelProperty(value = "剩余抽奖次数")
    private Integer luckeyCount;

    /**
     * 历史积分数量
     */
    @ApiModelProperty(value = "历史积分数量")
    private Integer historyIntegration;

    /**
     * websockt在线状态，0：离线，1：在线
     */
    @ApiModelProperty(value = "websockt在线状态，0：离线，1：在线")
    private Integer onLineStatus;

    /**
     * 收货地址
     */
    @ApiModelProperty(value = "收货地址")
    private String receiverDetailAddress;


    private static final long serialVersionUID = 1L;
}