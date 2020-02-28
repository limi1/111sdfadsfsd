package cn.xyg.comm.result.handler;

import cn.xyg.comm.result.DefaultErrorResult;
import cn.xyg.comm.result.PlatformResult;
import cn.xyg.comm.result.annotation.ResponseResult;
import cn.xyg.comm.result.interceptor.ResponseResultInterceptor;
import cn.xyg.comm.result.support.Result;
import cn.xyg.comm.util.JsonUtil;
import cn.xyg.comm.util.RequestContextHolderUtil;
import lombok.extern.log4j.Log4j2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import javax.servlet.http.HttpServletRequest;

/**
 * @Author Limi
 * @Description //TODO 接口响应体处理器
 * @Date 16:52 2019/7/11
 **/
@Log4j2
@ControllerAdvice
public class ResponseResultHandler implements ResponseBodyAdvice<Object> {

    private static final Logger log = LoggerFactory.getLogger(ResponseResultHandler.class);

    @Override
    public boolean supports(MethodParameter returnType,
                            Class<? extends HttpMessageConverter<?>> converterType) {
        log.info("统一管理返回报文:ResponseResultHandler");
        HttpServletRequest request = RequestContextHolderUtil.getRequest();
        Object attribute = request.getAttribute(ResponseResultInterceptor.RESPONSE_RESULT);
        log.info("attribute:{}", attribute);
        ResponseResult responseResultAnn = (ResponseResult) request
                .getAttribute(ResponseResultInterceptor.RESPONSE_RESULT);
        return responseResultAnn != null && !"NONE".equalsIgnoreCase(request.getHeader("Api-Style"));
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {
        log.info("统一管理返回报文:beforeBodyWrite");
        ResponseResult responseResultAnn = (ResponseResult) RequestContextHolderUtil.getRequest()
                .getAttribute(ResponseResultInterceptor.RESPONSE_RESULT);
        Class<? extends Result> resultClazz = responseResultAnn.value();
        if (resultClazz.isAssignableFrom(PlatformResult.class)) {
            log.info("body::::::{}",body);
            if (body instanceof DefaultErrorResult) {
                DefaultErrorResult defaultErrorResult = (DefaultErrorResult) body;
                log.info("defaultErrorResult::::::{}",defaultErrorResult);
                PlatformResult platformResult = new PlatformResult();
                platformResult.setCode(Integer.valueOf(defaultErrorResult.getCode()));
                platformResult.setMessage(defaultErrorResult.getMessage());
                platformResult.setData(defaultErrorResult);
                return platformResult;
            } else if (body instanceof String) {
                return JsonUtil.toJson(PlatformResult.success(body));
            }
            return PlatformResult.success(body);
        }
        return body;
    }

}
