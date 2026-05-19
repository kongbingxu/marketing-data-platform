package com.br.marketing.infrastructure.context;


import com.br.marketing.infrastructure.interceptor.mybatis.DynamicTableVO;

public class DynamicTableNmContext {
    /**
     * 请求参数存取
     */
    private static final ThreadLocal<DynamicTableVO> REQUEST_DATA = new ThreadLocal<>();

    /**
     * 设置请求参数
     *
     * @param requestData 请求参数 MAP 对象
     */
    public static void setRequestData(DynamicTableVO requestData) {
        REQUEST_DATA.set(requestData);
    }


    /**
     * 获取请求参数
     *
     * @return 请求参数 MAP 对象
     */
    public static DynamicTableVO getRequestData() {
        return REQUEST_DATA.get();
    }
}
