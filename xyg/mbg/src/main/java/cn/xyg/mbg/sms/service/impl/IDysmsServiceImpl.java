//package cn.xyg.mybaits.sms.service.impl;
//
//
//import cn.xyg.comm.util.DateUtil;
//import cn.xyg.mybaits.sms.constants.SmsConstants;
//import cn.xyg.mybaits.sms.service.IDysmsService;
//import com.alibaba.fastjson.JSON;
//import com.alibaba.fastjson.JSONArray;
//import com.aliyuncs.DefaultAcsClient;
//import com.aliyuncs.IAcsClient;
//import com.aliyuncs.dysmsapi.model.v20170525.*;
//import com.aliyuncs.exceptions.ClientException;
//import com.aliyuncs.http.MethodType;
//import com.aliyuncs.profile.DefaultProfile;
//import com.aliyuncs.profile.IClientProfile;
//import lombok.extern.log4j.Log4j2;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.regex.Pattern;
//
//@Log4j2
//@Service
//public class IDysmsServiceImpl implements IDysmsService {
//
////    @Autowired
////    private RedisUtils redisUtils;
//
//    /**
//     * 短信发送API
//     * @param phone
//     * @return
//     */
//    @Override
//    public String sendSms(String phone, String smsType) throws Exception {
//        String codeString = null;
//        if(Pattern.matches(SmsConstants.ALI_ACCESS_KEY_ID, "^[*]*") || Pattern.matches(SmsConstants.ALI_ACCESS_KEY_SECRET, "^[*]*")){
//            throw new Exception("请设置短信基本配置 [SmsConstants.ALI_ACCESS_KEY_ID 或者 ALI_ACCESS_KEY_SECRET] ");
//        }
//        //初始化ascClient,暂时不支持多region（请勿修改）
//        IClientProfile profile = DefaultProfile.getProfile("cn-hangzhou", SmsConstants.ALI_ACCESS_KEY_ID, SmsConstants.ALI_ACCESS_KEY_SECRET);
//
//        try{
//            DefaultProfile.addEndpoint("cn-hangzhou", "cn-hangzhou", SmsConstants.ALI_SMS_PROSUCT, SmsConstants.ALI_SMS_API_URL);
//            IAcsClient acsClient = new DefaultAcsClient(profile);
//            //组装请求对象
//            SendSmsRequest request = new SendSmsRequest();
//            //使用post提交
//            request.setMethod(MethodType.POST);
//            //必填:待发送手机号。支持以逗号分隔的形式进行批量调用，批量上限为1000个手机号码,批量调用相对于单条调用及时性稍有延迟,验证码类型的短信推荐使用单条调用的方式；发送国际/港澳台消息时，接收号码格式为国际区号+号码，如“85200000000”
//            request.setPhoneNumbers(phone);
//            //必填:短信签名-可在短信控制台中找到
//            request.setSignName(SmsConstants.ALI_SMS_SIGN_NAME);
//            //必填:短信模板-可在短信控制台中找到，发送国际/港澳台消息时，请使用国际/港澳台短信模版
//            request.setTemplateCode(smsType(smsType));
//            //可选:模板中的变量替换JSON串,如模板内容为"亲爱的${name},您的验证码为${code}"时,此处的值为
//            //友情提示:如果JSON中需要带换行符,请参照标准的JSON协议对换行符的要求,比如短信内容中包含\r\n的情况在JSON中需要表示成\\r\\n,否则会导致JSON在服务端解析失败
//            codeString = String.valueOf((int)((Math.random()*8+1)*100000+Math.random()*100000));
//            request.setTemplateParam("{\"code\":\"" + codeString + "\"}");
//            //发送短信请求
//            SendSmsResponse sendSmsResponse = acsClient.getAcsResponse(request);
//            System.out.println("===sendSmsCode===" + sendSmsResponse.getCode() + "===sendSmsBizId===" + sendSmsResponse.getBizId());
//
//            if(sendSmsResponse.getCode() != null && sendSmsResponse.getCode().equals("OK")) {
//                //存储redis
//                String redisName = SmsConstants.MB_SMS_CODE_PHONE + smsType(smsType) + "_" + phone;
////                redisUtils.setRedisTime(redisName, codeString, SmsConstants.ASSETCENTER_BUSNESS_FLAG);
//            }
//        }catch (ClientException e){
//            e.printStackTrace();
//            throw new Exception("短信发送失败！！！{}"+e.getMessage());
//        }
//
//        return codeString;
//    }
//
//    /**
//     * 验证短信验证码接口
//     * @param phone
//     * @param smsType
//     * @param verifyCode
//     * @return
//     */
//    @Override
//    public boolean verifySendSms(String phone, String smsType, String verifyCode){
//        boolean result = false;
//
//        //查询redis
//        String redisName = SmsConstants.MB_SMS_CODE_PHONE + smsType(smsType) + "_" + phone;
////        String codeString = redisUtils.getRedis(redisName, SmsConstants.ASSETCENTER_BUSNESS_FLAG);
////        if(codeString.equals(verifyCode)){
////            result = true;
////        }
//
//        return result;
//    }
//
//    /**
//     * 短信查询API
//     * @param phone
//     * @return
//     */
//    @Override
//    public Object sendDetails(String phone,String smsBizId,String sendDate,Integer pages,Integer rows){
//        Object result = null;
//        //初始化ascClient
//        IClientProfile profile = DefaultProfile.getProfile("cn-hangzhou", SmsConstants.ALI_ACCESS_KEY_ID, SmsConstants.ALI_ACCESS_KEY_SECRET);
//
//        try{
//            DefaultProfile.addEndpoint("cn-hangzhou", "cn-hangzhou", SmsConstants.ALI_SMS_PROSUCT, SmsConstants.ALI_SMS_API_URL);
//            IAcsClient acsClient = new DefaultAcsClient(profile);
//            //组装请求对象
//            QuerySendDetailsRequest request = new QuerySendDetailsRequest();
//            //必填-号码
//            request.setPhoneNumber(phone);
//            if(smsBizId !=null && !"".equals(smsBizId) && !smsBizId.isEmpty()){
//                //可选-调用发送短信接口时返回的BizId
//                request.setBizId(smsBizId);
//            }
//            //必填-短信发送的日期 支持30天内记录查询（可查其中一天的发送数据），格式yyyyMMdd
//            request.setSendDate(DateUtil.formatDateTime(sendDate, DateUtil.NOMARK_DATETIME_DAY));
//            //必填-页大小
//            request.setPageSize(Long.valueOf(rows));
//            //必填-当前页码从1开始计数
//            request.setCurrentPage(Long.valueOf(pages));
//            //hint 此处可能会抛出异常，注意catch
//            QuerySendDetailsResponse querySendDetailsResponse = acsClient.getAcsResponse(request);
//            System.out.println("===sendDetailsTime===" + DateUtil.formatDateTime(sendDate, DateUtil.NOMARK_DATETIME_DAY));
//            System.out.println("===sendDetailsCode===" + querySendDetailsResponse.getCode());
//            System.out.println("===getSmsSendDetailDTOs===" + querySendDetailsResponse.getSmsSendDetailDTOs());
//            //获取返回结果
//            if(querySendDetailsResponse.getCode() != null && querySendDetailsResponse.getCode().equals("OK")){
//                result = querySendDetailsResponse.getSmsSendDetailDTOs();
//            }
//
//        }catch (ClientException e){
//            System.out.println(e.getMessage());
//        }
//        return result;
//    }
//
//    /**
//     * 短信批量发送API
//     * @param phone
//     * @return
//     */
//    @Override
//    public boolean sendBatchSms(String phone,String signName,String smsType,String smsUpExtendCode){
//        boolean result = false;
//        JSONArray phoneEncode = JSON.parseArray(phone);
//        //初始化ascClient
//        IClientProfile profile = DefaultProfile.getProfile("cn-hangzhou", SmsConstants.ALI_ACCESS_KEY_ID, SmsConstants.ALI_ACCESS_KEY_SECRET);
//
//        try{
//            DefaultProfile.addEndpoint("cn-hangzhou", "cn-hangzhou", SmsConstants.ALI_SMS_PROSUCT, SmsConstants.ALI_SMS_API_URL);
//            IAcsClient acsClient = new DefaultAcsClient(profile);
//            //组装请求对象
//            SendBatchSmsRequest request = new SendBatchSmsRequest();
//            //使用post提交
//            request.setMethod(MethodType.POST);
//            //必填:待发送手机号。支持JSON格式的批量调用，批量上限为100个手机号码,批量调用相对于单条调用及时性稍有延迟,验证码类型的短信推荐使用单条调用的方式
//            request.setPhoneNumberJson(phone);
//            //必填:短信签名-支持不同的号码发送不同的短信签名
//            if(signName == null || signName.isEmpty() || "".equals(signName)){
//                request.setSignNameJson(signNameLength(phoneEncode.size()));
//            }else{
//                request.setSignNameJson(signName);
//            }
//            //必填:短信模板-可在短信控制台中找到
//            request.setTemplateCode(smsType(smsType));
//            //必填:模板中的变量替换JSON串,如模板内容为"亲爱的${name},您的验证码为${code}"时,此处的值为
//            //友情提示:如果JSON中需要带换行符,请参照标准的JSON协议对换行符的要求,比如短信内容中包含\r\n的情况在JSON中需要表示成\\r\\n,否则会导致JSON在服务端解析失败
//            String templateParam = setTemplateParamLength(phoneEncode.size());
//            request.setTemplateParamJson(templateParam);
//            if(smsUpExtendCode != null && !"".equals(smsUpExtendCode) && !smsUpExtendCode.isEmpty()){
//                //可选-上行短信扩展码(扩展码字段控制在7位或以下，无特殊需求用户请忽略此字段)
//                request.setSmsUpExtendCodeJson(smsUpExtendCode);
//            }
//            //请求失败这里会抛ClientException异常
//            SendBatchSmsResponse sendSmsResponse = acsClient.getAcsResponse(request);
//            System.out.println("===sendBatchSmsCode===" + sendSmsResponse.getCode());
//            if(sendSmsResponse.getCode() != null && sendSmsResponse.getCode().equals("OK")) {
//                //redis存储
//                boolean redisResult = setRedisSendBatchSms(phoneEncode,templateParam,smsType);
//                System.out.println("===sendBatchSmsRedis===：" + redisResult);
//                result = true;
//            }
//        }catch (ClientException e){
//            System.out.println(e.getMessage());
//        }
//        return result;
//    }
//
//    /**
//     * 短信验证码类型---对应关系
//     * @param smsType
//     * @return
//     */
//    private String smsType(String smsType){
//        switch (smsType){
//            case SmsConstants.MB_SMS_ID_CARD_CODE:
//                return SmsConstants.ALI_SMS_ID_CARD_CODE;
//            default:
//                return null;
//        }
//    }
//
//    /**
//     * signName数组
//     * @param strLength
//     * @return
//     */
//    private String signNameLength(Integer strLength){
//        String signNameString = "";
//        if(strLength > 0){
//            ArrayList list = new ArrayList();
//            for (int i = 0;i < strLength;i++){
//                list.add(SmsConstants.ALI_SMS_SIGN_NAME);
//            }
//            signNameString = JSON.toJSONString(list);
//        }
//        return signNameString;
//    }
//
//    /**
//     * code数组
//     * @param strLength
//     * @return
//     */
//    private String setTemplateParamLength(Integer strLength){
//        String signNameString = "";
//        if(strLength > 0){
//            ArrayList list = new ArrayList();
//            for (int i = 0;i < strLength;i++){
//                Map map = new HashMap();
//                map.put("code", String.valueOf((int)((Math.random()*8+1)*100000+Math.random()*100000)));
//                list.add(map);
//            }
//            signNameString = JSON.toJSONString(list);
//        }
//        return signNameString;
//    }
//
//    /**
//     * redis-存储短信批量发送API
//     * @return
//     */
//    private boolean setRedisSendBatchSms(JSONArray phoneEncode, String templateParam, String smsType){
//        boolean result = false;
//
//        JSONArray templateParamEncode = JSON.parseArray(templateParam);
//        if(phoneEncode.size() > 0 && !templateParam.isEmpty()) {
//            for (int i = 0;i < phoneEncode.size();i++){
//                String redisName = SmsConstants.MB_SMS_BATCH_CODE_PHONE + smsType(smsType) + "_" + phoneEncode.get(i).toString();
////                redisUtils.setRedisTime(redisName, templateParamEncode.getJSONObject(i).getString("code"), SmsConstants.ASSETCENTER_BUSNESS_FLAG);
//            }
//            result = true;
//        }
//        return result;
//    }
//
//}
