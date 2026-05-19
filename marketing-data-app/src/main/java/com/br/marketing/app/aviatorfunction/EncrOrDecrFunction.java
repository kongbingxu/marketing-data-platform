package com.br.marketing.app.aviatorfunction;

import com.br.common.encryption.Sha256Util;
import com.br.common.util.BrCipherMaker;
import com.br.marketing.common.enums.ThreeKeyEncryptEnum;
import com.br.marketing.infrastructure.service.grpc.RpcClientProxy;
import com.br.marketing.infrastructure.service.grpc.client.encode.DecodeGrpcClient;
import com.googlecode.aviator.annotation.Function;
import com.googlecode.aviator.annotation.Import;
import com.googlecode.aviator.annotation.ImportScope;
import org.springframework.util.DigestUtils;

/**
 * JsonAv静态方法类
 */
@Import(ns = "encrOrDecrFunction", scopes = { ImportScope.Static })
public class EncrOrDecrFunction {

    /**
     * 摘要解密
     *
     * @param content
     * @param type
     * @return
     */
    @Function(rename = "digestDecryption")
    public static String digestDecryption(String content, String type) {
        String res = "";
        if (DecodeGrpcClient.isMd5(content)) {
            // cell md5
            res = RpcClientProxy.decode(content, type, "md5", "");
        } else {
            // cell sha256
            res = RpcClientProxy.decode(content, type, "sha", "");
        }
        return res;
    }

    /**
     * log加密转Md5，或 SHA256
     *
     * @param content：log加密
     * @param typeCode      加密类型，见 ThreeKeyEncryptEnum
     * @return
     */
    @Function(rename = "logTransferEncrypt")
    public static String logTransferEncrypt(String content, Integer typeCode) {
        String res = "";
        String decode = BrCipherMaker.getInstance().decode(content);
        if (ThreeKeyEncryptEnum.MD5.getCode().equals(typeCode)) {
            res = DigestUtils.md5DigestAsHex(decode.getBytes());
        } else if (ThreeKeyEncryptEnum.SHA256.getCode().equals(typeCode)) {
            res = Sha256Util.getSHA256Encrypt(decode);
        }
        return res;
    }


    /**
     * 根据cell类型进行解密
     *
     * @param content
     * @param type
     * @return
     */
    @Function(rename = "cellDecryptByType")
    public static String cellDecryptByType(String content, Integer type) {
        String res = "";
        if(ThreeKeyEncryptEnum.LOG.getCode().equals(type)){
            res =BrCipherMaker.getInstance().decode(content);
        } else if (ThreeKeyEncryptEnum.SHA256.getCode().equals(type)) {
            res = RpcClientProxy.decode(content, "cell", "sha", "");
        } else if (ThreeKeyEncryptEnum.MD5.getCode().equals(type)) {
            res = RpcClientProxy.decode(content, "cell", "md5", "");
        }
        return res;
    }

}
