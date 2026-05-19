package com.br.marketing.domain.marketingsyncuser.model.dto;

import lombok.Data;

import java.util.HashMap;
import java.util.List;

@Data
public class UserValidDTO {

    private String apiCode;

    private List<String> custNums;

    private List<HashMap<String,String>> appletUserTypeList;
}
