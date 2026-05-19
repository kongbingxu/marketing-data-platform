package com.br.marketing;


import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.core.enums.SqlLike;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.*;
import com.baomidou.mybatisplus.generator.config.po.LikeTable;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.fill.Column;
import com.baomidou.mybatisplus.generator.keywords.MySqlKeyWordsHandler;
import org.apache.ibatis.type.JdbcType;

import java.util.Collections;

import static com.baomidou.mybatisplus.generator.config.builder.GeneratorBuilder.globalConfig;
import static com.baomidou.mybatisplus.generator.config.builder.GeneratorBuilder.strategyConfig;

public class MybatisPlusGeneratorMain {

    private static String outPath  = "D://projects//marketing-data-platform//mybatis-plus-generator";

    private static String xmlPath  = outPath.concat("mapper/");

    private static String url = "jdbc:mysql://tidb-pre.brapp.com:4000/marketing" +
            "?useUnicode=true&characterEncoding=UTF-8&connectTimeout=3000" +
            "&autoReconnect=false&failOverReadOnly=false";

    private static final DataSourceConfig DATA_SOURCE_CONFIG = new DataSourceConfig
            .Builder(url, "u_pd_marketing", "f9daIYUIAXQkeyVbDoOI")
            .schema("marketing")
            .keyWordsHandler(new MySqlKeyWordsHandler())
//            .typeConvertHandler((globalConfig, typeRegistry, metaInfo) -> {
//                // 兼容旧版本转换成Integer
//                if (JdbcType.TINYINT == metaInfo.getJdbcType()) {
//                    return DbColumnType.INTEGER;
//                }
//                return typeRegistry.getColumnType(metaInfo);
//            })
            .build();

    public static void main(String[] args) {
        GlobalConfig globalConfig = new GlobalConfig.Builder()
                .outputDir(outPath)
                .author("DEFAULT")
                .dateType(DateType.TIME_PACK)
                .commentDate("yyyy-MM-dd")
                .build();

        //包配置
        PackageConfig packageConfig = new PackageConfig.Builder()
                .parent("com.br.marketing")
                .moduleName("infrastructure")
                .entity("db.po")
                .service("db.service")
               .serviceImpl("db.service.impl")
                .mapper("db.mapper")
                .xml("mapper.xml")
                .pathInfo(Collections.singletonMap(OutputFile.xml,xmlPath))
                .build();

        //策略(表)配置
        StrategyConfig strategyConfig = new StrategyConfig.Builder()
                .enableCapitalMode()
                .enableSkipView()
                .disableSqlFilter()
//                .notLikeTable(new LikeTable("BATCH_", SqlLike.LEFT))
//                .addExclude("^(b_marketing)+.*_+\\d+$|^(b_marketing)+.*_+\\d+_+.*$"
//                        ,"(b_ttl_record)+.*|(b_test_1111){1}|(data_test)+.*|(tt_load_xc_20231227){1}|(tmp_test_transcation){1}"
//                        ,"t","t1")
                .addInclude("b_mq_idempotent_common")
                .addTablePrefix("b_")
                .build();


        //策略(实体)配置
        strategyConfig.entityBuilder()
                .naming(NamingStrategy.underline_to_camel)
                .columnNaming(NamingStrategy.underline_to_camel)
                //.addTableFills(new Column("create_time", FieldFill.INSERT))
                //.addTableFills(new Column("update_time", FieldFill.INSERT_UPDATE))
                .formatFileName("%sPO");

        AutoGenerator generator = new AutoGenerator(DATA_SOURCE_CONFIG);
        generator.strategy(strategyConfig);
        generator.global(globalConfig);
        generator.packageInfo(packageConfig);
        generator.execute();
    }
}