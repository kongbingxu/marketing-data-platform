package com.br.marketing.datanexus;

import com.br.cloud.boot.EnablePrometheusEndpoint;
import com.br.cloud.datasource.EnableDataSourcePrometheus;
import com.br.cloud.jvm.EnablePrometheusJvm;
import com.br.cloud.web.EnablePrometheusTiming;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.metrics.jdbc.DataSourcePoolMetricsAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication(scanBasePackages = {"com.br.marketing"}, exclude = DataSourcePoolMetricsAutoConfiguration.class)
@MapperScan("com.br.marketing.infrastructure.db.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
@Slf4j
@EnablePrometheusEndpoint
@EnablePrometheusJvm
@EnablePrometheusTiming
@EnableDataSourcePrometheus
public class DataNexusMain {

    private static final String TITLE = "【marketing-data-nexus】";

    public static ConfigurableApplicationContext ac;

    public static void main(String[] args) {
        //加入下面配置开启日志功能
        System.setProperty("rocketmq.client.logUseSlf4j", "true");
        //配置客户端日志级别
        System.setProperty("rocketmq.log.level", "DEBUG");
        //修改日志输入目录  配置  服务YAML配置的APP_HOME环境变量,例如： /opt/SpringCloud
        System.setProperty("rocketmq.log.root", System.getenv("APP_HOME") + "/logs/" + System.getenv("APPNAME") + "/" + System.getenv("POD_NAME"));

        log.warn(TITLE + "开始启动！");
        Long start = System.currentTimeMillis();
        ac = new SpringApplicationBuilder().sources(DataNexusMain.class).run(args);
        Long end = System.currentTimeMillis();
        log.warn(TITLE + "启动结束，耗时{}s", (end - start) / 1000);
    }
}