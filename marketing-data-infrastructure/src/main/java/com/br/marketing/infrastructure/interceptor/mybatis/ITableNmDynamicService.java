package com.br.marketing.infrastructure.interceptor.mybatis;

import com.br.marketing.infrastructure.enums.TableNmSplitPrefixEnum;

public interface ITableNmDynamicService {

    TableNmSplitPrefixEnum getTableNmSuffixEnum();

    String getDynamicTableNm();

}
