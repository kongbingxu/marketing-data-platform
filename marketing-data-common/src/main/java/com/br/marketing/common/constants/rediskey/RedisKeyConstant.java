package com.br.marketing.common.constants.rediskey;

public class RedisKeyConstant {

    public static final String PREFIX = "MRP_";

    // BIZ
    public static final String PREFIX_BIZ = PREFIX + "BIZ_";

    public static final String RULE_MAPPING_PREFIX = PREFIX_BIZ + "RULE_MAPPING_";

    public static final String RETRY_ID = PREFIX_BIZ + "RETRY_ID";

    public static final String PUSH_FREQUENCY_CONTROL_LOCK = PREFIX_BIZ + "FREQUENCY_ID";

    public static final String PUSH_SOLE_LOCK = PREFIX_BIZ + "SOLE_ID";


    // LOCK
    public static final String PREFIX_LOCK = PREFIX + "LOCK_";

    public static final String REPORT_STATISTIC_LOCK = PREFIX_LOCK + "REPORT_STATISTIC_LOCK";
    public static final String REPORT_STATISTIC_REAL_TIME_LOCK = PREFIX_LOCK + "REPORT_STATISTIC_REAL_TIME_LOCK";
    public static final String REPORT_SEND_EMAIL_LOCK = PREFIX_LOCK + "REPORT_SEND_EMAIL_LOCK";

    public static final String EXTRA_DATA_TO_FILE_LOCK = PREFIX_LOCK + "EXTRA_DATA_TO_FILE_LOCK";

    public static final String DATA_EXPORT_LOCK = PREFIX_LOCK + "DATA_EXPORT_LOCK";


    /**
     * 雪花算法
     */
    public static final String SNOWFLAKE = PREFIX.concat("snowflake:");
    /**
     * mq
     */
    public static final String MQ_IDEMPOTENT = PREFIX.concat("mq:idempotent:");


}
