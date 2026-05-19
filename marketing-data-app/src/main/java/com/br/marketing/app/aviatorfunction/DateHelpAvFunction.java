package com.br.marketing.app.aviatorfunction;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.br.marketing.common.util.StringUtils;
import com.googlecode.aviator.annotation.Function;
import com.googlecode.aviator.annotation.Import;
import com.googlecode.aviator.annotation.ImportScope;
import lombok.extern.slf4j.Slf4j;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.regex.Pattern;

/**
 * aviator日期静态方法类
 */
@Import(ns = "dateHelperAv", scopes = {ImportScope.Static})
@Slf4j
public class DateHelpAvFunction {

    /**
     * 和当前日期比较函数
     *
     * @param compareDate
     * @param operator    >;<;>=;<=;=
     * @return
     */
    @Function(rename = "compareToday")
    public static Boolean compareToday(String compareDate, String operator) {
        if (StringUtils.isBlank(compareDate)){
            return null;
        }
        compareDate = compareDate.substring(0, 10);
        LocalDate now = LocalDate.now();
        LocalDate another = LocalDate.parse(compareDate, DateTimeFormatter.ISO_LOCAL_DATE);
        if (">".equals(operator)) {
            return another.compareTo(now) > 0;
        } else if (">=".equals(operator)) {
            return another.compareTo(now) >= 0;
        } else if ("<".equals(operator)) {
            return another.compareTo(now) < 0;
        } else if ("<=".equals(operator)) {
            return another.compareTo(now) <= 0;
        } else if ("=".equals(operator)) {
            return another.compareTo(now) == 0;
        }
        return null;
    }

    /**
     * strToLocalDate
     *
     * @param dateStr
     * @return
     */
    @Function(rename = "strToLocalDate")
    public static LocalDate strToLocalDate(String dateStr) {
        if (StringUtils.isBlank(dateStr)) {
            return null;
        }
        LocalDate res = null;
        try {
            if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$|^\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2}$", dateStr)) {
                String s = dateStr.replaceAll("/", "-");
                res = LocalDate.parse(s, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            } else if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2}$|^\\d{4}/\\d{2}/\\d{2}$", dateStr)) {
                String s = dateStr.replaceAll("/", "-");
                res = LocalDate.parse(s, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } else if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}\\.\\d{3}$|^\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2}\\.\\d{3}$", dateStr)) {
                String s = dateStr.replaceAll("/", "-");
                res = LocalDate.parse(s, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
            } else if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}:\\d{3}$|^\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}:\\d{2}:\\d{3}$", dateStr)) {
                String s = dateStr.replaceAll("/", "-");
                res = LocalDate.parse(s, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss:[SSS]"));
            } else if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}$|^\\d{4}/\\d{2}/\\d{2} \\d{2}:\\d{2}$", dateStr)) {
                String s = dateStr.replaceAll("/", "-");
                res = LocalDate.parse(s, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            } else if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2} \\d{2}$|^\\d{4}/\\d{2}/\\d{2} \\d{2}$", dateStr)) {
                String s = dateStr.replaceAll("/", "-");
                res = LocalDate.parse(s, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH"));
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return res;
    }

    @Function(rename = "dateToStr")
    public static String dateToStr(Date date, String pattern) {
        if (ObjectUtil.isEmpty(date)){
            return null;
        }
        if (StringUtils.isBlank(pattern)){
            return date.toString();
        }
        String dateStr = new SimpleDateFormat(pattern).format(date);
        return dateStr;
    }

    /**
     * getLocalDate
     *
     * @param days
     * @return
     */
    @Function(rename = "getLocalDate")
    public static LocalDate getLocalDate(int days) {
        if (ObjectUtil.isEmpty(days)){
            return null;
        }
        LocalDate localDate = LocalDate.now().plusDays(days);
        return localDate;
    }

    /**
     * compareLocalDate
     *
     * @param localDate1
     * @param localDate2
     * @return
     */
    @Function(rename = "compareLocalDate")
    public static Integer compareLocalDate(LocalDate localDate1, LocalDate localDate2) {
        if (ObjectUtil.isEmpty(localDate1) || ObjectUtil.isEmpty(localDate2)){
            return null;
        }
        int i = localDate1.compareTo(localDate2);
        return i;
    }

    /**
     * 比较日期
     * 操作符: >, >=, <, <=, ==, !=
     */
    @Function(rename = "compareDate")
    public static Boolean compareDate(String dateStr1, String dateStr2, String operator) {
        if (ObjectUtil.isEmpty(dateStr1) || ObjectUtil.isEmpty(dateStr2) || ObjectUtil.isEmpty(operator)) {
            return false;
        }
        try {
            Date date1 = DateUtil.parse(dateStr1);
            Date date2 = DateUtil.parse(dateStr2);
            int compareResult = date1.compareTo(date2);

            switch (operator) {
                case ">": return compareResult > 0;
                case ">=": return compareResult >= 0;
                case "<": return compareResult < 0;
                case "<=": return compareResult <= 0;
                case "==": return compareResult == 0;
                case "!=": return compareResult != 0;
                default: return false;
            }
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 判断是否在日期范围内
     */
    @Function(rename = "isBetween")
    public static Boolean isBetween(String dateStr, String startDateStr, String endDateStr) {
        if (ObjectUtil.hasEmpty(dateStr, startDateStr, endDateStr)) {
            return false;
        }
        try {
            Date date = DateUtil.parse(dateStr);
            Date startDate = DateUtil.parse(startDateStr);
            Date endDate = DateUtil.parse(endDateStr);
            return date.after(startDate) && date.before(endDate);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 判断是否是昨天
     * type: simple - 仅对 yyyy-MM-dd 格式生效
     *       full - 适用于带时间的日期
     */
    @Function(rename = "isYesterday")
    public static Boolean isYesterday(String dateStr, String type) {
        if (ObjectUtil.isEmpty(dateStr)) {
            return false;
        }
        try {
            Date date;
            if ("simple".equals(type)) {
                date = DateUtil.parse(dateStr, "yyyy-MM-dd");
            } else if ("full".equals(type)) {
                String dateOnly = dateStr.substring(0, 10);
                date = DateUtil.parse(dateOnly, "yyyy-MM-dd");
            } else {
                return false;
            }
            return DateUtil.isSameDay(date, DateUtil.yesterday());
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 判断日期是否为T-n日
     * @param dateStr 要判断的日期字符串
     * @param baseType 基准日期类型：today-今天，yesterday-昨天，tomorrow-明天
     * @param n 天数，正数表示基准日期后n天，负数表示基准日期前n天
     * @return 是否为T-n日
     */
    @Function(rename = "isTNDay")
    public static Boolean isTNDay(String dateStr, String baseType, int n) {
        if (ObjectUtil.isEmpty(dateStr) || ObjectUtil.isEmpty(baseType)) {
            return false;
        }
        try {
            // 获取基准日期
            LocalDate baseDate;
            switch (baseType.toLowerCase()) {
                case "today":
                    baseDate = LocalDate.now();
                    break;
                case "yesterday":
                    baseDate = LocalDate.now().minusDays(1);
                    break;
                case "tomorrow":
                    baseDate = LocalDate.now().plusDays(1);
                    break;
                default:
                    return false;
            }

            // 解析目标日期
            LocalDate targetDate = strToLocalDate(dateStr);
            if (targetDate == null) {
                return false;
            }

            // 计算目标日期与基准日期的差值
            long daysDiff = baseDate.toEpochDay() - targetDate.toEpochDay();
            return daysDiff == n;
        } catch (Exception e) {
            log.error("判断T-n日时发生错误", e);
            return false;
        }
    }
}
