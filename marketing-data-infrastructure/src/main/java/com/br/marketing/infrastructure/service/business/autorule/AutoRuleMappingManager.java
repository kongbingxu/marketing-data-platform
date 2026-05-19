package com.br.marketing.infrastructure.service.business.autorule;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.common.constants.rediskey.RedisKeyConstant;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.infrastructure.db.mapper.MrpRuleMappingMapper;
import com.br.marketing.infrastructure.db.po.MrpRuleMappingPO;
import com.br.marketing.infrastructure.redission.util.RedissonReadAndWriteUtil;
import org.redisson.api.RBucket;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * AutoRuleMappingManager
 *
 * @author LiXiang
 * @since 2024-11-12
 */
@Service
public class AutoRuleMappingManager {

    @Resource
    private RedissonReadAndWriteUtil redissonUtil;

    @Resource
    private MrpRuleMappingMapper mrpRuleMappingMapper;

    public List<MrpRuleMappingPO> findScene(String apiCode) {
        if (StringUtils.isEmpty(apiCode)) {
            return null;
        }

        // redis
        String cacheKey = RedisKeyConstant.RULE_MAPPING_PREFIX + apiCode;
        RBucket<String> bucket = redissonUtil.getRBucket(cacheKey);
        String senceStr = bucket.get();
        List<MrpRuleMappingPO> mappingList = null;
        if (!StringUtils.isEmpty(senceStr)) {
            mappingList = JSON.parseArray(senceStr, MrpRuleMappingPO.class);
            return mappingList;
        }

        // from db
        LambdaQueryWrapper<MrpRuleMappingPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(MrpRuleMappingPO::getApiCode, apiCode)
                .eq(MrpRuleMappingPO::getDeleteFlag, 0)
                .orderByAsc(MrpRuleMappingPO::getId);
        mappingList = mrpRuleMappingMapper.selectList(wrapper);

        // set cache
        if (!CollectionUtils.isEmpty(mappingList)) {
            String sences = JSON.toJSONString(mappingList);
            bucket.set(sences, Duration.ofHours(2));
        }
        return mappingList;
    }

    public List<MrpRuleMappingPO> findScene(String apiCode, Integer sourceType) {
        List<MrpRuleMappingPO> resList = new ArrayList<>();
        List<MrpRuleMappingPO> mappingList = findScene(apiCode);
        if (CollectionUtils.isEmpty(mappingList)) {
            return resList;
        }
        if (sourceType == null) {
            return mappingList;
        }
        resList = mappingList.stream().filter(po -> po.getSourceType().equals(sourceType)).collect(Collectors.toList());
        return resList;
    }

    public List<MrpRuleMappingPO> findScene(String apiCode, Integer sourceType, String ruleScene) {
        List<MrpRuleMappingPO> resList = new ArrayList<>();
        List<MrpRuleMappingPO> mappingList = findScene(apiCode);
        if (CollectionUtils.isEmpty(mappingList)) {
            return resList;
        }
        if (sourceType == null) {
            return mappingList;
        }
        if (StringUtils.isEmpty(ruleScene)) {
            resList = mappingList.stream().filter(po -> po.getSourceType().equals(sourceType)).collect(Collectors.toList());
            return resList;
        }
        List<String> ruleSceneList = Arrays.asList(ruleScene.split(","));
        resList = mappingList.stream().filter(po -> (po.getSourceType().equals(sourceType) && ruleSceneList.contains(po.getRuleScene())))
                .collect(Collectors.toList());
        return resList;
    }
}
