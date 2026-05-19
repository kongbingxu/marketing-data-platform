package com.br.marketing.infrastructure.db.mapper;

import com.br.marketing.infrastructure.db.po.TwosevenFilePO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.br.marketing.infrastructure.service.TwosevenFile;
import com.br.marketing.infrastructure.service.TwosevenFileExample;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 七七转化文件数据表 Mapper 接口
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
public interface TwosevenFileMapper extends BaseMapper<TwosevenFilePO> {

    int updateByExampleSelective(@Param("record") TwosevenFile record, @Param("example") TwosevenFileExample example);
}
