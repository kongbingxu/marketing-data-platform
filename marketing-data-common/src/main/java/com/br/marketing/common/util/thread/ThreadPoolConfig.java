package com.br.marketing.common.util.thread;

import lombok.Data;

@Data
public class ThreadPoolConfig {

    private Integer coreSize;
    private Integer maxSize;

}