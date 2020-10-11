package cn.sell.admin.crm.user;

import cn.sell.comm.model.qo.PageQO;
import cn.sell.comm.model.vo.PageVO;
import cn.sell.comm.result.annotation.ResponseResult;
import cn.sell.comm.result.exceptions.DataNotFoundException;
import cn.sell.mbg.crm.user.UmsUser;
import cn.sell.mbg.crm.user.service.UmsUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Description: TODO: 用户管理
 * @Date: 2020/3/23 9:40
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/user")
@Api(tags = "UserController - 用户管理")
@ApiResponses({
        @ApiResponse(code = 200, message = "请求正常"),
        @ApiResponse(code = 4001, message = "系统异常")
})
public class UserController {

    @Autowired
    private UmsUserService umsUserServiceImpl;

    /**
     * @api {POST} /rest/user/login 登录
     * @apiVersion 1.0.0
     * @apiGroup 用户管理
     * @apiName login
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} memberLevelId
     * @apiParam (请求体) {String} username 用户名
     * @apiParam (请求体) {String} password 密码
     * @apiParam (请求体) {String} nickname 昵称
     * @apiParam (请求体) {String} phone 手机号码
     * @apiParam (请求体) {Number} status 帐号启用状态:0->启用；1->禁用
     * @apiParam (请求体) {String} createTime 注册时间
     * @apiParam (请求体) {String} icon 头像
     * @apiParam (请求体) {Number} gender 性别：0->未知；1->男；2->女
     * @apiParam (请求体) {Number} birthday 生日
     * @apiParam (请求体) {String} city 所做城市
     * @apiParam (请求体) {String} job 职业
     * @apiParam (请求体) {String} personalizedSignature 个性签名
     * @apiParam (请求体) {Number} sourceType 用户来源
     * @apiParam (请求体) {Number} integration 积分
     * @apiParam (请求体) {Number} growth 成长值
     * @apiParam (请求体) {Number} luckeyCount 剩余抽奖次数
     * @apiParam (请求体) {Number} historyIntegration 历史积分数量
     * @apiParam (请求体) {Number} onLineStatus websockt在线状态，0：离线，1：在线
     * @apiParam (请求体) {String} receiverDetailAddress 收货地址
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"birthday":2362086056640,"memberLevelId":617,"gender":1182,"city":"G","icon":"Vnw","password":"8sdfij","historyIntegration":9312,"nickname":"mVfeY","id":4912,"updateUser":"Gokt","updateTime":"9kyEP","receiverDetailAddress":"VEQ7t6M8t","version":"Av","onLineStatus":8192,"phone":"b5T2vsV","createTime":"fl9cLr7U","sourceType":8365,"integration":8596,"growth":2921,"createUser":"hSM","job":"cl3smfwo","personalizedSignature":"V","luckeyCount":3049,"username":"pN0sNDxM","status":6619}
     * @apiSuccess (响应结果) {Number} id id
     * @apiSuccess (响应结果) {Number} memberLevelId
     * @apiSuccess (响应结果) {String} username 用户名
     * @apiSuccess (响应结果) {String} password 密码
     * @apiSuccess (响应结果) {String} nickname 昵称
     * @apiSuccess (响应结果) {String} phone 手机号码
     * @apiSuccess (响应结果) {Number} status 帐号启用状态:0->启用；1->禁用
     * @apiSuccess (响应结果) {String} createTime 注册时间
     * @apiSuccess (响应结果) {String} icon 头像
     * @apiSuccess (响应结果) {Number} gender 性别：0->未知；1->男；2->女
     * @apiSuccess (响应结果) {Number} birthday 生日
     * @apiSuccess (响应结果) {String} city 所做城市
     * @apiSuccess (响应结果) {String} job 职业
     * @apiSuccess (响应结果) {String} personalizedSignature 个性签名
     * @apiSuccess (响应结果) {Number} sourceType 用户来源
     * @apiSuccess (响应结果) {Number} integration 积分
     * @apiSuccess (响应结果) {Number} growth 成长值
     * @apiSuccess (响应结果) {Number} luckeyCount 剩余抽奖次数
     * @apiSuccess (响应结果) {Number} historyIntegration 历史积分数量
     * @apiSuccess (响应结果) {Number} onLineStatus websockt在线状态，0：离线，1：在线
     * @apiSuccess (响应结果) {String} receiverDetailAddress 收货地址
     * @apiSuccess (响应结果) {String} version 版本号
     * @apiSuccess (响应结果) {String} createUser 创建人
     * @apiSuccess (响应结果) {String} createTime 创建时间
     * @apiSuccess (响应结果) {String} updateUser 修改人
     * @apiSuccess (响应结果) {String} updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"birthday":186096533,"memberLevelId":4299,"gender":5265,"city":"QrR8","icon":"zV5","password":"GQtR6L1bg","historyIntegration":7944,"nickname":"ed3","id":5777,"updateUser":"t4qNR","updateTime":"c","receiverDetailAddress":"I","version":"U","onLineStatus":6490,"phone":"RxkFE9","createTime":"UpPZJddP","sourceType":7420,"integration":1499,"growth":7194,"createUser":"jOgL1AQ5Wy","job":"QiLaI","personalizedSignature":"Y3amz","luckeyCount":2277,"username":"WZ","status":1031}
     */
    @ApiOperation("会员信息查询:(分页查询，前端查询某个会员时也可以使用这个接口查询)")
    @PostMapping("/login")
    public UmsUser login(@RequestBody UmsUser umsUser) throws Exception {
//        Assert.notNull(umsUser.getPhone(), "phone is not null [ 手机号不能为空 ]");
        Assert.notNull(umsUser.getUsername(), "userName is not null [ 用户名不能为空 ]");
        Assert.notNull(umsUser.getPassword(), "password is not null [ 密码不能为空 ]");
        PageQO pageQO = new PageQO(1, 5);
        UmsUser user = new UmsUser();
        user.setPhone(umsUser.getPhone());
        user.setUsername(umsUser.getUsername());
        user.setPassword(umsUser.getPassword());
        pageQO.setCondition(user);
        PageVO<UmsUser> page = umsUserServiceImpl.selectPage(pageQO);
        List<UmsUser> list = page.getList();
        if (null != list && list.size() == 1) {
            return list.get(0);
        } else {
            throw new DataNotFoundException();
        }
    }

