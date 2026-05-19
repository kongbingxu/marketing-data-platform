package com.br.marketing.common.util.langutil;


import org.apache.commons.lang3.math.NumberUtils;

public class NumberByCustomUtils {
    public static boolean isNotBlankByLong(Long value) {
        return value != null && NumberUtils.compare(value, 0L) > 0;
    }

    public static boolean isNotBlankByInteger(Integer value) {
        return value != null && NumberUtils.compare(value, 0L) > 0;
    }
}
