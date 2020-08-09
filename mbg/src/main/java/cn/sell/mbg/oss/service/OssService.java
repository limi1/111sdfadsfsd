package cn.sell.mbg.oss.service;

import cn.sell.mbg.oss.dto.OssCallbackDTO;
import cn.sell.mbg.oss.dto.OssCallbackResult;
import cn.sell.mbg.oss.vo.OssPolicyVO;

import javax.servlet.http.HttpServletRequest;

/**
 * oss上传管理Service
 * Created by macro on 2018/5/17.
 */
public interface OssService {
    /**
     * oss上传策略生成
     */
    OssPolicyVO policy();

    /**
     * oss上传成功回调
     */
    OssCallbackResult callback(HttpServletRequest request);
}