    /**
     * @api {POST} /rest/user/list 查询
     * @apiVersion 1.0.0
     * @apiGroup 用户管理
     * @apiName list
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=6947&pageNum=9838
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} memberLevelId
     * @apiParam (请求体) {String} username 用户名
     * @apiParam (请求体) {String} password 密码
     * @apiParam (请求体) {String} nickname 昵称
     * @apiParam (请求体) {String} phone 手机号码
     * @apiParam (请求体) {Number} status 帐号启用状态:0->启用；1->禁用
     * @apiParam (请求体) {String} createTime 注册时间
     * @apiParam (请求体) {String} icon 头像
     * @apiParam (请求体) {Number} gender 性别：0->未知；1->男；2->女
     * @apiParam (请求体) {Number} birthday 生日
     * @apiParam (请求体) {String} city 所做城市
     * @apiParam (请求体) {String} job 职业
     * @apiParam (请求体) {String} personalizedSignature 个性签名
     * @apiParam (请求体) {Number} sourceType 用户来源
     * @apiParam (请求体) {Number} integration 积分
     * @apiParam (请求体) {Number} growth 成长值
     * @apiParam (请求体) {Number} luckeyCount 剩余抽奖次数
     * @apiParam (请求体) {Number} historyIntegration 历史积分数量
     * @apiParam (请求体) {Number} onLineStatus websockt在线状态，0：离线，1：在线
     * @apiParam (请求体) {String} receiverDetailAddress 收货地址
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"birthday":2721753555148,"memberLevelId":5885,"gender":7075,"city":"le","icon":"NckdL00","password":"9Z2tI4xHyB","historyIntegration":4812,"nickname":"g4Yt","id":5072,"updateUser":"Jc5SY6d","updateTime":"agsN","receiverDetailAddress":"TcgHw6q","version":"pmRJwe","onLineStatus":3061,"phone":"U4ZNmL","createTime":"Nv6NWs","sourceType":5717,"integration":5821,"growth":1487,"createUser":"p","job":"96NhrR0","personalizedSignature":"L6KZlScUo","luckeyCount":7204,"username":"hAET7lAqQ","status":9686}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id id
     * @apiSuccess (响应结果) {Number} list.memberLevelId
     * @apiSuccess (响应结果) {String} list.username 用户名
     * @apiSuccess (响应结果) {String} list.password 密码
     * @apiSuccess (响应结果) {String} list.nickname 昵称
     * @apiSuccess (响应结果) {String} list.phone 手机号码
     * @apiSuccess (响应结果) {Number} list.status 帐号启用状态:0->启用；1->禁用
     * @apiSuccess (响应结果) {String} list.createTime 注册时间
     * @apiSuccess (响应结果) {String} list.icon 头像
     * @apiSuccess (响应结果) {Number} list.gender 性别：0->未知；1->男；2->女
     * @apiSuccess (响应结果) {Number} list.birthday 生日
     * @apiSuccess (响应结果) {String} list.city 所做城市
     * @apiSuccess (响应结果) {String} list.job 职业
     * @apiSuccess (响应结果) {String} list.personalizedSignature 个性签名
     * @apiSuccess (响应结果) {Number} list.sourceType 用户来源
     * @apiSuccess (响应结果) {Number} list.integration 积分
     * @apiSuccess (响应结果) {Number} list.growth 成长值
     * @apiSuccess (响应结果) {Number} list.luckeyCount 剩余抽奖次数
     * @apiSuccess (响应结果) {Number} list.historyIntegration 历史积分数量
     * @apiSuccess (响应结果) {Number} list.onLineStatus websockt在线状态，0：离线，1：在线
     * @apiSuccess (响应结果) {String} list.receiverDetailAddress 收货地址
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":1968,"pages":9631,"pageSize":3208,"list":[{"birthday":3728077325108,"memberLevelId":6302,"gender":6664,"city":"Ct4CDZ","icon":"uLMe","password":"OpxBaeIA1","historyIntegration":8134,"nickname":"hed","id":4874,"updateUser":"cQ2V","updateTime":"9Y","receiverDetailAddress":"LKYLL25H9R","version":"PQh0cpnE","onLineStatus":9680,"phone":"JZ5f","createTime":"1SRI3Yehj","sourceType":1783,"integration":2692,"growth":4131,"createUser":"GlmUI","job":"jeg","personalizedSignature":"0mp5","luckeyCount":7878,"username":"kGK8R93uz","status":4554}],"pageNum":1323}
     */
    @ApiOperation("会员信息查询:(分页查询，前端查询某个会员时也可以使用这个接口查询)")
    @PostMapping("/list")
    public PageVO<UmsUser> list(@RequestBody UmsUser umsUser,
                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(umsUser);
        return umsUserServiceImpl.selectPage(pageQO);
    }

