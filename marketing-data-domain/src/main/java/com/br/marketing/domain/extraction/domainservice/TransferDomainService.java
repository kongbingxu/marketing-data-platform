package com.br.marketing.domain.extraction.domainservice;

import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.SpringContextUtil;
import com.br.marketing.domain.extraction.component.transfer.TransferService;
import com.br.marketing.domain.extraction.enums.TransferEnum;
import com.br.marketing.domain.extraction.model.entity.config.TransferConfig;
import com.br.marketing.domain.extraction.model.entity.config.TransferMappingConfig;
import com.br.marketing.domain.extraction.model.entity.context.TransferContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TransferDomainService {

    public Result transfer(TransferConfig transferConfig, TransferContext transferContext) throws Exception {
        // Step check data
        if(transferConfig==null || !transferConfig.check()){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step find transferEnum by ExportName
        TransferEnum transferEnum = TransferEnum.findByName(transferConfig.getTransferName());
        if(transferEnum==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step find service
        String serviceName = transferEnum.getTransferServiceName();
        TransferService service = SpringContextUtil.getBean(serviceName, TransferService.class);
        if(service==null){
            return new Result().setCode(ResultCode.FAIL.getValue());
        }

        // Step transfer
        Result result = service.transfer(transferConfig, transferContext);
        return result;
    }
}
