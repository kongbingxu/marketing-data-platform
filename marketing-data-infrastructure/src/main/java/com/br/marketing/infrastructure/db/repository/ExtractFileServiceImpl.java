package com.br.marketing.infrastructure.db.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.br.marketing.domain.extraction.extractfile.ExtractFileService;
import com.br.marketing.infrastructure.db.mapper.ExtraFileTaskActionMapper;
import com.br.marketing.infrastructure.db.po.ExtraFileTaskActionPO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;

/**
 * packageName com.br.marketing.domain.extraction.extractfile
 *
 * @author guangxiu.li
 * @className ExtractFileServiceImpl
 * @date 2024/12/24
 * @description TODO
 */
@Service
public class ExtractFileServiceImpl implements ExtractFileService {

    @Resource
    private ExtraFileTaskActionMapper extraFileTaskActionMapper;

    @Override
    public void delAction(String apiCode) {
        LambdaQueryWrapper<ExtraFileTaskActionPO> wrapper = new LambdaQueryWrapper();
        wrapper.eq(ExtraFileTaskActionPO::getApiCode, apiCode)
                .eq(ExtraFileTaskActionPO::getActionDate, LocalDate.now())
                .eq(ExtraFileTaskActionPO::getDeleteFlag, 0);
        extraFileTaskActionMapper.delete(wrapper);
    }
}