    /**
     * @api {POST} /rest/user/register 注册
     * @apiVersion 1.0.0
     * @apiGroup 用户管理
     * @apiName add
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} memberLevelId
     * @apiParam (请求体) {String} username 用户名
     * @apiParam (请求体) {String} password 密码
     * @apiParam (请求体) {String} nickname 昵称
     * @apiParam (请求体) {String} phone 手机号码
     * @apiParam (请求体) {Number} status 帐号启用状态:0->启用；1->禁用
     * @apiParam (请求体) {String} createTime 注册时间
     * @apiParam (请求体) {String} icon 头像
     * @apiParam (请求体) {Number} gender 性别：0->未知；1->男；2->女
     * @apiParam (请求体) {Number} birthday 生日
     * @apiParam (请求体) {String} city 所做城市
     * @apiParam (请求体) {String} job 职业
     * @apiParam (请求体) {String} personalizedSignature 个性签名
     * @apiParam (请求体) {Number} sourceType 用户来源
     * @apiParam (请求体) {Number} integration 积分
     * @apiParam (请求体) {Number} growth 成长值
     * @apiParam (请求体) {Number} luckeyCount 剩余抽奖次数
     * @apiParam (请求体) {Number} historyIntegration 历史积分数量
     * @apiParam (请求体) {Number} onLineStatus websockt在线状态，0：离线，1：在线
     * @apiParam (请求体) {String} receiverDetailAddress 收货地址
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"birthday":1704459909425,"memberLevelId":7675,"gender":6471,"city":"CJLgd1","icon":"vsZ9y","password":"1NQI","historyIntegration":5502,"nickname":"qXEQw","id":7421,"updateUser":"W2RerEwH","updateTime":"owWO","receiverDetailAddress":"v","version":"LDcmD1bO","onLineStatus":2767,"phone":"XQ1cXXW","createTime":"NqN","sourceType":250,"integration":6795,"growth":7516,"createUser":"L1bf","job":"OfZH","personalizedSignature":"JVm","luckeyCount":9705,"username":"EKO","status":641}
     * @apiSuccess (响应结果) {Number} id id
     * @apiSuccess (响应结果) {Number} memberLevelId
     * @apiSuccess (响应结果) {String} username 用户名
     * @apiSuccess (响应结果) {String} password 密码
     * @apiSuccess (响应结果) {String} nickname 昵称
     * @apiSuccess (响应结果) {String} phone 手机号码
     * @apiSuccess (响应结果) {Number} status 帐号启用状态:0->启用；1->禁用
     * @apiSuccess (响应结果) {String} createTime 注册时间
     * @apiSuccess (响应结果) {String} icon 头像
     * @apiSuccess (响应结果) {Number} gender 性别：0->未知；1->男；2->女
     * @apiSuccess (响应结果) {Number} birthday 生日
     * @apiSuccess (响应结果) {String} city 所做城市
     * @apiSuccess (响应结果) {String} job 职业
     * @apiSuccess (响应结果) {String} personalizedSignature 个性签名
     * @apiSuccess (响应结果) {Number} sourceType 用户来源
     * @apiSuccess (响应结果) {Number} integration 积分
     * @apiSuccess (响应结果) {Number} growth 成长值
     * @apiSuccess (响应结果) {Number} luckeyCount 剩余抽奖次数
     * @apiSuccess (响应结果) {Number} historyIntegration 历史积分数量
     * @apiSuccess (响应结果) {Number} onLineStatus websockt在线状态，0：离线，1：在线
     * @apiSuccess (响应结果) {String} receiverDetailAddress 收货地址
     * @apiSuccess (响应结果) {String} version 版本号
     * @apiSuccess (响应结果) {String} createUser 创建人
     * @apiSuccess (响应结果) {String} createTime 创建时间
     * @apiSuccess (响应结果) {String} updateUser 修改人
     * @apiSuccess (响应结果) {String} updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"birthday":1701035750914,"memberLevelId":1747,"gender":8433,"city":"CEH","icon":"1","password":"xv","historyIntegration":1276,"nickname":"4","id":8061,"updateUser":"v9x","updateTime":"LU","receiverDetailAddress":"G9ihFmYqA","version":"iv8yHLgr","onLineStatus":563,"phone":"327","createTime":"dg4kk7cl4Z","sourceType":6668,"integration":5090,"growth":3152,"createUser":"Xi8b95Jh","job":"cUa","personalizedSignature":"lkVcRb","luckeyCount":6554,"username":"DNVYyFy8","status":2440}
     */
    @ApiOperation("会员注册:(发送短信时，将验证码返回给前端，由前端直接验证。不在后台接口中验证)")
    @PostMapping("/register")
    public UmsUser add(@RequestBody UmsUser umsUser) throws Exception {
        Assert.notNull(umsUser.getPhone(), "phone is not null [ 手机号不能为空 ]");
        Assert.notNull(umsUser.getNickname(), "Nickname is not null [ 真实名称不能为空 ]");
        Assert.notNull(umsUser.getPassword(), "Password is not null [ 密码不能为空 ]");
        return umsUserServiceImpl.register(umsUser);
    }

