package com.br.marketing.infrastructure.service.encrypt;

import com.br.common.encryption.Sha256Util;
import com.br.marketing.common.enums.ScoreThreeKeyEncryptEnum;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.db.mapper.MrpRuleMappingMapper;
import com.br.marketing.infrastructure.redission.util.RedissonReadAndWriteUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import javax.annotation.Resource;

/**
 * EncryptManager
 *
 * @author LiXiang
 * @since 2024-11-12
 */
@Service
public class EncryptManager {

    @Resource
    private RedissonReadAndWriteUtil redissonUtil;

    @Resource
    private MrpRuleMappingMapper mrpRuleMappingMapper;

    public String encrypt3k(Integer type, String content) {
        if (StringUtils.isBlank(content)) {
            return "";
        }
        if (ScoreThreeKeyEncryptEnum.md5.getValue().equals(type)) {
            return DigestUtils.md5DigestAsHex(content.getBytes());
        }
        if (ScoreThreeKeyEncryptEnum.sha256.getValue().equals(type)) {
            return Sha256Util.getSHA256Encrypt(content);
        }
        return content;
    }
}
