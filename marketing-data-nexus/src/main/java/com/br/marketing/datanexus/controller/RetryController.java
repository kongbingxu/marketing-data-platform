package com.br.marketing.datanexus.controller;

import com.br.marketing.infrastructure.domain.pushexport.retry.RetrieverService;
import com.br.marketing.infrastructure.domain.pushexport.retry.RetryDbProcessor;
import com.br.marketing.infrastructure.domain.pushexport.retry.SpringRetryService;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/retry")
@Slf4j
public class RetryController {

    @Resource
    public SpringRetryService springRetryService;
    @Resource
    public RetrieverService retrieverService;
    @Resource
    public RetryDbProcessor retryDbProcessor;

    @RequestMapping(value = "/springRetry", method = RequestMethod.GET)
    public String springRetry() throws Exception {
        log.warn("springRetry");
        springRetryService.call();
        return "success";
    }

    @RequestMapping(value = "/retriever", method = RequestMethod.GET)
    public String retriever() throws Exception {
        log.warn("retriever");
        retrieverService.call("");
        return "success";
    }

    @RequestMapping(value = "/callRetry", method = RequestMethod.GET)
    public String callRetry() throws Exception {
        log.warn("callRetry");
        RetryRule retryRule = new RetryRule();
        retryRule.setRetryNowAttempts(3);
        retryRule.setRetryDbAttempts(3);
        retryRule.setDelay(2L);
        retryRule.setDelayUnit("s");
        retrieverService.callRetry("", retryRule);
        return "success";
    }

    @RequestMapping(value = "/processRetryLog", method = RequestMethod.GET)
    public String processRetryLog() throws Exception {
        log.warn("processRetryLog");
        retryDbProcessor.processRetryOperate();
        return "success";
    }
}
