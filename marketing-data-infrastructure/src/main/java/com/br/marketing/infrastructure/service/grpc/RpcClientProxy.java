package com.br.marketing.infrastructure.service.grpc;

import com.br.marketing.infrastructure.service.grpc.client.encode.DecodeGrpcClient;
import com.br.marketing.infrastructure.service.grpc.client.usercenter.UserCenterGrpcClient;
import com.br.marketing.infrastructure.service.grpc.client.usercenter.entity.MerchantParam;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RpcClientProxy {

    /**
     * 查询商户信息
     *
     * @param apiCode
     * @return
     */
    public static MerchantParam getMerchantParam(String apiCode) {
        return UserCenterGrpcClient.getMerchantParam(apiCode);
    }


    /**
     * 查询商户名称
     *
     * @param apiCode
     * @return
     */
    public static String getCompanyMsg(String apiCode) {
        return UserCenterGrpcClient.getCompanyMsg(apiCode);
    }

    /**
     * 解密
     *
     * @param param
     * @param type
     * @param alogrithm
     * @param swiftNumber
     * @return
     */
    public static String decode(String param, String type, String alogrithm, String swiftNumber) {
        return DecodeGrpcClient.query(param, type, alogrithm, swiftNumber);
    }


}
