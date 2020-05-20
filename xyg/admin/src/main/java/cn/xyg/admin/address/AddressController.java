package cn.xyg.admin.address;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.address.UmsUserAddress;
import cn.xyg.mbg.address.service.UmsUserAddressService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
  *@Author: Limi
  *@Contact : qq(2393839633),Email(13924223985@163.com)
  *@Description: TODO: 地址信息控制台
  *@Date: 2020/3/21 20:40
  *@Version: 1.0
  **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/address")
@Api(tags = "AddressController", description = "地址管理")
public class AddressController {

    @Autowired
    private UmsUserAddressService umsUserAddressServiceImpl;


    @ApiOperation("查询字典表数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<UmsUserAddress> list(@RequestBody UmsUserAddress userAddress,
                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(userAddress);
        return umsUserAddressServiceImpl.selectPage(pageQO);
    }


    @ApiOperation("地址管理：新增")
    @PostMapping("/add")
    public Long add(@RequestBody UmsUserAddress userAddress) throws Exception {
        Assert.notNull(userAddress.getPhoneNumber(), "phoneNumber is not null [ 手机号不能为空 ]");
        Assert.notNull(userAddress.getName(), "name is not null [ 收货人名称不能为空 ]");
        Assert.notNull(userAddress.getUserId(), "userId is not null [ 会员编号不能为空 ]");
        Assert.notNull(userAddress.getDetailAddress(), "detailAddress is not null [ 详细地址不能为空 ]");
        return umsUserAddressServiceImpl.insert(userAddress);
    }

    @ApiOperation("地址管理：修改")
    @GetMapping("/asdfasdf")
    public int asdfasdf(HttpServletRequest request){
        String id = request.getParameter("id");
        log.info("id:{}",id);
//        log.info(userAddress.toString());
//        Assert.notNull(userAddress.getId(), "id is not null [ 主键不能为空 ]");
        return 1;
    }

    @ApiOperation("地址管理：修改")
    @PostMapping("/update")
    public int update(@RequestBody UmsUserAddress userAddress){
        Assert.notNull(userAddress.getId(), "id is not null [ 主键不能为空 ]");
        Assert.notNull(userAddress.getPhoneNumber(), "phoneNumber is not null [ 手机号不能为空 ]");
        Assert.notNull(userAddress.getName(), "name is not null [ 收货人名称不能为空 ]");
        Assert.notNull(userAddress.getUserId(), "userId is not null [ 会员编号不能为空 ]");
        Assert.notNull(userAddress.getDetailAddress(), "detailAddress is not null [ 详细地址不能为空 ]");
        return umsUserAddressServiceImpl.updateByPk(userAddress.getId(),userAddress);
    }

    @ApiOperation("地址管理：删除")
    @GetMapping("/delete/{id}")
    public int delete(@PathVariable("id") Long id) {
        Assert.notNull(id, "id is not null [ 主键不能为空 ]");
        return umsUserAddressServiceImpl.deleteByPk(id);
    }

}
