package com.br.marketing.domain.extraction.model.entity.internal.robotaiapi.output;

import com.br.marketing.domain.pushexport.model.entity.internal.robotaiapi.output.UnsuccessfulData;
import lombok.Data;

import java.util.List;

/**
 * @Description TransferRobot
 * @Author hong.chen
 * @CreateTime 2023/06/13
 */
@Data
public class TransferRobotDataVO {
    List<UnsuccessfulData> unsuccessfulData;
}
