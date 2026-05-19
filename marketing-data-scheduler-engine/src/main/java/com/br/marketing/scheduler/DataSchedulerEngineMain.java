package com.br.marketing.scheduler;

import com.br.cloud.boot.EnablePrometheusEndpoint;
import com.br.cloud.datasource.EnableDataSourcePrometheus;
import com.br.cloud.jvm.EnablePrometheusJvm;
import com.br.cloud.web.EnablePrometheusTiming;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.actuate.autoconfigure.metrics.jdbc.DataSourcePoolMetricsAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication(scanBasePackages = {"com.br.marketing"}, exclude = DataSourcePoolMetricsAutoConfiguration.class)
@MapperScan("com.br.marketing.infrastructure.db.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
@ImportResource(locations = {"classpath:scheduler.xml"})
@Slf4j
@EnablePrometheusEndpoint
@EnablePrometheusJvm
@EnablePrometheusTiming
@EnableDataSourcePrometheus
public class DataSchedulerEngineMain {

    private static final String TITLE = "【marketing-data-scheduler-engine】";

    public static ConfigurableApplicationContext ac;

    public static void main(String[] args) {
        log.warn(TITLE + "开始启动！");
        Long start = System.currentTimeMillis();
        ac = new SpringApplicationBuilder().sources(DataSchedulerEngineMain.class).run(args);
        Long end = System.currentTimeMillis();
        log.warn(TITLE + "启动结束，耗时{}s", (end - start) / 1000);
    }
}
