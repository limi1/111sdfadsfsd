//package cn.xyg.admin.dysms;
//
//
//
//import cn.xyg.comm.util.DateUtil;
//import cn.xyg.mbg.sms.constants.SmsConstants;
//import cn.xyg.mbg.sms.service.IDysmsService;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.ApiOperation;
//import io.swagger.annotations.ApiResponse;
//import io.swagger.annotations.ApiResponses;
//import lombok.extern.log4j.Log4j2;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.util.Assert;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.util.Arrays;
//import java.util.regex.Pattern;
//
//
///**
// * 短信业务
// */
//@Log4j2
//@RestController
//@Api(value = "短信业务",description = "短信业务")
//@ApiResponses(value = {@ApiResponse(code = 200, message = "success")})
//@RequestMapping(value = "/1.1/sms",method = {RequestMethod.GET, RequestMethod.POST})
//public class DysmsController {
//
//    @Autowired
//    private IDysmsService dysmsService;
//
//    /**
//     * 短信发送
//     * @param phone
//     * @param smsType
//     * @param response
//     * @param request
//     * @return
//     * @throws Exception
//     */
//    @ApiOperation(value = "短信发送", notes = "短信发送")
//    @RequestMapping(value = "/sendSms")
//    public String sendSms(@RequestParam(value = "phone", required = false) String phone,
//                          @RequestParam(value = "smsType", required = false) String smsType,
//                          HttpServletResponse response,
//                          HttpServletRequest request) throws Exception{
//        if(phone.isEmpty() || smsType.isEmpty() || "".equals(phone) || "".equals(smsType)){
//            Assert.notNull(phone, "phone is not null [ 手机号不能为空 ]");
//            Assert.notNull(smsType, "smsType is not null [ 短信类型不能为空 ]");
//        }
//
//        //发送短信类型
//        boolean partnerStatusFlag = Arrays.asList(SmsConstants.SMS_TYPE_ARRAY).contains(smsType);
//        if(!partnerStatusFlag){
//            throw new Exception("短信类型错误！！");
//        }
//
//        //手机号检验
//        if(!Pattern.matches(SmsConstants.PHONE_REGEX_MOBILE,phone)){
//            throw new Exception("手机号验证失败！！");
//        }
//        return dysmsService.sendSms(phone, smsType);
//    }
//
//
//    /**
//     * 短信查询API
//     * @param phone
//     * @param smsBizId
//     * @param sendDate
//     * @param pages
//     * @param rows
//     * @param response
//     * @param request
//     * @return
//     * @throws Exception
//     */
//    @ApiOperation(value = "短信查询API", notes = "短信查询API")
//    @RequestMapping(value = "/querySendDetails")
//    public Object querySendDetails(@RequestParam(value = "phone", required = false) String phone,
//                                   @RequestParam(value = "smsBizId", required = false) String smsBizId,
//                                   @RequestParam(value = "sendDate", required = false) String sendDate,
//                                   @RequestParam(value = "pages", required = false, defaultValue = "1") Integer pages,
//                                   @RequestParam(value = "rows", required = false, defaultValue = "10") Integer rows,
//                                   HttpServletResponse response,
//                                   HttpServletRequest request) throws Exception{
//
//        if(phone.isEmpty() || sendDate.isEmpty() || "".equals(phone) || "".equals(sendDate)){
//        }
//
//        //验证时间是否在30天内
//        if(!DateUtil.isValidDate(sendDate)){
//            throw new Exception("查询时间不能超过30天");
//        }
//
//        //发送短信类型
////        boolean partnerStatusFlag = Arrays.asList(SmsConstants.SMS_TYPE_ARRAY).contains(smsType);
////        if(!partnerStatusFlag){
////            throw new Exception("短信类型错误！！");
////        }
//
//        //手机号检验
//        if(!Pattern.matches(SmsConstants.PHONE_REGEX_MOBILE,phone)){
//            throw new Exception("手机号验证失败！！");
//        }
//
//        return dysmsService.sendDetails(phone, smsBizId, sendDate, pages, rows);
//    }
//
//
////    /**
////     * 短信批量发送API
////     * @param phone
////     * @param smsType
////     * @param signName
////     * @param smsUpExtendCode
////     * @param response
////     * @param request
////     * @return
////     * @throws Exception
////     */
////    @ApiOperation(value = "短信批量发送API", notes = "短信批量发送API")
////    @RequestMapping(value = "/sendBatchSms")
////    public Result sendBatchSms(@RequestParam(value = "phone", required = false) String phone,
////                               @RequestParam(value = "smsType", required = false) String smsType,
////                               @RequestParam(value = "signName", required = false) String signName,
////                               @RequestParam(value = "smsUpExtendCode", required = false) String smsUpExtendCode,
////                               HttpServletResponse response,
////                               HttpServletRequest request) throws Exception{
////
////        if(phone.isEmpty() || smsType.isEmpty() || "".equals(smsType) || "".equals(phone)){
////            return ResultUtils.response(ResultEnum.ROULETTEP_NOT);
////        }
////
////        //发送短信类型
////        boolean partnerStatusFlag = Arrays.asList(BaseConstants.SMS_TYPE_ARRAY).contains(smsType);
////        if(!partnerStatusFlag){
////            return ResultUtils.response(ResultEnum.SMS_TYPE_ERROR_INFO);
////        }
////
////        //手机号 循环检验
////        JSONArray phone_encode = JSON.parseArray(phone);
////        if (phone_encode.size() <= 0 || phone_encode.size() > 100) {
////            return ResultUtils.response(ResultEnum.SMS_SEND_BATCH_NUMBER_ERROR_INFO);
////        }
////
////        for (int i = 0;i < phone_encode.size(); i++){
////            if(!Pattern.matches(BaseConstants.PHONE_REGEX_MOBILE,phone_encode.get(i).toString())){
////                return ResultUtils.response(ResultEnum.PHONE_ERROR_INFO);
////            }
////        }
////
////        boolean result = dysmsService.sendBatchSms(phone, signName, smsType, smsUpExtendCode);
////
////        if(result) {
////            return ResultUtils.response(result);
////        }else{
////            return ResultUtils.response(ResultEnum.ERROR);
////        }
////    }
//
//
//}
