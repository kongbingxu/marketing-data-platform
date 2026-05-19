package com.br.marketing.common.util.collection;

import lombok.extern.slf4j.Slf4j;

import java.util.*;

@Slf4j
public class CollectionCalculatorUtils {

    /**
     * 计算A集合与B集合交集
     * @param a
     * @param b
     */
    public static Set intersection(List<String> a, List<String> b) {
        HashSet<String> set = new HashSet<>();
        set.addAll(a);
        set.retainAll(b);
        return set;
    }

    /**
     * 计算A集合与B集合的并集
     * @param a
     * @param b
     */
    public static Set union(List<String> a, List<String> b) {
        HashSet<String> set = new HashSet<>();
        set.addAll(b);
        set.addAll(a);
        return set;
    }

    /**
     * 计算A集合与B集合的差集 (并集-交集=差集)
     * @param a
     * @param b
     */
    public static Set diff(List<String> a, List<String> b) {
        HashSet<String> set = new HashSet<>();
        //得到并集
        set.addAll(b);
        set.addAll(a);
        //得到交集
        HashSet<String> hashSet = new HashSet<>();
        hashSet.addAll(a);
        hashSet.retainAll(b);
        set.removeAll(hashSet);
        return set;
    }

    /**
     * 计算A集合中不包含B集合的部分
     * @param a
     * @param b
     */
    public static Set remain(List<String> a, List<String> b) {
        HashSet<String> set = new HashSet<>();
        set.addAll(a);
        set.removeAll(b);
        return set;
    }

    public static Set union(List<List<String>> a) {
        Set<String> set = new HashSet<>();
        a.forEach(set::addAll);
        return set;
    }

    public static void main(String[] args) {
        List<String> a= Arrays.asList("a","b","c","d");
        List<String> b= Arrays.asList("e","f","b");
        System.out.println(intersection(a, b));
        System.out.println(remain(a, b));
        System.out.println(union(a, b));
        System.out.println(diff(a, b));
    }


}