    /**
     * @api {POST} /rest/user/update 修改
     * @apiVersion 1.0.0
     * @apiGroup 用户管理
     * @apiName update
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} memberLevelId
     * @apiParam (请求体) {String} username 用户名
     * @apiParam (请求体) {String} password 密码
     * @apiParam (请求体) {String} nickname 昵称
     * @apiParam (请求体) {String} phone 手机号码
     * @apiParam (请求体) {Number} status 帐号启用状态:0->启用；1->禁用
     * @apiParam (请求体) {String} createTime 注册时间
     * @apiParam (请求体) {String} icon 头像
     * @apiParam (请求体) {Number} gender 性别：0->未知；1->男；2->女
     * @apiParam (请求体) {Number} birthday 生日
     * @apiParam (请求体) {String} city 所做城市
     * @apiParam (请求体) {String} job 职业
     * @apiParam (请求体) {String} personalizedSignature 个性签名
     * @apiParam (请求体) {Number} sourceType 用户来源
     * @apiParam (请求体) {Number} integration 积分
     * @apiParam (请求体) {Number} growth 成长值
     * @apiParam (请求体) {Number} luckeyCount 剩余抽奖次数
     * @apiParam (请求体) {Number} historyIntegration 历史积分数量
     * @apiParam (请求体) {Number} onLineStatus websockt在线状态，0：离线，1：在线
     * @apiParam (请求体) {String} receiverDetailAddress 收货地址
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"birthday":3081300571385,"memberLevelId":4186,"gender":5062,"city":"dg","icon":"ur7IVSjRA","password":"fdIJk9F","historyIntegration":7383,"nickname":"qAy3duRpE","id":4065,"updateUser":"ndSM","updateTime":"ywIsL5","receiverDetailAddress":"JWJ19H","version":"55Y9K9TZE","onLineStatus":978,"phone":"fV1","createTime":"K5EwlPgJ","sourceType":1161,"integration":3652,"growth":4507,"createUser":"iF1v","job":"OD","personalizedSignature":"2","luckeyCount":4681,"username":"OY","status":8075}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 8987
     */
    @ApiOperation("会员信息修改：（会员信息修改，所有信息都可以修改）")
    @PostMapping("/update")
    public int update(@RequestBody UmsUser umsUser) {
        Assert.notNull(umsUser.getId(), "id is not null [ 主键不能为空 ]");
        return umsUserServiceImpl.updateByPk(umsUser.getId(), umsUser);
    }

