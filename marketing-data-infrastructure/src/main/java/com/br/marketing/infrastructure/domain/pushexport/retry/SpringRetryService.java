package com.br.marketing.infrastructure.domain.pushexport.retry;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 *
 */
@Service
@Slf4j
public class SpringRetryService {

    public void call() throws Exception {
        try {
            log.warn("call function");
            int a = 1 / 0;
        } catch (Exception e){
            throw new Exception();
        }
    }

}
