package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.LocalFilePO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 下载到本地记录表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface LocalFileMapper extends BaseMapper<LocalFilePO> {
    int updateByPrimaryKeySelective(LocalFilePO record);

}