    /**
     * @api {POST} /rest/user/updateByPhone 根据手机号修改
     * @apiVersion 1.0.0
     * @apiGroup 用户管理
     * @apiName updateByPhone
     * @apiDescription 根据手机号修改
     * @apiParam (请求体) {Number} id id
     * @apiParam (请求体) {Number} memberLevelId
     * @apiParam (请求体) {String} username 用户名
     * @apiParam (请求体) {String} password 密码
     * @apiParam (请求体) {String} nickname 昵称
     * @apiParam (请求体) {String} phone 手机号码
     * @apiParam (请求体) {Number} status 帐号启用状态:0->启用；1->禁用
     * @apiParam (请求体) {String} createTime 注册时间
     * @apiParam (请求体) {String} icon 头像
     * @apiParam (请求体) {Number} gender 性别：0->未知；1->男；2->女
     * @apiParam (请求体) {Number} birthday 生日
     * @apiParam (请求体) {String} city 所做城市
     * @apiParam (请求体) {String} job 职业
     * @apiParam (请求体) {String} personalizedSignature 个性签名
     * @apiParam (请求体) {Number} sourceType 用户来源
     * @apiParam (请求体) {Number} integration 积分
     * @apiParam (请求体) {Number} growth 成长值
     * @apiParam (请求体) {Number} luckeyCount 剩余抽奖次数
     * @apiParam (请求体) {Number} historyIntegration 历史积分数量
     * @apiParam (请求体) {Number} onLineStatus websockt在线状态，0：离线，1：在线
     * @apiParam (请求体) {String} receiverDetailAddress 收货地址
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"birthday":518429789457,"memberLevelId":6132,"gender":5726,"city":"qAu","icon":"lhc0pQ7","password":"LejguVHJ6","historyIntegration":5408,"nickname":"REVj1P","id":7541,"updateUser":"J9k2ZRJC1C","updateTime":"OheKa0r2U","receiverDetailAddress":"bzG5mJgg5","version":"YO","onLineStatus":185,"phone":"gYkEPr","createTime":"52j0Ee","sourceType":8034,"integration":4187,"growth":2251,"createUser":"Pfi6my","job":"SObmKBKpx","personalizedSignature":"C7","luckeyCount":3768,"username":"9gr5ZU","status":8504}
     * @apiSuccess (响应结果) {Number} id id
     * @apiSuccess (响应结果) {Number} memberLevelId
     * @apiSuccess (响应结果) {String} username 用户名
     * @apiSuccess (响应结果) {String} password 密码
     * @apiSuccess (响应结果) {String} nickname 昵称
     * @apiSuccess (响应结果) {String} phone 手机号码
     * @apiSuccess (响应结果) {Number} status 帐号启用状态:0->启用；1->禁用
     * @apiSuccess (响应结果) {String} createTime 注册时间
     * @apiSuccess (响应结果) {String} icon 头像
     * @apiSuccess (响应结果) {Number} gender 性别：0->未知；1->男；2->女
     * @apiSuccess (响应结果) {Number} birthday 生日
     * @apiSuccess (响应结果) {String} city 所做城市
     * @apiSuccess (响应结果) {String} job 职业
     * @apiSuccess (响应结果) {String} personalizedSignature 个性签名
     * @apiSuccess (响应结果) {Number} sourceType 用户来源
     * @apiSuccess (响应结果) {Number} integration 积分
     * @apiSuccess (响应结果) {Number} growth 成长值
     * @apiSuccess (响应结果) {Number} luckeyCount 剩余抽奖次数
     * @apiSuccess (响应结果) {Number} historyIntegration 历史积分数量
     * @apiSuccess (响应结果) {Number} onLineStatus websockt在线状态，0：离线，1：在线
     * @apiSuccess (响应结果) {String} receiverDetailAddress 收货地址
     * @apiSuccess (响应结果) {String} version 版本号
     * @apiSuccess (响应结果) {String} createUser 创建人
     * @apiSuccess (响应结果) {String} createTime 创建时间
     * @apiSuccess (响应结果) {String} updateUser 修改人
     * @apiSuccess (响应结果) {String} updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"birthday":1000143703271,"memberLevelId":5692,"gender":8196,"city":"qTWHgg","icon":"69z","password":"R0qKtRib","historyIntegration":5460,"nickname":"ue","id":6803,"updateUser":"Ui","updateTime":"g3fmMCj2L7","receiverDetailAddress":"sKmfuuX9","version":"OrT","onLineStatus":5538,"phone":"UmPS9Chf2a","createTime":"rhaI0Wv0O","sourceType":6152,"integration":6477,"growth":727,"createUser":"sudOoH","job":"R9","personalizedSignature":"OJlfqRJ","luckeyCount":2363,"username":"v7jJO1zUZF","status":772}
     */
    @ApiOperation("会员信息修改：根据手机号修改信息（手机号是唯一的）")
    @PostMapping("/updateByPhone")
    public UmsUser updateByPhone(@RequestBody UmsUser umsUser) throws Exception {
        Assert.notNull(umsUser.getPhone(), "phone is not null [ 手机号不能为空 ]");
        return umsUserServiceImpl.updateByPhone(umsUser);
    }
}
