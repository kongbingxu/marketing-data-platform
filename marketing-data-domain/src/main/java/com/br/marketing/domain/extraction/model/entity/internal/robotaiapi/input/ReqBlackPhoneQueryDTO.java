package com.br.marketing.domain.extraction.model.entity.internal.robotaiapi.input;

import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.input.BlackQueryDetailDTO;
import lombok.Data;

import java.util.List;

/**
 * @author lizhen
 * @date 2022/03/25 16:55
 * @Description 宜信黑名单查询客服入参
 */
@Data
public class ReqBlackPhoneQueryDTO {

    private String apiCode;

    private List<BlackQueryDetailDTO> detailBlackPhoneDTO;



}
