package com.br.marketing.infrastructure.service.aviator;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.common.exception.ParamsCheckException;
import com.br.marketing.common.util.BeanUtils;
import com.br.marketing.common.util.StringUtils;
import com.br.marketing.common.util.aviator.AviatorScriptUtil;
import com.br.marketing.domain.marketingtransferuser.model.entity.MarketingTransferUserEntity;
import com.br.marketing.infrastructure.db.mapper.MrpScriptMapper;
import com.br.marketing.infrastructure.db.po.MrpScriptPO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Map;
import java.util.UUID;

/**
 * AviatorScriptConverter
 * @author LiXiang
 * @since 2024-10-16
 */
@Service
@Slf4j
public class AviatorScriptConverter {

    @Resource
    private MrpScriptMapper mrpScriptMapper;

    public MrpScriptPO saveScriptToDb(String filePath, String scriptName) throws ParamsCheckException {
        if(StringUtils.isBlank(scriptName)){
            throw new ParamsCheckException("scriptName为空");
        }

        MrpScriptPO findByScripName = findByScripName(scriptName);
        if(findByScripName != null){
            throw new ParamsCheckException("scriptName重复");
        }

        String scriptContent = AviatorScriptUtil.fileToContent(filePath);
        if(StringUtils.isBlank(scriptContent)){
            throw new ParamsCheckException("scriptContent为空");
        }

        MrpScriptPO mrpScriptPO = new MrpScriptPO();
        String scriptId = UUID.randomUUID().toString().replace("-", "");
        mrpScriptPO.setScriptId(scriptId);
        mrpScriptPO.setScriptType("1");
        mrpScriptPO.setScriptName(scriptName);
        mrpScriptPO.setScriptContent(scriptContent);
        int total = mrpScriptMapper.insert(mrpScriptPO);
        if(total < 1){
            return null;
        }
        return mrpScriptPO;
    }

    public MrpScriptPO findByScripId(String scripId) throws ParamsCheckException {
        LambdaQueryWrapper<MrpScriptPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(MrpScriptPO::getScriptId, scripId)
                .eq(MrpScriptPO::getDeleteFlag, 0)
                .orderByAsc(MrpScriptPO::getId)
                .last("limit 1");
        MrpScriptPO mrpScriptPO = mrpScriptMapper.selectOne(wrapper);
        return mrpScriptPO;
    }

    public MrpScriptPO findByScripName(String scripName) throws ParamsCheckException {
        LambdaQueryWrapper<MrpScriptPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(MrpScriptPO::getScriptName, scripName)
                .eq(MrpScriptPO::getDeleteFlag, 0)
                .orderByAsc(MrpScriptPO::getId)
                .last("limit 1");
        MrpScriptPO mrpScriptPO = mrpScriptMapper.selectOne(wrapper);
        return mrpScriptPO;
    }

    public static void main(String[] args) {
        String uuid = UUID.randomUUID().toString();
        log.warn(uuid);
        MarketingTransferUserEntity e = new MarketingTransferUserEntity();
        Map<String, Object> map = BeanUtil.beanToMap(e, false, false);
        log.warn(JSONObject.toJSONString(map));
        CollectionUtils.isEmpty(map);

    }
}

