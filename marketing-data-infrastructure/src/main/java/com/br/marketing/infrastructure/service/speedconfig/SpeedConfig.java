package com.br.marketing.infrastructure.service.speedconfig;

import com.alibaba.fastjson.JSON;
import com.br.speed.client.SpeedMgrBean;
import com.br.speed.client.common.append.ISpeedAppendPipeline;
import com.google.common.base.Splitter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;
import java.util.regex.Pattern;

@Slf4j
@Component
public class SpeedConfig implements ISpeedAppendPipeline {

    final static String _regexOfannotation = "^#.*$";

    @Bean(name = "speedMgrBean", destroyMethod = "destroy")
    public SpeedMgrBean speedMgrBean() {
        SpeedMgrBean speedMgrBeanConfig = new SpeedMgrBean();
        speedMgrBeanConfig.setScanPackage("com.br");
        return speedMgrBeanConfig;
    }

    @Override
    public void reloadSpeedFile(String s, String s1, String s2, ApplicationContext applicationContext) throws Exception {
        switch (s1) {
            case SpeedNameSpace.MARKETINGCOMMON:
                Object marketingCommonConfig = applicationContext.getBean("marketingCommonConfig");
                setValue(marketingCommonConfig, s2);
                break;
            case SpeedNameSpace.MRPCOMMON:
                Object mrpCommonConfig = applicationContext.getBean("mrpCommonConfig");
                setValue(mrpCommonConfig, s2);
                break;
            default:
                break;
        }
        if (log.isInfoEnabled()) {
            log.info(s.concat("======").concat(s1).concat(s2));
        }
    }


    @Override
    public void onError(String s, String s1, byte[] bytes, Long aLong, ApplicationContext applicationContext, Exception e) throws Exception {
        log.error(String.format("speed报错：%s",e.getMessage()),e);
    }

    @Override
    public void reloadSpeedItem(String s, String s1, String s2, ApplicationContext applicationContext) throws Exception {

    }

    <T> void setValue(T config, String path) {
        try (FileReader read = new FileReader(path);
             BufferedReader br = new BufferedReader(read);) {
            String row;

            while ((row = br.readLine()) != null) {
                row = row.trim();
                if (StringUtils.isEmpty(row)) {
                    continue;
                }
                if (Pattern.matches(_regexOfannotation, row)) {
                    continue;
                }
                List<String> content = Splitter.on("=").splitToList(row);
                String fieldNm = content.get(0);
                String fieldValue = content.get(1);
                Field field = null;
                try {
                    field = config.getClass().getDeclaredField(fieldNm);
                    field.setAccessible(true);
                    assignmentFieldValue(config, field, fieldValue);
                } catch (NoSuchFieldException e) {
//                    String msg = AlertLog.buildWarnMessage(AlarmSendCodeEnum.EXCEPTION_SPEEDCOMMONCONFIG.getCode(), "该服务Speed配置不存在字段:".concat(fieldNm), "marketingCommonConfig提示");
//                    log.warn(msg);
                } catch (IllegalAccessException e) {
                    log.error(e.getMessage(),e);
                } catch (Exception ex){
                    log.error(ex.getMessage(),ex);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    <T> void assignmentFieldValue(T config, Field field, String fieldValue) throws IllegalAccessException {
        if (field.getType().equals(String.class)) {
            field.set(config, fieldValue);
        } else if (field.getType().equals(Integer.class)) {
            field.set(config, Integer.valueOf(fieldValue));
        } else if (field.getType().equals(Long.class)) {
            field.set(config, Long.valueOf(fieldValue));
        } else if (field.getType().equals(Double.class)) {
            field.set(config, Double.valueOf(fieldValue));
        } else if (field.getType().equals(Float.class)) {
            field.set(config, Float.valueOf(fieldValue));
        } else if (field.getType().equals(Boolean.class)) {
            field.set(config, Boolean.valueOf(fieldValue));
        }  else {
            Object o = JSON.parseObject(fieldValue, field.getType());
            field.set(config, o);
        }
    }
}
