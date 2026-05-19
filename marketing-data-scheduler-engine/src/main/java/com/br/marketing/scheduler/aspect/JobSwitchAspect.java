package com.br.marketing.scheduler.aspect;

import com.br.marketing.infrastructure.service.speedconfig.MrpCommonConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 服务上线Job开关切面-Bridge
 */
@Component
@Aspect
@Slf4j
public class JobSwitchAspect {

    @Resource
    MrpCommonConfig mrpCommonConfig;

    @Around("execution(* com.br.marketing.scheduler.job..*.process(..))")
    public void handleJobSwitch(ProceedingJoinPoint jp) throws Throwable {
        //开关默认关闭
        Boolean schedulerEngineJobOnlineSwitch = mrpCommonConfig.getSchedulerEngineJobOnlineSwitch();
        Boolean JobOnlineSwitch = ObjectUtils.isNotEmpty(schedulerEngineJobOnlineSwitch) ? schedulerEngineJobOnlineSwitch : Boolean.FALSE;
        //未开启开关，正常执行
        if (!JobOnlineSwitch) {
            jp.proceed();
        } else {
            log.warn("schedulerEngine 正在上线，定时任务暂不执行,上线完成记得关闭开关");
        }
    }


}
