package cn.xyg.admin.user;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mybaits.user.UmsUser;
import cn.xyg.mybaits.user.service.UmsUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Log4j2
@Transactional
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/user")
@Api(tags = "UserController", description = "会员管理")
public class UserController {
    @Autowired
    private UmsUserService umsUserServiceImpl;

    @ApiOperation("会员信息查询:(分页查询，前端查询某个会员时也可以使用这个接口查询)")
    @RequestMapping("/login")
    public UmsUser login(@RequestBody UmsUser umsUser) throws Exception {
        PageQO pageQO = new PageQO(1, 5);
        UmsUser user = new UmsUser();
        user.setPhone(umsUser.getPhone());
        user.setPassword(umsUser.getPassword());

        pageQO.setCondition(user);
        PageVO<UmsUser> page = umsUserServiceImpl.selectPage(pageQO);
        log.info("page:{}",page);
        List<UmsUser> list = page.getList();
        log.info("list:{}",list);
        if(null != list && list.size() != 0){
            return list.get(0);
        }
        return null;
    }

    @ApiOperation("会员信息查询:(分页查询，前端查询某个会员时也可以使用这个接口查询)")
    @RequestMapping("/list")
    public PageVO<UmsUser> list(@RequestBody UmsUser umsUser,
                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(umsUser);
        return umsUserServiceImpl.selectPage(pageQO);
    }

    @ApiOperation("会员注册:(发送短信时，将验证码返回给前端，由前端直接验证。不在后台接口中验证)")
    @RequestMapping("/register")
    public UmsUser add(@RequestBody UmsUser umsUser) throws Exception {
        Assert.notNull(umsUser.getPhone(), "phone is not null [ 手机号不能为空 ]");
        log.info(umsUser.toString());
        return umsUserServiceImpl.register(umsUser);
    }

    @ApiOperation("会员信息修改：（会员信息修改，所有信息都可以修改）")
    @RequestMapping("/update")
    public UmsUser update(@RequestBody UmsUser umsUser) throws Exception {
        Assert.notNull(umsUser.getPhone(), "phone is not null [ 手机号不能为空 ]");
        return umsUserServiceImpl.update(umsUser);
    }
}
