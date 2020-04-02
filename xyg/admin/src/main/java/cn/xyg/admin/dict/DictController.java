package cn.xyg.admin.dict;

import cn.xyg.comm.model.qo.PageQO;
import cn.xyg.comm.model.vo.PageVO;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.mbg.dict.SysDict;
import cn.xyg.mbg.dict.service.SysDictService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

/**
  *@Author: Limi
  *@Contact : qq(2393839633),Email(13924223985@163.com)
  *@Description: TODO: 字典管理
  *@Date: 2020/3/23 9:39
  *@Version: 1.0
  **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/rest/dict")
@Api(tags = "DictController", description = "字典管理（后期不在需要）")
public class DictController {
    @Autowired
    private SysDictService sysDictServiceImpl;

    @ApiOperation("查询字典表数据，支持条件、分页查询，不支持模糊查询")
    @PostMapping("/list")
    public PageVO<SysDict> list(@RequestBody SysDict sysDict,
                                @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum) throws Exception {
        PageQO pageQO = new PageQO(pageNum, pageSize);
        pageQO.setCondition(sysDict);
        return sysDictServiceImpl.selectPage(pageQO);
    }

    /**
     * @api {get} /index/:userName
     * @apiDescription  这只是一个测试的接口描述
     * @apiName index
     * @apiParam {String} userName 用户的姓名
     * @apiParam {Number} userAge 用户的年龄
     * @apiParamExample {json} Request-Example:
     * {
     *     "userName":"caojing",
     *     "userAge":12
     * }
     * @apiGroup index
     * @apiError userNotFound  The <code>id</code>
     * @apiSampleRequest /index
     */
    @ApiOperation("字典表数据：新增")
    @PostMapping("/add")
    public Long add(@RequestBody SysDict sysDict) throws Exception {
        Assert.notNull(sysDict.getDictCode(), "code is not null [ 字典编码不能为空 ]");
        Assert.notNull(sysDict.getDictValue(), "value is not null [ 字典值不能为空 ]");
        Assert.notNull(sysDict.getDictName(), "name is not null [ 字典名称不能为空 ]");
        return sysDictServiceImpl.insert(sysDict);
    }

    @ApiOperation("字典表数据：修改")
    @PostMapping("/update")
    public int update(@RequestBody SysDict sysDict) throws Exception {
        Assert.notNull(sysDict.getId(), "id is not null [ 主键不能为空 ]");
        Assert.notNull(sysDict.getDictCode(), "code is not null [ 字典编码不能为空 ]");
        Assert.notNull(sysDict.getDictValue(), "value is not null [ 字典值不能为空 ]");
        Assert.notNull(sysDict.getDictName(), "name is not null [ 字典名称不能为空 ]");
        return sysDictServiceImpl.updateByPkSelective(sysDict.getId(),sysDict);
    }
}
