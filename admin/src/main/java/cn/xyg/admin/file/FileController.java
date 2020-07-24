package cn.xyg.admin.file;

import cn.xyg.comm.file.UploadFileUtil;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.comm.util.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;

/**
 * @ClassName:FileController
 * @Description: TODO:
 * @Author: Limi
 * @Contact : qq(2393839633),Email(13924223985@163.com)
 * @Date: 2020/4/1 14:05
 * @Version: 1.0
 **/

@Log4j2
@RestController
@ResponseResult // 正常情况下统一返回格式需要增加这个注解，错误情况架构会自动捕捉异常
@RequestMapping("/file")
@Api(tags = "FileController", description = "文件上传")
public class FileController extends UploadFileUtil{

    /**
     * @api {POST} /file/uploads 上传文件
     * @apiVersion 1.0.0
     * @apiGroup 文件上传
     * @apiName uploadFile
     * @apiDescription 可批量上传文件
     * @apiParam (请求参数) {String} type
     * @apiParamExample 请求参数示例
     * type=qMISoeg
     * @apiSuccess (响应结果) {Object} response
     * @apiSuccessExample 响应结果示例
     * null
     */
    @ApiOperation("商品图片批量上传")
    @RequestMapping(value = "/uploads", method = RequestMethod.POST)
    @ApiImplicitParam(name = "type", value = "待定", required = false, paramType = "query", dataType = "String")
    private void uploadFile(HttpServletRequest request,
//                            HttpServletResponse response,
                            @RequestParam(value = "type", required = false) String type) throws Exception {
        MultipartHttpServletRequest multiRequest = (MultipartHttpServletRequest) request;
        multiRequest.getFileMap();
        MultipartFile file = multiRequest.getFile("file");
        log.info(file.getSize());
        super.uploadFile(multiRequest,"E:");
    }

    @Override
    public Object saveMassage(File file) {
        return null;
    }
}
