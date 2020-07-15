package cn.xyg.admin.admin;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.comm.result.exceptions.DataNotFoundException;
import cn.xyg.mbg.admin.UmsAdmin;
import cn.xyg.mbg.admin.service.UmsAdminService;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName:AdminController
 * @Description: TODO:
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/6/28 9:49
 * @Version: 1.0
 **/
@Log4j2
@ResponseBody
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/admin")
@Api(tags = "AdminController", description = "后台管理")
public class AdminController {
    @Autowired
    private UmsAdminService umsAdminServiceImpl;

    /**
     * @api {POST} /rest/admin/list list
     * @apiVersion 1.0.0
     * @apiGroup 后台用户管理
     * @apiName list
     * @apiParam (请求参数) {Number} pageSize
     * @apiParam (请求参数) {Number} pageNum
     * @apiParamExample 请求参数示例
     * pageSize=3710&pageNum=6436
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {String} username
     * @apiParam (请求体) {String} password
     * @apiParam (请求体) {String} icon 头像
     * @apiParam (请求体) {String} email 邮箱
     * @apiParam (请求体) {String} nickName 昵称
     * @apiParam (请求体) {String} note 备注信息
     * @apiParam (请求体) {Number} loginTime 最后登录时间
     * @apiParam (请求体) {Number} status 帐号启用状态：0->禁用；1->启用
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"t","nickName":"Lwxk","icon":"A","updateUser":"2xn2dU","updateTime":"Hih","version":"t4WjLV","password":"wUP","loginTime":1409491560959,"createTime":"lmyJqe","createUser":"dMOhDg","id":6753,"email":"FL","username":"ygu","status":8871}
     * @apiSuccess (响应结果) {Number} pageNum
     * @apiSuccess (响应结果) {Number} pageSize
     * @apiSuccess (响应结果) {Number} total
     * @apiSuccess (响应结果) {Number} pages
     * @apiSuccess (响应结果) {Array} list
     * @apiSuccess (响应结果) {Number} list.id
     * @apiSuccess (响应结果) {String} list.username
     * @apiSuccess (响应结果) {String} list.password
     * @apiSuccess (响应结果) {String} list.icon 头像
     * @apiSuccess (响应结果) {String} list.email 邮箱
     * @apiSuccess (响应结果) {String} list.nickName 昵称
     * @apiSuccess (响应结果) {String} list.note 备注信息
     * @apiSuccess (响应结果) {Number} list.loginTime 最后登录时间
     * @apiSuccess (响应结果) {Number} list.status 帐号启用状态：0->禁用；1->启用
     * @apiSuccess (响应结果) {String} list.version 版本号
     * @apiSuccess (响应结果) {String} list.createUser 创建人
     * @apiSuccess (响应结果) {String} list.createTime 创建时间
     * @apiSuccess (响应结果) {String} list.updateUser 修改人
     * @apiSuccess (响应结果) {String} list.updateTime 修改时间
     * @apiSuccessExample 响应结果示例
     * {"total":1585,"pages":8595,"pageSize":2973,"list":[{"note":"1CQ0zZ27","nickName":"F","icon":"PTAkp0RcZA","updateUser":"3BB5EKsTp","updateTime":"io","version":"vg","password":"dQrNFQ","loginTime":803950336212,"createTime":"83fh4tb","createUser":"yi0m","id":487,"email":"vvmaYklp","username":"Nd0","status":2443}],"pageNum":452}
     */
    @ApiOperation("后台用户查询")
    @PostMapping("/list")
    public PageVO<UmsAdmin> list(@RequestBody UmsAdmin umsAdmin,
                                 @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                 @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(umsAdmin);
        return umsAdminServiceImpl.selectPage(pageQO);
    }


    @ApiOperation("后台用户登录")
    @PostMapping("/login")
    public UmsAdmin login(@RequestBody UmsAdmin umsAdmin) throws Exception {
        PageQO pageQO = new PageQO(1, 1);
        UmsAdmin admin = new UmsAdmin();
        admin.setUsername(umsAdmin.getUsername());
        admin.setPassword(umsAdmin.getPassword());
        pageQO.setCondition(admin);
        PageVO<UmsAdmin> umsAdminPageVO = umsAdminServiceImpl.selectPage(pageQO);
        List<UmsAdmin> list = umsAdminPageVO.getList();
//        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//        token = jwtTokenUtil.generateToken(userDetails);
        if (null != list && list.size() == 1) {
            return list.get(0);
        } else {
            throw new DataNotFoundException();
        }
    }


    @ApiOperation(value = "获取当前登录用户信息")
    @RequestMapping(value = "/info", method = RequestMethod.GET)
    public Map<String, Object> getAdminInfo(
            Principal principal) {
//        if (principal == null) {
//            throw new RuntimeException("值不能为空");
//        }
//        log.info("principal:", JSON.toJSONString(principal));
//        String username = principal.getName();
//        UmsAdmin umsAdmin = umsAdminServiceImpl.getAdminByUsername(username);
//        Map<String, Object> data = new HashMap<>();
//        data.put("username", umsAdmin.getUsername());
//        data.put("roles", new String[]{"TEST"});
//        data.put("menus", roleService.getMenuList(umsAdmin.getId()));
//        data.put("icon", umsAdmin.getIcon());
        return null;
    }

    /**
     * @api {POST} /rest/admin/add add
     * @apiVersion 1.0.0
     * @apiGroup 后台用户管理
     * @apiName add
     * @apiParam (请求体) {Number} id
     * @apiParam (请求体) {String} username
     * @apiParam (请求体) {String} password
     * @apiParam (请求体) {String} icon 头像
     * @apiParam (请求体) {String} email 邮箱
     * @apiParam (请求体) {String} nickName 昵称
     * @apiParam (请求体) {String} note 备注信息
     * @apiParam (请求体) {Number} loginTime 最后登录时间
     * @apiParam (请求体) {Number} status 帐号启用状态：0->禁用；1->启用
     * @apiParam (请求体) {String} version 版本号
     * @apiParam (请求体) {String} createUser 创建人
     * @apiParam (请求体) {String} createTime 创建时间
     * @apiParam (请求体) {String} updateUser 修改人
     * @apiParam (请求体) {String} updateTime 修改时间
     * @apiParamExample 请求体示例
     * {"note":"zqxkdB8Qiy","nickName":"Om1nY6x","icon":"LgiN","updateUser":"gE9T2XTEUZ","updateTime":"2zVcHhIb","version":"hhfCt","password":"1ll","loginTime":3093579037947,"createTime":"YA0iGQkDh","createUser":"H6jr5x75","id":6458,"email":"hVIogHBW","username":"IFM5","status":977}
     * @apiSuccess (响应结果) {Number} response
     * @apiSuccessExample 响应结果示例
     * 7093
     */
    @ApiOperation("新增后台用户")
    @PostMapping("/add")
    public Long add(@RequestBody UmsAdmin umsAdmin) throws Exception {
        Assert.notNull(umsAdmin.getPassword(), "Password is not null [ 密码不能为空 ]");
        Assert.notNull(umsAdmin.getNickName(), "nickName is not null [ 昵称不能为空 ]");
        Assert.notNull(umsAdmin.getUsername(), "userName is not null [ 用户名称不能为空 ]");
        return umsAdminServiceImpl.saveOrUpdate(umsAdmin);
    }
}
